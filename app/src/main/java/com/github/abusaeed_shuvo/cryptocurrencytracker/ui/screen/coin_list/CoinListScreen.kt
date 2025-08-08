package com.github.abusaeed_shuvo.cryptocurrencytracker.ui.screen.coin_list

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.github.abusaeed_shuvo.cryptocurrencytracker.ui.NavRoute
import com.github.abusaeed_shuvo.cryptocurrencytracker.ui.screen.coin_list.components.CoinListItem


@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterialApi::class)
@Composable
fun CoinListScreen(
	navController: NavController,
	modifier: Modifier = Modifier,
	viewModel: CoinListViewModel = hiltViewModel()
) {
	val state = viewModel.state.value
	val pullRefreshState = rememberPullRefreshState(
		refreshing = state.isLoading, onRefresh = { viewModel.refreshCoin() })
	Scaffold(modifier = Modifier.fillMaxSize(), topBar = {
		CenterAlignedTopAppBar(title = { Text("Coin List") }, actions = {
			IconButton(onClick = { viewModel.refreshCoin() }) {
				Icon(Icons.Default.Search, "Search", tint = MaterialTheme.colorScheme.onSurface)
			}
			IconButton(onClick = { viewModel.refreshCoin() }) {
				Icon(
					Icons.Default.Refresh,
					"Refresh list",
					tint = MaterialTheme.colorScheme.onSurface
				)
			}
		})
	}) { innerPadding ->


		Box(
			modifier = modifier
				.padding(innerPadding)
				.fillMaxSize()
		) {
			PullRefreshIndicator(
				refreshing = state.isLoading,
				state = pullRefreshState,
				modifier = modifier.align(Alignment.TopCenter)
			)
			LazyColumn(modifier = modifier.fillMaxSize()) {
				items(state.coins) { coin ->
					CoinListItem(coin = coin, onItemClick = {
						Log.d("TAG", "CoinListScreen: ${coin.id}")
						navController.navigate(NavRoute.CoinDetailScreen.createRoute(coin.id))
					})

				}
			}


			if (state.error.isNotBlank()) {
				Text(
					text = state.error,
					color = MaterialTheme.colorScheme.error,
					textAlign = TextAlign.Center,
					modifier = Modifier
						.fillMaxWidth()
						.padding(horizontal = 20.dp)
						.align(Alignment.Center)
				)
			}

		}
	}
}