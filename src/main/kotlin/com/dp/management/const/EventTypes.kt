package com.dp.management.const

import com.dp.management.event.OrderPlacedEvent
import kotlin.reflect.KClass

enum class EventTypes(val code: String, val clazz: KClass<OrderPlacedEvent>) {

    ORDER_PLACED(code = KafkaTopics.ORDER_PLACED, clazz = OrderPlacedEvent::class),
    ORDER_RESERVATION_FAILED(code = KafkaTopics.ORDER_FAILED, clazz = OrderPlacedEvent::class),
    ;

    companion object {
        private val map = EventTypes.entries.associateBy(EventTypes::code)
        fun fromCode(code: String) = map[code]
    }
}
