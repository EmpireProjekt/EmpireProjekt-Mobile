package com.makeevrserg.empireprojekt.mobile.features.towny.towns.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Town(
    @SerialName("name")
    val name: String,
    @SerialName("mayor")
    val mayor: String,
    @SerialName("nation")
    val nation: String,
    @SerialName("townBoard")
    val townBoard: String,
    @SerialName("tag")
    val tag: String,
    @SerialName("founder")
    val founder: String,
    @SerialName("hasUpkeep")
    val hasUpkeep: Boolean,
    @SerialName("open")
    val open: Boolean,
    @SerialName("public")
    val public: Boolean,
    @SerialName("outlaws")
    val outlaws: List<String>,
    @SerialName("registered")
    val registered: Long,
    @SerialName("ruined")
    val ruined: Boolean,
    @SerialName("residentsCount")
    val residentsCount: Long
)
