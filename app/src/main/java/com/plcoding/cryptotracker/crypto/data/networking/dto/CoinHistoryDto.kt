package com.plcoding.cryptotracker.crypto.data.networking.dto

import com.plcoding.cryptotracker.crypto.domain.CoinPrice
import kotlinx.serialization.Serializable

/**
 * Created by John Ralph Dela Rosa on 10/24/2025.
 */
@Serializable
data class CoinHistoryDto(
    val data: List<CoinPriceDto>
)