package com.plcoding.cryptotracker.crypto.domain

/**
 * Created by John Ralph Dela Rosa on 10/16/2025d.
 */
data class Coin(
    val id: String,
    val rank: Int,
    val name: String,
    val symbol: String,
    val marketCapUsd: Double,
    val priceUsd: Double,
    val changePercent24Hr: Double
)