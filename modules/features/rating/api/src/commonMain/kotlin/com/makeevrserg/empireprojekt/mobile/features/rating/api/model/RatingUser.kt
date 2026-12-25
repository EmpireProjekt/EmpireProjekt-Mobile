package com.makeevrserg.empireprojekt.mobile.features.rating.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RatingUser(
    @SerialName("id")
    val id: RatingUserId,
    @SerialName("minecraftUUID")
    val minecraftUUID: String,
    @SerialName("minecraftName")
    val minecraftName: String,
    @SerialName("lastUpdated")
    val lastUpdated: Long,
    @SerialName("totalRating")
    val totalRating: Long,
    @SerialName("ratingVotes")
    val ratingVotes: Long,
)
