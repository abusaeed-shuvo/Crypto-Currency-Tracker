package com.github.abusaeed_shuvo.cryptocurrencytracker.domain.model

import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto.CommunityData
import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto.Description
import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto.DetailPlatforms
import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto.DeveloperData
import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto.Image
import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto.LinksX
import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto.Localization
import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto.MarketData
import com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto.Platforms

data class CoinDetails(
	val additionalNotices: List<Any?>?,
	val assetPlatformId: Any?,
	val blockTimeInMinutes: Int?,
	val categories: List<String>?,
	val communityData: CommunityData?,
	val countryOrigin: String?,
	val description: Description?,
	val detailPlatforms: DetailPlatforms?,
	val developerData: DeveloperData?,
	val genesisDate: String?,
	val hashingAlgorithm: String?,
	val id: String?,
	val image: Image?,
	val lastUpdated: String?,
	val links: LinksX?,
	val localization: Localization?,
	val marketCapRank: Int?,
	val marketData: MarketData?,
	val name: String?,
	val platforms: Platforms?,
	val previewListing: Boolean?,
	val publicNotice: Any?,
	val sentimentVotesDownPercentage: Double?,
	val sentimentVotesUpPercentage: Double?,
	val symbol: String?,
	val watchlistPortfolioUsers: Int?,
	val webSlug: String?
)
