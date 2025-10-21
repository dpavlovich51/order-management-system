package com.dp.management.service

import com.dp.management.event.DomainEvent
import com.dp.management.jooq.tables.OutboxEvent.Companion.OUTBOX_EVENT
import com.dp.management.jooq.tables.daos.OutboxEventDao
import com.dp.management.jooq.tables.pojos.OutboxEvent
import org.jooq.DSLContext
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Isolation
import org.springframework.transaction.annotation.Transactional
import java.time.OffsetDateTime

@Service
class OutboxService(val dsl: DSLContext) {

    val outboxEventDao = OutboxEventDao(dsl.configuration())

    @Transactional(isolation = Isolation.READ_COMMITTED)
    fun store(event: DomainEvent) {
        outboxEventDao.insert(event.toOutboxEvent())
    }

    fun fetchUnprocessed(): List<OutboxEvent> {
        return outboxEventDao.fetchByProcessed(false)
    }

    fun markProcessed(eventId: Long) {
        dsl.update(OUTBOX_EVENT)
            .set(OUTBOX_EVENT.PROCESSED, true)
            .set(OUTBOX_EVENT.PROCESSED_AT, OffsetDateTime.now())
            .where(OUTBOX_EVENT.EVENT_ID.eq(eventId))
            .execute()
    }

}
