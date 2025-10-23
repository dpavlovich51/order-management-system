package com.dp.management.event

import com.dp.management.const.EventTypes
import com.dp.management.jooq.tables.pojos.OutboxEvent
import com.fasterxml.jackson.core.type.TypeReference
import com.fasterxml.jackson.databind.ObjectMapper
import org.jooq.JSONB
import java.math.BigDecimal
import java.time.OffsetDateTime
import java.util.*

data class OrderPlacedEvent(
    override val id: UUID,
    override val parentId: UUID,
    override val rootId: UUID,
    override val createdAt: OffsetDateTime,
    val externalId: Long,
    val totalPrice: BigDecimal,
    val currency: String,
    val customerEmail: String,
    val shopId: Int,
    val items: List<ProductItem>,
) : DomainEvent(EventTypes.ORDER_PLACED.code) {

    companion object {
        val typeRef = object : TypeReference<OrderPlacedEvent>() {}

    }

    fun getOrderId(): UUID {
        return id
    }

    override fun toOutboxEvent(mapper: ObjectMapper): OutboxEvent {
        return OutboxEvent(
            this.id,
            this.id,
            this.id,
            this.code,
            JSONB.jsonb(mapper.writeValueAsString(this)),
            OffsetDateTime.now(),
            false
        )
    }
}

data class ProductItem(
    val sku: String,
    val quantity: Int,
    val externalItemId: String?
)