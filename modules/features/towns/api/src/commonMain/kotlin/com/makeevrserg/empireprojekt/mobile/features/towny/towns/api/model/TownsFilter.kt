package com.makeevrserg.empireprojekt.mobile.features.towny.towns.api.model

import com.makeevrserg.empireprojekt.mobile.services.core.model.LocalSortOrder
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TownsFilter(
    @SerialName("query")
    val query: String = "",
    @SerialName("publicType")
    val publicType: TownPublicType = TownPublicType.NONE,
    @SerialName("nameSort")
    val nameSort: LocalSortOrder = LocalSortOrder.NONE,
    @SerialName("tagSort")
    val tagSort: LocalSortOrder = LocalSortOrder.NONE,
    @SerialName("founderSort")
    val founderSort: LocalSortOrder = LocalSortOrder.NONE,
    @SerialName("nationSort")
    val nationSort: LocalSortOrder = LocalSortOrder.NONE,
    @SerialName("dateSort")
    val dateSort: LocalSortOrder = LocalSortOrder.NONE,
    @SerialName("residentsSort")
    val residentsSort: LocalSortOrder = LocalSortOrder.NONE
) {
    enum class TownPublicType {
        NONE, PUBLIC, PRIVATE
    }
}
