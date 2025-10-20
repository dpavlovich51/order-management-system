package com.dp.management.dto

import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.Positive

data class ShopifyWebhookDto(
    @field:Positive(message = "ID must be positive")
    @field:JsonProperty("id")
    val externalId: Long,
    @field:JsonProperty("created_at")
    val createdAt: String?,
    @field:JsonProperty("total_price")
    val totalPrice: String?,
    @field:JsonProperty("currency")
    val currency: String?,
    @field:NotEmpty(message = "Line items cannot be empty")
    @field:JsonProperty("line_items")
    val lineItems: List<ShopifyLineItemDto>,
    @field:JsonProperty("customer")
    val customer: ShopifyCustomerDto? = null
)

data class ShopifyLineItemDto(
    @field:JsonProperty("product_id")
    val productId: String? = null,
    @field:NotBlank(message = "SKU is required")
    @field:JsonProperty("sku")
    val sku: String,
    @field:Positive(message = "SKU is required")
    @field:JsonProperty("quantity")
    val quantity: Int
)

data class ShopifyCustomerDto(
    @field:JsonProperty("email")
    val email: String?
)