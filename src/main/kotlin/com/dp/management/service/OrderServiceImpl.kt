package com.dp.management.service

import com.dp.management.const.KafkaTopics
import com.dp.management.event.OrderPlacedEvent
import com.dp.management.jooq.tables.references.PRODUCTS
import com.fasterxml.jackson.core.type.TypeReference
import com.fasterxml.jackson.databind.ObjectMapper
import org.jooq.DSLContext
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.support.Acknowledgment
import org.springframework.messaging.handler.annotation.Payload
import org.springframework.stereotype.Service

@Service
class OrderServiceImpl(
    val dsl: DSLContext,
    val objectMapper: ObjectMapper
) : OrderService {

    companion object {
        val log: Logger = LoggerFactory.getLogger(OrderServiceImpl::class.java)
    }

    @KafkaListener(
        topics = [KafkaTopics.ORDER_PLACED],
        groupId = KafkaTopics.ORDER_PLACED,
        containerFactory = "kafkaListenerContainerFactory"
    )
    fun listenPlacedOrderEvents(@Payload message: String, acknowledgment: Acknowledgment) {
        try {
            val order: OrderPlacedEvent = objectMapper.readValue(
                message,
                object : TypeReference<OrderPlacedEvent>() {}
            )

            log.info("New event '${order::class.java.typeName}': ${order.id}")
            val skuToStock = dsl.select(PRODUCTS.SKU, PRODUCTS.STOCK)
                .from(PRODUCTS)
                .where(PRODUCTS.SKU.`in`(order.items.map { it.sku }))
                .fetchMap(PRODUCTS.SKU, PRODUCTS.STOCK)

            for (item in order.items) {
                val availableCount = skuToStock[item.sku]
                if (availableCount!! >= item.quantity) {
                    log.info("Item ${item.externalItemId} reserved in the quantity of ${item.quantity}.")
                } else {
                    log.info("Failed to reserve item ${item.externalItemId}.")
                }
            }
            acknowledgment.acknowledge()
            log.info("✅ Acknowledged event ${order.id}")
        } catch (ex: Exception) {
            log.error("❌ Error processing order event ${message}: ${ex.message}", ex)
        }
    }
}