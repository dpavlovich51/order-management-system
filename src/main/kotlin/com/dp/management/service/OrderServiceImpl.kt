package com.dp.management.service

import com.dp.management.event.OrderPlacedEvent
import com.fasterxml.jackson.databind.ObjectMapper
import org.jooq.DSLContext
import org.jooq.impl.DSL.field
import org.jooq.impl.DSL.table
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class OrderServiceImpl(
    private val dsl: DSLContext,
    private val mapper: ObjectMapper,
) : OrderService {

    override fun processShopifyOrder(order: OrderPlacedEvent) {
//        val orderId = UUID.randomUUID()
//
//        // В реальности заказ может содержать несколько позиций,
//        // но для простоты мы обработаем их по очереди.
//        order.items.forEach { item ->
//            val sku = item.sku
//            val qty = item.quantity
//
//            val updatedStock = dsl.update(table("products"))
//                .set(field("stock"), field("stock").minus(qty))
//                .where(
//                    field("id").eq(productId)
//                        .and(field("stock").ge(qty))
//                )
//                .returning(field("stock"))
//                .fetchOptional()
//
//            if (updatedStock.isEmpty) {
//                // ❌ Недостаточно товара — создаём заказ со статусом FAILED
//                dsl.insertInto(table("orders"))
//                    .set(field("id"), orderId)
//                    .set(field("shopify_order_id"), order.shopifyOrderId)
//                    .set(field("status"), "FAILED")
//                    .set(field("total_price"), order.totalPrice.toBigDecimal())
//                    .execute()
//
//                val payload = mapOf(
//                    "orderId" to orderId.toString(),
//                    "productId" to productId,
//                    "qty" to qty,
//                    "reason" to "out_of_stock"
//                )
//
//                dsl.insertInto(table("outbox_event"))
//                    .set(field("id"), UUID.randomUUID())
//                    .set(field("aggregate_type"), "order")
//                    .set(field("aggregate_id"), orderId)
//                    .set(field("type"), "inventory.reserve_failed")
//                    .set(field("payload"), field("to_jsonb(?)", String::class.java, mapper.writeValueAsString(payload)))
//                    .execute()
//
//                return  // Прерываем выполнение — заказ не создан
//            }
//        }
//
//        // 2️⃣ Всё зарезервировано успешно
//        dsl.insertInto(table("orders"))
//            .set(field("id"), orderId)
//            .set(field("shopify_order_id"), order.shopifyOrderId)
//            .set(field("status"), "RESERVED")
//            .set(field("total_price"), order.totalPrice.toBigDecimal())
//            .execute()
//
//        // 3️⃣ Добавляем товары в order_items
//        order.items.forEach { item ->
//            dsl.insertInto(table("order_items"))
//                .set(field("id"), UUID.randomUUID())
//                .set(field("order_id"), orderId)
//                .set(field("product_id"), item.productId)
//                .set(field("qty"), item.quantity)
//                .execute()
//        }
//
//        // 4️⃣ Создаём outbox событие
//        val payload = mapOf(
//            "orderId" to orderId.toString(),
//            "items" to order.items
//        )
//
//        dsl.insertInto(table("outbox_event"))
//            .set(field("id"), UUID.randomUUID())
//            .set(field("aggregate_type"), "order")
//            .set(field("aggregate_id"), orderId)
//            .set(field("type"), "inventory.reserved")
//            .set(field("payload"), field("to_jsonb(?)", String::class.java, mapper.writeValueAsString(payload)))
//            .execute()
    }
}