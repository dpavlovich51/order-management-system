package com.dp.management.service

import com.dp.management.event.DomainEvent
import com.dp.management.event.EventJson
import com.dp.management.event.ShopifyOrderPlacedEvent
import com.dp.management.jooq.tables.daos.OutboxEventDao
import com.dp.management.jooq.tables.pojos.OutboxEvent
import org.jooq.DSLContext
import org.jooq.JSONB
import org.springframework.stereotype.Service
import java.time.OffsetDateTime

@Service
class OutboxService(dsl: DSLContext) {

    val outboxEventDao = OutboxEventDao(dsl.configuration())

    fun store(event: ShopifyOrderPlacedEvent) {
        outboxEventDao.insert(event.toOutboxEvent())
    }
}

private fun ShopifyOrderPlacedEvent.toOutboxEvent(): OutboxEvent {
    return OutboxEvent(
        eventId = this.id,
        aggregateType = "ShopifyOrder",
        type = "ShopifyOrderPlacedEvent",
        payload = JSONB.jsonb(
            EventJson.json.encodeToString(
                DomainEvent.serializer(),
                this
            )
        ),
        createdAt = OffsetDateTime.now(),
        processed = false
    )
}
