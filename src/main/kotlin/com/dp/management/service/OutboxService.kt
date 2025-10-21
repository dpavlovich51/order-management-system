package com.dp.management.service

import com.dp.management.event.ShopifyOrderPlacedEvent
import com.dp.management.jooq.tables.daos.OutboxEventDao
import com.dp.management.jooq.tables.pojos.OutboxEvent
import com.fasterxml.jackson.databind.ObjectMapper
import org.jooq.DSLContext
import org.jooq.JSONB
import org.springframework.stereotype.Service
import java.time.OffsetDateTime

@Service
class OutboxService(
    dsl: DSLContext,
    private val objectMapper: ObjectMapper
) {

    val outboxEventDao = OutboxEventDao(dsl.configuration())

    fun saveShopifyOrderEvent(event: ShopifyOrderPlacedEvent) {
        outboxEventDao.insert(event.toOutboxEvent(objectMapper))
    }
}

private fun ShopifyOrderPlacedEvent.toOutboxEvent(objectMapper: ObjectMapper): OutboxEvent {
    return OutboxEvent(
        eventId = this.id,
        aggregateType = "ShopifyOrder",
        type = "ShopifyOrderPlacedEvent",
        payload = JSONB.jsonb(objectMapper.writeValueAsString(this)),
        createdAt = OffsetDateTime.now(),
        processed = false
    )
}
