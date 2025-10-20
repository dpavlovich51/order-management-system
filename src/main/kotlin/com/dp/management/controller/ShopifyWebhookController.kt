package com.dp.management.controller

import com.dp.management.dto.ShopifyWebhookDto
import com.dp.management.event.ProductItem
import com.dp.management.event.ShopifyOrderPlacedEvent
import com.dp.management.service.OrderService
import jakarta.validation.Valid
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.math.BigDecimal
import java.time.OffsetDateTime

@RestController
@RequestMapping("/webhooks/shopify")
class ShopifyWebhookController(
    private val orderService: OrderService
) {

    companion object {
        val log: Logger = LoggerFactory.getLogger(ShopifyWebhookController::class.java)
    }

    @PostMapping("/orders")
    fun handleOrderWebhook(@Valid @RequestBody dto: ShopifyWebhookDto): ResponseEntity<Any> {
        log.info("📦 Received Shopify webhook payload: {}", dto)

        orderService.processShopifyOrder(dto.toEvent())

        return ResponseEntity.ok("OK");
    }

    @GetMapping("/orders")
    fun test(): ResponseEntity<String> {
        log.info("OK")
        return ResponseEntity.ok("OK");
    }
}

private fun ShopifyWebhookDto.toEvent(): ShopifyOrderPlacedEvent {
    return ShopifyOrderPlacedEvent(
        orderId = this.externalId,
        createdAt = this.createdAt ?: OffsetDateTime.now().toString(),
        totalPrice = this.totalPrice?.toBigDecimalOrNull() ?: BigDecimal.ZERO,
        currency = this.currency ?: "USD",
        customerEmail = this.customer?.email ?: "unknown@customer",
        items = this.lineItems.map {
            ProductItem(
                shopifyItemId = it.productId,
                sku = it.sku,
                quantity = it.quantity
            )
        }
    )
}
