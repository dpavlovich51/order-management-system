package com.dp.management.event

import kotlinx.serialization.Serializable
import java.math.BigDecimal
import java.time.OffsetDateTime

@Serializable
open class ShopifyOrderPlacedEvent(
    override val id: Long,
    @Serializable(with = OffsetDateTimeSerializer::class)
    override val createdAt: OffsetDateTime,
    @Serializable(with = BigDecimalSerializer::class)
    val totalPrice: BigDecimal,
    val currency: String,
    val customerEmail: String,
    val items: List<ProductItem>,
) : DomainEvent(EventTypes.SHOPIFY_ORDER_PLACED_EVENT.code)

@Serializable
data class ProductItem(
    val sku: String,
    val quantity: Int,
    val shopifyItemId: String?
)