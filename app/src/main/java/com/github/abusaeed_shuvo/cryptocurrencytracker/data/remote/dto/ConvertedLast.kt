package com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto


import com.google.gson.annotations.SerializedName

data class ConvertedLast(
    val btc: Double,
    val eth: Double,
    val usd: Double
)