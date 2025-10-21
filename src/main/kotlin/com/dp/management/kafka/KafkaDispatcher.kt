package com.dp.management.kafka

import com.dp.management.controller.ShopifyWebhookController
import com.dp.management.service.OutboxService
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Component
import java.util.concurrent.CompletableFuture
import java.util.concurrent.TimeUnit

private const val COUNT_OF_BATCH = 10

@Component
class KafkaDispatcher(
    private val outboxService: OutboxService,
    private val kafkaTemplate: KafkaTemplate<String, String>
) {
    companion object {
        val log: Logger = LoggerFactory.getLogger(ShopifyWebhookController::class.java)
    }

    @Scheduled(fixedDelay = 1_000)
    fun dispatch() {
        CompletableFuture.allOf(
            *outboxService.fetchUnprocessed(COUNT_OF_BATCH)
                .map {
                    log.info("GGG: {}", it.payload.toString())
                    kafkaTemplate.send(it.type!!, it.payload.toString())
                        .orTimeout(1, TimeUnit.SECONDS)
                        .whenComplete { _, err ->
                            if (err != null) {
                                log.error("Failed to send event ${it.eventId}: ${err.message}")
                                return@whenComplete
                            }
                            outboxService.markProcessed(it.eventId!!)
                            log.info("Event: {} processed", it.eventId)
                        }
                }.toTypedArray()
        ).join()
    }
}
