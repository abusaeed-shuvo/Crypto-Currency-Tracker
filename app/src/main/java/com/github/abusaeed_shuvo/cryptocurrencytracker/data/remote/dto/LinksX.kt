package com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto


import com.google.gson.annotations.SerializedName

data class LinksX(
    @SerializedName("announcement_url")
    val announcementUrl: List<Any?>,
    @SerializedName("bitcointalk_thread_identifier")
    val bitcointalkThreadIdentifier: Any?,
    @SerializedName("blockchain_site")
    val blockchainSite: List<String>,
    @SerializedName("chat_url")
    val chatUrl: List<Any?>,
    @SerializedName("facebook_username")
    val facebookUsername: String,
    val homepage: List<String>,
    @SerializedName("official_forum_url")
    val officialForumUrl: List<Any?>,
    @SerializedName("repos_url")
    val reposUrl: ReposUrl,
    @SerializedName("snapshot_url")
    val snapshotUrl: Any?,
    @SerializedName("subreddit_url")
    val subredditUrl: String,
    @SerializedName("telegram_channel_identifier")
    val telegramChannelIdentifier: String,
    @SerializedName("twitter_screen_name")
    val twitterScreenName: String,
    val whitepaper: String
)