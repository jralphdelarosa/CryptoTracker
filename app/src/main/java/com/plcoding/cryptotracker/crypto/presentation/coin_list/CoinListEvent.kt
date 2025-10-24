package com.plcoding.cryptotracker.crypto.presentation.coin_list

import com.plcoding.cryptotracker.core.domain.util.NetworkError

/**
 * Created by John Ralph Dela Rosa on 10/23/2025.
 */
sealed interface CoinListEvent {
    data class Error(val error: NetworkError): CoinListEvent
}