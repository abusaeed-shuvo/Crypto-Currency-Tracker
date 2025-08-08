package com.github.abusaeed_shuvo.cryptocurrencytracker.ui.screen.coin_detail

import com.github.abusaeed_shuvo.cryptocurrencytracker.domain.model.CoinDetails

data class CoinDetailState(
	val isLoading: Boolean = false,
	val coin: CoinDetails? = null,
	val error: String = ""
) {
}