package com.makeevrserg.empireprojekt.mobile.features.status.impl.url.ktor

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class MinecraftStatusResponse(
    @SerialName("description")
    val description: String,
    @SerialName("players")
    val players: Players
) {
    @Serializable
    data class Players(
        @SerialName("max")
        val max: Int,
        @SerialName("online")
        val online: Int
    )
}
