package com.dp.management.service

import com.dp.management.event.ShopifyOrderPlacedEvent

interface OrderService {

    fun processShopifyOrder(order: ShopifyOrderPlacedEvent)

}
