package com.dp.management.service

import com.dp.management.const.KafkaTopics
import com.dp.management.event.OrderPlacedEvent
import com.dp.management.event.OrderReservationFailedEvent
import com.dp.management.jooq.enums.OrderStatus
import com.dp.management.jooq.tables.pojos.OrderItems
import com.dp.management.jooq.tables.pojos.Orders
import com.dp.management.jooq.tables.records.OrderItemsRecord
import com.dp.management.jooq.tables.records.OrdersRecord
import com.dp.management.jooq.tables.records.ProductsRecord
import com.dp.management.jooq.tables.references.PRODUCTS
import com.fasterxml.jackson.databind.ObjectMapper
import org.jooq.Configuration
import org.jooq.DSLContext
import org.jooq.TableRecord
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.support.Acknowledgment
import org.springframework.messaging.handler.annotation.Payload
import org.springframework.stereotype.Service
import java.time.OffsetDateTime
import java.util.*

@Service
class OrderServiceImpl(
    val dsl: DSLContext,
    val wmsService: WMSService,
    val objectMapper: ObjectMapper,
    val outboxService: OutboxService,
) : OrderService {

    companion object {
        val log: Logger = LoggerFactory.getLogger(OrderServiceImpl::class.java)
    }

    @KafkaListener(
        topics = [KafkaTopics.ORDER_PLACED],
        groupId = KafkaTopics.ORDER_PLACED,
        containerFactory = "kafkaListenerContainerFactory"
    )
    fun listenPlacedOrderEvents(@Payload jsonEvent: String, acknowledgment: Acknowledgment) {
        val event: OrderPlacedEvent = jsonEvent.toEvent(objectMapper)
        try {
            log.info("New event '${event::class.java.typeName}': ${event.id}")

            dsl.transaction { config: Configuration ->
                val tx = config.dsl()
                val skuToProducts = tx.selectFrom(PRODUCTS)
                    .where(PRODUCTS.SKU.`in`(event.items.map { it.sku }))
                    .orderBy(PRODUCTS.ID)
                    .forUpdate()
                    .fetchMap(PRODUCTS.SKU)

//                insert order and orderItems
                val order = newCreatedOrder(event)
                val orderItems = event.items.map {
                    val product = skuToProducts[it.sku]
                        ?: error("Illegal state - failed to find product by sku: ${it.sku}")

                    if (product.isEnough(it.quantity)) {
                        throw IllegalArgumentException("Not enough products in the stock")
                    }
                    OrderItems(
                        UUID.randomUUID(),
                        order.id,
                        product.id,
                        it.quantity
                    )
                }
                val records = listOf<TableRecord<*>>(order.toTxRecord(tx))
                    .toMutableList()
                records.addAll(orderItems.map { it.toTxRecord(tx) })
                tx.batchInsert(records).execute()

//                update products' quantity
                val idToProduct = skuToProducts.values.associateBy { it.id }

                val productUpdates = orderItems.map { item ->
                    val product = idToProduct[item.productId]!!
                    tx.newRecord(com.dp.management.jooq.tables.Products.PRODUCTS)
                        .apply {
                            this@apply.id = product.id
                            this@apply.stock = product.stock!! - item.qty!!
                        }
                }
                tx.batchUpdate(productUpdates).execute()
            }
            acknowledgment.acknowledge()
            log.info("✅ Acknowledged event ${event.id}")
        } catch (ex: Exception) {
            log.error("❌ Error processing order event ${jsonEvent}: ${ex.message}", ex)
            outboxService.store(
                OrderReservationFailedEvent(
                    UUID.randomUUID(),
                    event.parentId,
                    event.rootId,
                    event.getOrderId(),
                    "something went wrong... 500 - ${ex.message}"
                )
            )
        }
    }

    private fun newCreatedOrder(event: OrderPlacedEvent): Orders = Orders(
        UUID.randomUUID(),
        event.externalId,
        OrderStatus.CREATED,
        event.totalPrice,
        OffsetDateTime.now()
    )
}

private fun String.toEvent(objectMapper: ObjectMapper): OrderPlacedEvent {
    return objectMapper.readValue(
        this,
        OrderPlacedEvent.typeRef
    )
}

fun ProductsRecord.isEnough(count: Int): Boolean {
    return this.stock?.let { it >= count } ?: false
}

private fun Orders.toTxRecord(tx: DSLContext): OrdersRecord {
    return tx.newRecord(com.dp.management.jooq.tables.Orders.ORDERS)
        .apply {
            this@apply.id = this@toTxRecord.id
            this@apply.shopifyOrderId = this@toTxRecord.shopifyOrderId
            this@apply.status = this@toTxRecord.status
            this@apply.totalPrice = this@toTxRecord.totalPrice
            this@apply.createdAt = this@toTxRecord.createdAt
        }
}

private fun OrderItems.toTxRecord(tx: DSLContext): OrderItemsRecord {
    return tx.newRecord(com.dp.management.jooq.tables.OrderItems.ORDER_ITEMS)
        .apply {
            this@apply.id = this@toTxRecord.id
            this@apply.orderId = this@toTxRecord.orderId
            this@apply.productId = this@toTxRecord.productId
            this@apply.qty = this@toTxRecord.qty
        }
}
