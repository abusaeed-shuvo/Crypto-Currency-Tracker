package com.github.abusaeed_shuvo.cryptocurrencytracker.ui.screen.coin_list.components

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import coil3.compose.AsyncImage
import com.github.abusaeed_shuvo.cryptocurrencytracker.R
import com.github.abusaeed_shuvo.cryptocurrencytracker.domain.model.Coin

@Composable
fun CoinListItem(
	coin: Coin,
	onItemClick: (Coin) -> Unit,
	modifier: Modifier = Modifier

) {
	Row(
		modifier = modifier
			.fillMaxWidth()
			.clickable { onItemClick(coin) }
			.padding(20.dp),
		verticalAlignment = Alignment.CenterVertically
	) {
		Text(
			"${coin.rank}",
			style = MaterialTheme.typography.titleLarge,
			modifier = modifier.padding(horizontal = 8.dp)
		)

		AsyncImage(
			model = coin.image?.toUri(),
			contentDescription = "Coin Icon",
			error = painterResource(R.drawable.ic_error),
			placeholder = painterResource(R.drawable.ic_loading),
			modifier = modifier.size(24.dp)
		)
		Column(
			horizontalAlignment = Alignment.CenterHorizontally,
			modifier = modifier.padding(horizontal = 6.dp)
		) {
			Text("${coin.name}", overflow = TextOverflow.Ellipsis)
			Text("${coin.symbol}", overflow = TextOverflow.Ellipsis)
		}
		Spacer(modifier.size(20.dp))
		Text("${coin.currentPrice}$")
		Spacer(modifier.size(20.dp))
		Text("${coin.priceChangePercentage24h}%", textAlign = TextAlign.End)
	}

}

@Preview(showBackground = true)
@Composable
private fun CoinListPrev() {
	val coin = Coin(
		1, "btc", "https://coin-images.coingecko.com/coins/images/1/large/bitcoin.png?1696501400",
		"2025-08-01T16:47:43.302Z",
		2293447793380,
		1098.0,
		"Bitcoin",
		-6.10308,
		"Btc",

		)


	CoinListItem(coin,{
		Log.d("TAG", "CoinListPrev: ${coin.symbol} clicked")
	})
}