package com.plcoding.cryptotracker.crypto.data.networking.dto

import kotlinx.serialization.Serializable

/**
 * Created by John Ralph Dela Rosa on 10/24/2025.
 */

@Serializable
data class CoinPriceDto(
    val priceUsd: Double,
    val time: Long
)
