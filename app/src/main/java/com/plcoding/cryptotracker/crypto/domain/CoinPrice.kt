package com.plcoding.cryptotracker.crypto.domain

import java.time.ZonedDateTime

/**
 * Created by John Ralph Dela Rosa on 10/24/2025.
 */
data class CoinPrice(
    val priceUsd: Double,
    val dateTime: ZonedDateTime,

)