package com.github.abusaeed_shuvo.cryptocurrencytracker.domain.repository

import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto.CoinDetailsDto
import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto.CoinDto

interface CoinRepository {

	suspend fun getCoins(): List<CoinDto>

	suspend fun getCoinById(coinId:String): CoinDetailsDto
}