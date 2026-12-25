package com.makeevrserg.empireprojekt.mobile.features.root.api.api

import com.makeevrserg.empireprojekt.mobile.features.rating.api.model.RatingUserId
import com.makeevrserg.empireprojekt.mobile.services.core.navigation.component.PopComponent
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

interface RootRouter : PopComponent {
    fun push(configuration: Configuration)
    fun replaceCurrent(configuration: Configuration)
    fun replaceAll(configuration: Configuration)

    @Serializable
    sealed interface Configuration {
        @Serializable
        data object Splash : Configuration

        @Serializable
        data object Pager : Configuration

        @Serializable
        data object Towns : Configuration

        @Serializable
        data object RatingUsers : Configuration

        @Serializable
        data object Votes : Configuration

        @Serializable
        data class WebView(
            @SerialName("url")
            val url: String
        ) : Configuration

        @Serializable
        class RatingUser(
            @SerialName("userId")
            val userId: RatingUserId,
            @SerialName("userName")
            val userName: String
        ) : Configuration
    }
}
