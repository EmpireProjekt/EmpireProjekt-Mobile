package com.makeevrserg.empireprojekt.mobile.features.rating.api.model

import com.makeevrserg.empireprojekt.mobile.services.core.model.LocalSortOrder
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RatingsFilter(
    @SerialName("nameSort")
    val nameSort: LocalSortOrder = LocalSortOrder.NONE,
    @SerialName("lastUpdatedSort")
    val lastUpdatedSort: LocalSortOrder = LocalSortOrder.NONE,
    @SerialName("ratingSort")
    val ratingSort: LocalSortOrder = LocalSortOrder.NONE,
    @SerialName("query")
    val query: String = "",
)
