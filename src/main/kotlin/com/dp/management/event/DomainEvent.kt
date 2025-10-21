package com.dp.management.event

import java.time.OffsetDateTime

open class DomainEvent(
    val id: Long,
    val createdAt: OffsetDateTime,
)
