package com.makeevrserg.empireprojekt.mobile.features.rating.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class Rating(
    @SerialName("userCreatedReport")
    val userCreatedReport: RatingUser?,
    @SerialName("reportedUser")
    val reportedUser: RatingUser,
    @SerialName("rating")
    val rating: Int,
    @SerialName("ratingTypeIndex")
    val ratingTypeIndex: Int,
    @SerialName("message")
    val message: String,
    @SerialName("time")
    val time: Long
)
