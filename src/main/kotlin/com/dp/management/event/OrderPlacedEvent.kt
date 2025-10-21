package com.dp.management.event

import com.dp.management.const.EventTypes
import com.dp.management.jooq.tables.pojos.OutboxEvent
import kotlinx.serialization.Serializable
import org.jooq.JSONB
import java.math.BigDecimal
import java.time.OffsetDateTime

@Serializable
open class OrderPlacedEvent(
    override val id: Long,
    @Serializable(with = OffsetDateTimeSerializer::class)
    override val createdAt: OffsetDateTime,
    @Serializable(with = BigDecimalSerializer::class)
    val totalPrice: BigDecimal,
    val currency: String,
    val customerEmail: String,
    val shopId: Int,
    val items: List<ProductItem>,
) : DomainEvent(EventTypes.ORDER_PLACED_EVENT.code) {

    override fun toOutboxEvent(): OutboxEvent {
        return OutboxEvent(
            eventId = this.id,
            aggregateType = "ShopifyOrder",
            type = this.type,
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
}

@Serializable
data class ProductItem(
    val sku: String,
    val quantity: Int,
    val externalItemId: String?
)