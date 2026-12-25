package ru.astrainteractive.empireapi.models.towny

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NationModel(
    @SerialName("name")
    val name: String,
    @SerialName("capital")
    val capital: String,
    @SerialName("tag")
    val tag: String,
    @SerialName("allies")
    val allies: List<String>,
    @SerialName("enemies")
    val enemies: List<String>,
    @SerialName("registered")
    val registered: Long,
    @SerialName("nationBoard")
    val nationBoard: String,
    @SerialName("isOpen")
    val isOpen: Boolean,
    @SerialName("isPublic")
    val isPublic: Boolean
)
