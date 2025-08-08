package com.github.abusaeed_shuvo.cryptocurrencytracker.ui.screen.coin_list

import com.github.abusaeed_shuvo.cryptocurrencytracker.domain.model.Coin

data class CoinListState(
	val isLoading: Boolean = false,
	val coins: List<Coin> = emptyList(),
	val error: String = ""
)
