package com.github.abusaeed_shuvo.cryptocurrencytracker.ui

import com.github.abusaeed_shuvo.cryptocurrencytracker.common.Constants

sealed class NavRoute(val route: String) {
	object CoinListScreen : NavRoute("coin_list_screen")
	object CoinDetailScreen : NavRoute("coin_detail_screen/{${Constants.PARAMS_COIN_ID}}") {
		fun createRoute(coinId: String) = "coin_detail_screen/$coinId"
	}
}//	{
//		fun passId(coinId: String): String = "coin_detail_screen/$coinId"
//		const val ROUTE_WITH_ARG = "coin_detail_screen/{coinId}"
//	}