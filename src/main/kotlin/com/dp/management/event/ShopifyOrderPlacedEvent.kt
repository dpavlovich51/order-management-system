package com.dp.management.event

import java.math.BigDecimal

data class ShopifyOrderPlacedEvent(
    val orderId: Long,
    val createdAt: String,
    val totalPrice: BigDecimal,
    val currency: String,
    val customerEmail: String,
    val items: List<ProductItem>,
)

data class ProductItem(
    val sku: String,
    val quantity: Int,
    val shopifyItemId: String?
)