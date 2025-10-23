package com.dp.management.service

import com.dp.management.event.DomainEvent
import com.dp.management.jooq.tables.OutboxEvent.Companion.OUTBOX_EVENT
import com.dp.management.jooq.tables.daos.OutboxEventDao
import com.dp.management.jooq.tables.pojos.OutboxEvent
import com.fasterxml.jackson.databind.ObjectMapper
import org.jooq.DSLContext
import org.springframework.stereotype.Service
import java.time.OffsetDateTime
import java.util.*

@Service
class OutboxService(
    val dsl: DSLContext,
    val objectMapper: ObjectMapper
) {

    val outboxEventDao = OutboxEventDao(dsl.configuration())

    fun store(event: DomainEvent) {
        outboxEventDao.insert(event.toOutboxEvent(objectMapper))
    }

    fun store(tx: DSLContext, event: DomainEvent) {
        val entity = event.toOutboxEvent(objectMapper)

        tx.insertInto(com.dp.management.jooq.tables.references.OUTBOX_EVENT)
            .set(tx.newRecord(com.dp.management.jooq.tables.references.OUTBOX_EVENT).apply {
                this@apply.eventId = entity.eventId
                this@apply.parentId = entity.parentId
                this@apply.rootId = entity.rootId
                this@apply.type = entity.type
                this@apply.payload = entity.payload
                this@apply.createdAt = entity.createdAt
                this@apply.processed = entity.processed
                this@apply.processedAt = entity.processedAt
            }).execute()
    }

    fun fetchUnprocessed(count: Int): List<OutboxEvent> {
        return dsl.selectFrom(OUTBOX_EVENT)
            .where(OUTBOX_EVENT.PROCESSED.eq(false))
            .limit(count)
            .fetchInto(OutboxEvent::class.java)
    }

    fun markProcessed(eventId: UUID) {
        dsl.update(OUTBOX_EVENT)
            .set(OUTBOX_EVENT.PROCESSED, true)
            .set(OUTBOX_EVENT.PROCESSED_AT, OffsetDateTime.now())
            .where(OUTBOX_EVENT.EVENT_ID.eq(eventId))
            .execute()
    }

}
