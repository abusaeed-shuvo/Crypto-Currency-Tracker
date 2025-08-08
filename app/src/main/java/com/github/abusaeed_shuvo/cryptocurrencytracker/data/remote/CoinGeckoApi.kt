package com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote

import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto.CoinDetailsDto
import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto.CoinDto
import retrofit2.http.GET
import retrofit2.http.Path

interface CoinGeckoApi {

	@GET("api/v3/coins/markets?vs_currency=usd&order=market_cap_desc")
	suspend fun getCoins(): List<CoinDto>

	@GET("api/v3/coins/{coinId}")
	suspend fun getCoinById(@Path("coinId") coinId: String): CoinDetailsDto
}