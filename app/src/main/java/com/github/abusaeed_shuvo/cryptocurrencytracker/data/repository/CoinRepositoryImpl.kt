package com.github.abusaeed_shuvo.cryptocurrencytracker.data.repository

import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.CoinGeckoApi
import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto.CoinDetailsDto
import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto.CoinDto
import com.github.abusaeed_shuvo.cryptocurrencytracker.domain.repository.CoinRepository
import javax.inject.Inject

class CoinRepositoryImpl @Inject constructor(
	private val api: CoinGeckoApi
) : CoinRepository {
	override suspend fun getCoins(): List<CoinDto> {
		return api.getCoins()
	}

	override suspend fun getCoinById(coinId: String): CoinDetailsDto {
		return api.getCoinById(coinId)
	}
}