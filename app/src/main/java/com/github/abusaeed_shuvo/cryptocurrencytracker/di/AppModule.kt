package com.github.abusaeed_shuvo.cryptocurrencytracker.di

import com.github.abusaeed_shuvo.cryptocurrencytracker.common.Constants
import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.CoinGeckoApi
import com.github.abusaeed_shuvo.cryptocurrencytracker.data.repository.CoinRepositoryImpl
import com.github.abusaeed_shuvo.cryptocurrencytracker.domain.repository.CoinRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

	@Provides
	@Singleton
	fun provideGeckoApi(): CoinGeckoApi {
		return Retrofit
			.Builder()
			.baseUrl(Constants.BASE_URL)
			.addConverterFactory(GsonConverterFactory.create())
			.build()
			.create(CoinGeckoApi::class.java)
	}

	@Provides
	@Singleton
	fun providesCoinRepository(api: CoinGeckoApi): CoinRepository {
return CoinRepositoryImpl(api)
	}
}