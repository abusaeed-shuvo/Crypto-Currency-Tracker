package com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto


import com.google.gson.annotations.SerializedName

data class ReposUrl(
    val bitbucket: List<Any?>,
    val github: List<String>
)