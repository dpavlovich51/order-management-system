package com.dp.management.service

import com.dp.management.event.OrderPlacedEvent

interface OrderService {

    fun processShopifyOrder(order: OrderPlacedEvent)

}
