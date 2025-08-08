package com.github.abusaeed_shuvo.cryptocurrencytracker.data.remote.dto


import com.github.abusaeed_shuvo.cryptocurrencytracker.domain.model.CoinDetails
import com.google.gson.annotations.SerializedName

data class CoinDetailsDto(
	@SerializedName("additional_notices")
	val additionalNotices: List<Any?>,
	@SerializedName("asset_platform_id")
	val assetPlatformId: Any?,
	@SerializedName("block_time_in_minutes")
	val blockTimeInMinutes: Int,
	val categories: List<String>,
	@SerializedName("community_data")
	val communityData: CommunityData,
	@SerializedName("country_origin")
	val countryOrigin: String,
	val description: Description,
	@SerializedName("detail_platforms")
	val detailPlatforms: DetailPlatforms,
	@SerializedName("developer_data")
	val developerData: DeveloperData,
	@SerializedName("genesis_date")
	val genesisDate: String,
	@SerializedName("hashing_algorithm")
	val hashingAlgorithm: String,
	@SerializedName("ico_data")
	val icoData: IcoData,
	val id: String,
	val image: Image,
	@SerializedName("last_updated")
	val lastUpdated: String?,
	val links: LinksX,
	val localization: Localization,
	@SerializedName("market_cap_rank")
	val marketCapRank: Int,
	@SerializedName("market_data")
	val marketData: MarketData,
	val name: String,
	val platforms: Platforms,
	@SerializedName("preview_listing")
	val previewListing: Boolean,
	@SerializedName("public_notice")
	val publicNotice: Any?,
	@SerializedName("sentiment_votes_down_percentage")
	val sentimentVotesDownPercentage: Double,
	@SerializedName("sentiment_votes_up_percentage")
	val sentimentVotesUpPercentage: Double,
	@SerializedName("status_updates")
	val statusUpdates: List<Any?>,
	val symbol: String,
	val tickers: List<Ticker>,
	@SerializedName("watchlist_portfolio_users")
	val watchlistPortfolioUsers: Int,
	@SerializedName("web_slug")
	val webSlug: String
)

fun CoinDetailsDto.toCoin(): CoinDetails {
	return CoinDetails(
		additionalNotices = additionalNotices,
		assetPlatformId = assetPlatformId,
		blockTimeInMinutes = blockTimeInMinutes,
		categories = categories,
		communityData = communityData,
		countryOrigin = countryOrigin,
		description = description,
		detailPlatforms = detailPlatforms,
		developerData = developerData,
		genesisDate = genesisDate,
		hashingAlgorithm = hashingAlgorithm,
		id = id,
		image = image,
		lastUpdated = lastUpdated ?: "",
		links = links,
		localization = localization,
		marketCapRank = marketCapRank,
		marketData = marketData,
		name = name,
		platforms = platforms,
		previewListing = previewListing,
		publicNotice = publicNotice,
		sentimentVotesDownPercentage = sentimentVotesDownPercentage,
		sentimentVotesUpPercentage = sentimentVotesUpPercentage,
		symbol = symbol,
		watchlistPortfolioUsers = watchlistPortfolioUsers,
		webSlug = webSlug
	)
}