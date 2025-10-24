package com.plcoding.cryptotracker.crypto.presentation.coin_list

import com.plcoding.cryptotracker.crypto.presentation.model.CoinUi

/**
 * Created by John Ralph Dela Rosa on 10/21/2025.
 */
sealed interface CoinListAction {
    data class OnCoinClick(val coinUi: CoinUi): CoinListAction
}