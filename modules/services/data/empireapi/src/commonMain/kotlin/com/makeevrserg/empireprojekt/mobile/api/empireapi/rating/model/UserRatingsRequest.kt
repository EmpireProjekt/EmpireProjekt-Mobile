package com.makeevrserg.empireprojekt.mobile.api.empireapi.rating.model

import com.makeevrserg.empireprojekt.mobile.features.rating.api.model.RatingUserId
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserRatingsRequest(
    @SerialName("id")
    val id: RatingUserId,
)
