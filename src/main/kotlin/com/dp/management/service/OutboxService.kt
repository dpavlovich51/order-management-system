package com.dp.management.service

import com.dp.management.event.ShopifyOrderPlacedEvent
import com.dp.management.jooq.tables.daos.OutboxEventDao
import com.fasterxml.jackson.databind.ObjectMapper
import org.jooq.DSLContext
import org.jooq.JSONB
import org.springframework.stereotype.Service
import java.time.OffsetDateTime
import java.util.*

@Service
class OutboxService(
    dsl: DSLContext,
    private val objectMapper: ObjectMapper
) {

    val outboxEventDao = OutboxEventDao(dsl.configuration())

    fun saveShopifyOrderEvent(event: ShopifyOrderPlacedEvent) {
        outboxEventDao.insert(
            com.dp.management.jooq.tables.pojos.OutboxEvent(
                id = UUID.randomUUID(),
                aggregateType = "ShopifyOrder",
                aggregateId = UUID.randomUUID(),
                type = "ShopifyOrderPlacedEvent",
                payload = JSONB.jsonb(objectMapper.writeValueAsString(event)),
                createdAt = OffsetDateTime.now(),
                processed = false
            )
        )
    }
}
