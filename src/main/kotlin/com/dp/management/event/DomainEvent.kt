package com.dp.management.event

import com.dp.management.jooq.tables.pojos.OutboxEvent
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import java.math.BigDecimal
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter

@Serializable
sealed class DomainEvent(val type: String) {

    abstract val id: Long
    abstract val createdAt: OffsetDateTime

    abstract fun toOutboxEvent(): OutboxEvent
}

object BigDecimalSerializer : KSerializer<BigDecimal> {

    override val descriptor = PrimitiveSerialDescriptor(
        "BigDecimal",
        PrimitiveKind.STRING
    )

    override fun serialize(encoder: Encoder, value: BigDecimal) =
        encoder.encodeString(value.toPlainString())

    override fun deserialize(decoder: Decoder) = BigDecimal(decoder.decodeString())
}

object OffsetDateTimeSerializer : KSerializer<OffsetDateTime> {

    override val descriptor = PrimitiveSerialDescriptor(
        "OffsetDateTime",
        PrimitiveKind.STRING
    )

    override fun serialize(encoder: Encoder, value: OffsetDateTime) =
        encoder.encodeString(value.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME))

    override fun deserialize(decoder: Decoder): OffsetDateTime =
        OffsetDateTime.parse(decoder.decodeString())
}