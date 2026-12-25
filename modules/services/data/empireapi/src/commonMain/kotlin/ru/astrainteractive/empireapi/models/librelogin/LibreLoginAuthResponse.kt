package ru.astrainteractive.empireapi.models.librelogin

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LibreLoginAuthResponse(
    @SerialName("token")
    val token: String
)
