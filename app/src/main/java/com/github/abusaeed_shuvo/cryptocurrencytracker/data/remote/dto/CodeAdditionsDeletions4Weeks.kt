package com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto


import com.google.gson.annotations.SerializedName

data class CodeAdditionsDeletions4Weeks(
    val additions: Int,
    val deletions: Int
)