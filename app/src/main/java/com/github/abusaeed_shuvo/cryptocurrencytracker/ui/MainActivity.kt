package com.github.abusaeed_shuvo.cryptocurrencytracker.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.github.abusaeed_shuvo.cryptocurrencytracker.common.Constants
import com.github.abusaeed_shuvo.cryptocurrencytracker.ui.screen.coin_detail.CoinDetailScreen
import com.github.abusaeed_shuvo.cryptocurrencytracker.ui.screen.coin_list.CoinListScreen
import com.github.abusaeed_shuvo.cryptocurrencytracker.ui.theme.CryptoCurrencyTrackerTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		enableEdgeToEdge()
		setContent {
			CryptoCurrencyTrackerTheme {
				val navController = rememberNavController()
				Surface(color = MaterialTheme.colorScheme.surface) {
					NavHost(
						navController = navController,
						startDestination = NavRoute.CoinListScreen.route
					) {
						composable(route = NavRoute.CoinListScreen.route) {
							CoinListScreen(navController = navController)
						}
						composable(
							route = NavRoute.CoinDetailScreen.route,
							arguments = listOf(navArgument(Constants.PARAMS_COIN_ID) {
								type = NavType.StringType
							})
						) {
							CoinDetailScreen(navController)
						}
					}

				}

			}
		}
	}
}

