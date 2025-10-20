package com.dp.management.event

import java.math.BigDecimal
import java.util.*

data class OrderPlacedEvent(
    val orderId: UUID,
    val createdAt: String,         // Можно потом заменить на Instant, если парсишь дату
    val totalPrice: BigDecimal,
    val currency: String,
    val customerEmail: String,
    val items: List<OrderItem>,
    val shopifyOrderId: Long
)

data class OrderItem(
    val sku: String,
    val quantity: Int,
    val productId: String?
)