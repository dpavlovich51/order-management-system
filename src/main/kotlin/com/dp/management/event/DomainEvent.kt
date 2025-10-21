package com.dp.management.event

import com.dp.management.jooq.tables.pojos.OutboxEvent
import com.fasterxml.jackson.databind.ObjectMapper
import java.time.OffsetDateTime

sealed class DomainEvent(val code: String) {

    abstract val id: Long
    abstract val createdAt: OffsetDateTime

    abstract fun toOutboxEvent(json: ObjectMapper): OutboxEvent
}