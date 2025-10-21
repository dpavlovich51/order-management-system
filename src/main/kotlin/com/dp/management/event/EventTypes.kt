package com.dp.management.event

import kotlin.reflect.KClass

enum class EventTypes(val code: Int, val clazz: KClass<ShopifyOrderPlacedEvent>) {
    SHOPIFY_ORDER_PLACED_EVENT(code = 1, clazz = ShopifyOrderPlacedEvent::class)
}
