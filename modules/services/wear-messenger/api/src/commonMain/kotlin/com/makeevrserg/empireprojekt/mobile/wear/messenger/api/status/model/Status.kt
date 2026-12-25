package com.makeevrserg.empireprojekt.mobile.wear.messenger.api.status.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Status(
    @SerialName("title")
    val title: String,
    @SerialName("isLoading")
    val isLoading: Boolean,
    @SerialName("status")
    val status: LoadingStatus
) {
    enum class LoadingStatus {
        LOADING, SUCCESS, ERROR
    }
}
