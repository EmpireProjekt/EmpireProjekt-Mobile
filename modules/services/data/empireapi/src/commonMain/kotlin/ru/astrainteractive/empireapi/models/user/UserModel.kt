package ru.astrainteractive.empireapi.models.user

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class UserModel(
    @SerialName("uuid")
    val uuid: String,
    @SerialName("nickname")
    val nickname: String
)
