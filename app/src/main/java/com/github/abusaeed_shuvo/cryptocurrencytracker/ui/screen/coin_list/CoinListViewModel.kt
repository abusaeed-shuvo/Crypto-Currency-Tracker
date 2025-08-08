package com.github.abusaeed_shuvo.cryptocurrencytracker.ui.screen.coin_list

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.github.abusaeed_shuvo.cryptocurrencytracker.common.Resource
import com.github.abusaeed_shuvo.cryptocurrencytracker.domain.use_case.get_coin_list.GetCoinListUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class CoinListViewModel @Inject constructor(
	private val getCoinListUseCase: GetCoinListUseCase
) : ViewModel() {
	private val _state = mutableStateOf(CoinListState())
	val state = _state

	init {
		getCoins()
	}

	fun refreshCoin() {
		getCoins()
	}

	private fun getCoins() {
		getCoinListUseCase().onEach { result ->
			when (result) {
				is Resource.Error   -> {
					_state.value = CoinListState(
						error = result.message ?: "An unexpected error occurred!"
					)
				}

				is Resource.Loading -> {
					_state.value = CoinListState(isLoading = true)

				}

				is Resource.Success -> {
					_state.value = CoinListState(coins = result.data ?: emptyList())
				}
			}
		}.launchIn(viewModelScope)
	}
}