package ru.astrainteractive.empireapi.models.exception

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class ErrorResponseModel(
    @SerialName("serverException")
    val serverException: ServerException
)
