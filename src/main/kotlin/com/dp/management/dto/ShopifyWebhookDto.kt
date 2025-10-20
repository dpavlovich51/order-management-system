package com.dp.management.dto

import com.fasterxml.jackson.annotation.JsonProperty

data class ShopifyWebhookDto(
    @field:JsonProperty("id")
    val id: Long,
    @field:JsonProperty("created_at")
    val createdAt: String?,
    @field:JsonProperty("total_price")
    val totalPrice: String?,
    @field:JsonProperty("currency")
    val currency: String?,
    @field:JsonProperty("line_items")
    val lineItems: List<ShopifyLineItemDto>,
    @field:JsonProperty("customer")
    val customer: ShopifyCustomerDto? = null
)

data class ShopifyLineItemDto(
    @field:JsonProperty("product_id")
    val productId: String? = null,
    @field:JsonProperty("sku")
    val sku: String?,
    @field:JsonProperty("quantity")
    val quantity: Int
)

data class ShopifyCustomerDto(
    @field:JsonProperty("email")
    val email: String?
)