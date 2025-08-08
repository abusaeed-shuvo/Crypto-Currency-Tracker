package com.github.abusaeed_shuvo.cryptocurrencytracker.domain.use_case.get_coin_list

import com.github.abusaeed_shuvo.cryptocurrencytracker.common.Resource
import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto.toCoin
import com.github.abusaeed_shuvo.cryptocurrencytracker.domain.model.Coin
import com.github.abusaeed_shuvo.cryptocurrencytracker.domain.repository.CoinRepository
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class GetCoinListUseCase @Inject constructor(
	private val repository: CoinRepository
) {

	operator fun invoke() = flow {
		try {
			emit(Resource.Loading<List<Coin>>())
			val coins = repository.getCoins().map { it.toCoin() }
			emit(Resource.Success<List<Coin>>(coins))
		} catch (e: HttpException) {
			emit(Resource.Error<List<Coin>>(e.localizedMessage ?: "An unexpected error occured"))
		} catch (e: IOException) {
			emit(Resource.Error<List<Coin>>("Couldn't reach server. Check your internet connection."))
		}
	}
}