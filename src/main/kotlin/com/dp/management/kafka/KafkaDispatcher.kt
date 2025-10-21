package com.dp.management.kafka

import com.dp.management.service.OutboxService
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Component

@Component
class KafkaDispatcher(
    private val outboxService: OutboxService,
    private val kafkaTemplate: KafkaTemplate<String, String>
) {

    @Scheduled(fixedDelay = 1_000)
    fun dispatch() {
        outboxService.fetchUnprocessed()
            .forEach {
                try {
                    kafkaTemplate.send(it.type!!, it.payload.toString())
                        .get()
                    outboxService.markProcessed(it.eventId!!)
                } catch (ex: Exception) {
                    println("Failed to send event ${it.eventId}: ${ex.message}")
                }
            }
    }
}
