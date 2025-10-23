package com.dp.management.controller

import com.dp.management.const.ShopIds
import com.dp.management.dto.ShopifyWebhookDto
import com.dp.management.event.OrderPlacedEvent
import com.dp.management.event.ProductItem
import com.dp.management.service.OutboxService
import jakarta.validation.Valid
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.math.BigDecimal
import java.time.OffsetDateTime
import java.util.*

@RestController
@RequestMapping("/webhooks/shopify")
class ShopifyWebhookController(
    private val outboxService: OutboxService
) {

    companion object {
        val log: Logger = LoggerFactory.getLogger(ShopifyWebhookController::class.java)
    }

    @PostMapping("/orders")
    fun handleOrderWebhook(@Valid @RequestBody dto: ShopifyWebhookDto): ResponseEntity<Any> {
        log.info("📦 Received Shopify webhook payload: {}", dto)

        outboxService.store(dto.toEvent())

        return ResponseEntity.ok("OK")
    }
}

private fun ShopifyWebhookDto.toEvent(): OrderPlacedEvent {
    val id = UUID.randomUUID()
    return OrderPlacedEvent(
        id = id,
        parentId = id,
        rootId = id,
        externalId = this.externalId,
        createdAt = this.createdAt?.let { str -> OffsetDateTime.parse(str) }
            ?: OffsetDateTime.now(),
        totalPrice = this.totalPrice?.toBigDecimalOrNull() ?: BigDecimal.ZERO,
        currency = this.currency ?: "USD",
        customerEmail = this.customer?.email ?: "unknown@customer",
        shopId = ShopIds.SHOPIFY_SHOP.code,
        items = this.lineItems.map {
            ProductItem(
                externalItemId = it.productId,
                sku = it.sku,
                quantity = it.quantity
            )
        }
    )
}
