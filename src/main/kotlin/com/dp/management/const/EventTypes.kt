package com.dp.management.const

import com.dp.management.event.OrderPlacedEvent
import kotlin.reflect.KClass

enum class EventTypes(val code: String, val clazz: KClass<OrderPlacedEvent>) {

    ORDER_PLACED_EVENT(code = KafkaTopics.ORDER_PLACED, clazz = OrderPlacedEvent::class),
    ;

    companion object {
        private val map = EventTypes.entries.associateBy(EventTypes::code)
        fun fromCode(code: String) = map[code]
    }
}
