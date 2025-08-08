package com.github.abusaeed_shuvo.cryptocurrencytracker.ui.screen.coin_detail.components

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun AdditionalNoticeList(
	modifier: Modifier = Modifier
) {
	Box(modifier) {
		Text(text = "AdditionalNoticeList")
	}
}

@Preview(name = "AdditionalNoticeList")
@Composable
private fun PreviewAdditionalNoticeList() {
	AdditionalNoticeList()
}