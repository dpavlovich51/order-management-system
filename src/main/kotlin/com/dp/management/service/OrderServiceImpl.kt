package com.dp.management.service

import com.dp.management.event.ShopifyOrderPlacedEvent
import com.fasterxml.jackson.databind.ObjectMapper
import org.jooq.DSLContext
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class OrderServiceImpl(
    private val dsl: DSLContext,
    private val mapper: ObjectMapper,
) : OrderService {

    companion object {
        val log: Logger = LoggerFactory.getLogger(OrderServiceImpl::class.java)
    }

    @Transactional
    override fun processShopifyOrder(order: ShopifyOrderPlacedEvent) {
        log.info("New event '${order::class.java.typeName}': ${order.orderId}")

//        dsl.

    }
}