package com.dp.management.service

interface WMSService {

    fun tryReserve(sku: String, quantity: Int): Boolean

}

data class ReservedResponse(
    val sku: String,
    val qty: Int,
)
