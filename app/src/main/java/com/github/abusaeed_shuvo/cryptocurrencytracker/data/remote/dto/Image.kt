package com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto


import com.google.gson.annotations.SerializedName

data class Image(
    val large: String,
    val small: String,
    val thumb: String
)