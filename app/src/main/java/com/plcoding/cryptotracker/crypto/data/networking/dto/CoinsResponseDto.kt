package com.plcoding.cryptotracker.crypto.data.networking.dto

import kotlinx.serialization.Serializable

/**
 * Created by John Ralph Dela Rosa on 10/21/2025.
 */
@Serializable
data class CoinsResponseDto(
    val data: List<CoinDto>
)
