package com.dp.management.event

import java.math.BigDecimal
import java.time.OffsetDateTime

open class ShopifyOrderPlacedEvent(
    id: Long,
    createdAt: OffsetDateTime,
    val totalPrice: BigDecimal,
    val currency: String,
    val customerEmail: String,
    val items: List<ProductItem>,
) : DomainEvent(id, createdAt)

data class ProductItem(
    val sku: String,
    val quantity: Int,
    val shopifyItemId: String?
)