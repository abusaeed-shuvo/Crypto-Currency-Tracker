package com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto


import com.google.gson.annotations.SerializedName

data class RoiX(
    val currency: String,
    val percentage: Double,
    val times: Double
)