package com.dp.management.event

import com.dp.management.jooq.tables.pojos.OutboxEvent
import com.fasterxml.jackson.databind.ObjectMapper
import java.time.OffsetDateTime
import java.util.*

sealed class DomainEvent(val code: String) {

    abstract val id: UUID
    abstract val parentId: UUID
    abstract val rootId: UUID
    abstract val createdAt: OffsetDateTime

    abstract fun toOutboxEvent(mapper: ObjectMapper): OutboxEvent
}