package com.dp.management.controller

import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/webhooks/shopify")
class ShopifyWebhookController {

    companion object {
        val log: Logger = LoggerFactory.getLogger(ShopifyWebhookController::class.java)
    }

    @PostMapping("/orders")
    fun handleOrderWebhook(@RequestBody payload: String): ResponseEntity<String> {
        log.info("Webhook with payload: {}", payload)
        return ResponseEntity.ok("OK");
    }

    @GetMapping("/orders")
    fun test(): ResponseEntity<String> {
        log.info("OK")
        return ResponseEntity.ok("OK");
    }
}