package com.dp.management.event

import com.dp.management.const.EventTypes
import com.dp.management.jooq.tables.pojos.OutboxEvent
import com.fasterxml.jackson.databind.ObjectMapper
import org.jooq.JSONB
import java.math.BigDecimal
import java.time.OffsetDateTime

open class OrderPlacedEvent(
    override val id: Long,
    override val createdAt: OffsetDateTime,
    val totalPrice: BigDecimal,
    val currency: String,
    val customerEmail: String,
    val shopId: Int,
    val items: List<ProductItem>,
) : DomainEvent(EventTypes.ORDER_PLACED_EVENT.code) {

    override fun toOutboxEvent(json: ObjectMapper): OutboxEvent {
        return OutboxEvent(
            eventId = this.id,
            aggregateType = "ShopifyOrder",
            type = this.code,
            payload = JSONB.jsonb(json.writeValueAsString(this)),
            createdAt = OffsetDateTime.now(),
            processed = false
        )
    }
}

data class ProductItem(
    val sku: String,
    val quantity: Int,
    val externalItemId: String?
)