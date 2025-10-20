package com.dp.management.controller

import com.dp.management.dto.ShopifyWebhookDto
import com.dp.management.event.OrderPlacedEvent
import com.dp.management.event.OrderItem
import com.dp.management.service.OrderService
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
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
        log.info("Webhook with payload: {}", dto)

//        orderService.processShopifyOrder(dto.toEvent())

        return ResponseEntity.ok("OK");
    }

    @GetMapping("/orders")
    fun test(): ResponseEntity<String> {
        log.info("OK")
        return ResponseEntity.ok("OK");
    }
}

//private fun ShopifyWebhookDto.toEvent(): OrderPlacedEvent {
//    return OrderPlacedEvent(
//        UUID.randomUUID(),
//        this.lineItems.stream()
//            .map { OrderItem(it.sku, it.quantity) }
//            .toList()
//    )
//}
