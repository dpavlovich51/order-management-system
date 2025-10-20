package com.dp.management.controller

import com.dp.management.dto.ShopifyWebhookDto
import com.dp.management.event.OrderItem
import com.dp.management.event.OrderPlacedEvent
import com.dp.management.service.OrderService
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.math.BigDecimal
import java.time.OffsetDateTime
import java.util.*

@RestController
@RequestMapping("/webhooks/shopify")
class ShopifyWebhookController(
    private val orderService: OrderService
) {

    companion object {
        val log: Logger = LoggerFactory.getLogger(ShopifyWebhookController::class.java)
    }

    @PostMapping("/orders")
    fun handleOrderWebhook(@RequestBody dto: ShopifyWebhookDto): ResponseEntity<Any> {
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

private fun ShopifyWebhookDto.toEvent(): OrderPlacedEvent {
    val generatedOrderId = UUID.randomUUID()

    return OrderPlacedEvent(
        orderId = generatedOrderId,
        shopifyOrderId = this.id,
        createdAt = this.createdAt ?: OffsetDateTime.now().toString(),
        totalPrice = this.totalPrice?.toBigDecimalOrNull() ?: BigDecimal.ZERO,
        currency = this.currency ?: "USD",
        customerEmail = this.customer?.email ?: "unknown@customer",
        items = this.lineItems.map {
            OrderItem(
                productId = it.productId,
                sku = it.sku ?: "UNKNOWN-SKU",
                quantity = it.quantity
            )
        }
    )
}
