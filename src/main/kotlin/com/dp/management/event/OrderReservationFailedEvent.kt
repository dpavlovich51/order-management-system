package com.dp.management.event

import com.dp.management.const.EventTypes
import com.dp.management.const.KafkaTopics
import com.dp.management.jooq.tables.pojos.OutboxEvent
import com.fasterxml.jackson.databind.ObjectMapper
import org.jooq.JSONB
import java.time.OffsetDateTime
import java.util.*

data class OrderReservationFailedEvent(
    override val id: UUID,
    override val parentId: UUID,
    override val rootId: UUID,
    val orderId: UUID,
    val message: String
) : DomainEvent(EventTypes.ORDER_RESERVATION_FAILED.code) {

    override val createdAt: OffsetDateTime = OffsetDateTime.now()

    override fun toOutboxEvent(mapper: ObjectMapper): OutboxEvent {
        return OutboxEvent(
            id,
            parentId,
            rootId,
            KafkaTopics.ORDER_FAILED,
            JSONB.jsonb(mapper.writeValueAsString(this)),
            createdAt,
            false,
            null
        )
    }
}
