package com.dp.management.service

import org.springframework.stereotype.Service
import kotlin.random.Random

@Service
class WMSServiceImpl : WMSService {
    override fun tryReserve(sku: String, quantity: Int): Boolean {
        return Random.nextInt(10) % 3 != 0
    }
}