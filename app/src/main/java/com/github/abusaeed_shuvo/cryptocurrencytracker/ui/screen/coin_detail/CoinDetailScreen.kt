package com.github.abusaeed_shuvo.cryptocurrencytracker.ui.screen.coin_detail

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.github.abusaeed_shuvo.cryptocurrencytracker.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CoinDetailScreen(
	navController: NavController,
	viewModel: CoinDetailViewModel = hiltViewModel(), modifier: Modifier = Modifier
) {
	val state = viewModel.state.value


	Scaffold(
		modifier = modifier.fillMaxSize(), topBar = {
			CenterAlignedTopAppBar(title = {

				Text(
					"${state.coin?.marketCapRank ?: "Loading"}.${state.coin?.name ?: "..."}",
					style = MaterialTheme.typography.titleLarge,
					textAlign = TextAlign.Center,
				)
			}, navigationIcon = {
				IconButton(
					onClick = {
						navController.popBackStack()
					},
				) {
					Icon(
						Icons.AutoMirrored.Default.ArrowBack,
						"Back button",
						tint = MaterialTheme.colorScheme.onSurface
					)
				}
			})
		}) { innerPadding ->
		Box(
			modifier = modifier
				.padding(innerPadding)
				.padding(16.dp)
		) {

			state.coin?.let { coin ->

				Column(modifier = modifier.fillMaxSize()) {

					Text("Icon:")
					Row(modifier = modifier.fillMaxWidth()) {

						AsyncImage(
							model = coin.image?.thumb?.toUri(),
							contentDescription = "Coin Icon",
							error = painterResource(R.drawable.ic_error),
							placeholder = painterResource(R.drawable.ic_loading),
							modifier = modifier
								.padding(horizontal = 16.dp)
								.size(24.dp)

						)
						AsyncImage(
							model = coin.image?.small?.toUri(),
							contentDescription = "Coin Icon",
							error = painterResource(R.drawable.ic_error),
							placeholder = painterResource(R.drawable.ic_loading),
							modifier = modifier
								.padding(horizontal = 16.dp)
								.size(36.dp)

						)
						AsyncImage(
							model = coin.image?.large?.toUri(),
							contentDescription = "Coin Icon",
							error = painterResource(R.drawable.ic_error),
							placeholder = painterResource(R.drawable.ic_loading),
							modifier = modifier
								.padding(horizontal = 16.dp)
								.size(48.dp)

						)
					}
					Text("Symbol: ${coin.symbol}")
					Text("Last Updated: ${coin.lastUpdated}", modifier = modifier.fillMaxWidth())

					Text(
						"Hashing Algorithm: ${coin.hashingAlgorithm}",
						modifier = modifier.fillMaxWidth()
					)

					Text("Last Updated: ${coin.lastUpdated}", modifier = modifier.fillMaxWidth())
					HorizontalDivider()
					Text("Categories:", modifier = modifier.fillMaxWidth())
					LazyColumn(
						modifier
							.fillMaxWidth()
							.padding(8.dp)
					) {
						val categories = coin.categories ?: emptyList()
						items(categories) { category ->
							Text(category)
						}
					}
				}
			}

			if (state.error.isNotBlank()) {
				Text(
					state.error,
					color = MaterialTheme.colorScheme.error,
					textAlign = TextAlign.Center,
					modifier = modifier
						.fillMaxWidth()
						.padding(horizontal = 20.dp)

				)
			}
		}

	}

}