package com.dp.management.event

data class OrderPlacedEvent(
    val shopifyOrderId: Long,
    val totalPrice: String,
    val currency: String,
    val items: List<OrderItem>
)

data class OrderItem(
//    Stock Keeping Unit
    val sku: String,
    val quantity: Int = 1
)
