package com.github.abusaeed_shuvo.cryptocurrencytracker.domain.model

import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto.CoinDto
import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto.Roi
import kotlinx.serialization.SerialName

data class Coin(
	val rank: Int,

	val id: String,
	val image: String?,
	val lastUpdated: String,
	val marketCap: Long,
	val currentPrice: Double,
	val name: String,
	val priceChangePercentage24h: Double,
	val symbol: String

)

