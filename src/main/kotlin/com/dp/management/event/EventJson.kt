package com.dp.management.event

import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

class EventJson {
    companion object {
        val json = Json {
            prettyPrint = true
            classDiscriminator = "type"
            serializersModule = SerializersModule {
                polymorphic(DomainEvent::class) {
                    subclass(ShopifyOrderPlacedEvent::class, ShopifyOrderPlacedEvent.serializer())
                }
            }
        }
    }
}