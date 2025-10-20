package com.dp.management.service

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import org.jooq.DSLContext

class OutboxService(private val dsl: DSLContext) {

    private val objectMapper = jacksonObjectMapper()

    fun saveShopifyOrderEvent() {
//        val payload = objectMapper.writeValueAsString(event)
//        val id = UUID.randomUUID()
//
//        dsl.insertInto(DSL.table(OutboxEvent.OUTBOX_EVENT.))
//            .columns(
//                DSL.field("id"),
//                DSL.field("aggregate_type"),
//                DSL.field("aggregate_id"),
//                DSL.field("type"),
//                DSL.field("payload")
//            )
//            .values(
//                id,
//                "ShopifyOrder",              // aggregate_type
//                UUID.randomUUID(),           // aggregate_id, если у тебя нет UUID, можно сгенерировать
//                "ShopifyOrderPlacedEvent",   // type
//                payload
//            )
//            .execute()
    }
}
