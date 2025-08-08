package com.github.abusaeed_shuvo.cryptocurrencytracker.domain.use_case.get_coin


import com.github.abusaeed_shuvo.cryptocurrencytracker.common.Resource
import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto.toCoin
import com.github.abusaeed_shuvo.cryptocurrencytracker.domain.model.CoinDetails
import com.github.abusaeed_shuvo.cryptocurrencytracker.domain.repository.CoinRepository
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class GetCoinUseCase @Inject constructor(
	private val repository: CoinRepository
) {
	operator fun invoke(coinId: String) = flow {
		try {
			emit(Resource.Loading<CoinDetails>())
			val coin = repository.getCoinById(coinId).toCoin()
			emit(Resource.Success<CoinDetails>(coin))
		} catch (e: HttpException) {
			emit(Resource.Error<CoinDetails>(e.localizedMessage ?: "An unexpected error occured"))
		} catch (e: IOException) {
			emit(Resource.Error<CoinDetails>("Couldn't reach server. Check your internet connection."))
		}
	}
}