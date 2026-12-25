package com.makeevrserg.empireprojekt.mobile.features.rating.impl.user.di

import com.arkivanov.decompose.ComponentContext
import com.makeevrserg.empireprojekt.mobile.features.rating.api.api.RatingRepository
import com.makeevrserg.empireprojekt.mobile.features.rating.api.model.RatingUserId
import com.makeevrserg.empireprojekt.mobile.features.rating.api.user.component.RatingUserComponent
import com.makeevrserg.empireprojekt.mobile.features.rating.api.user.di.RatingUserModule
import com.makeevrserg.empireprojekt.mobile.features.rating.impl.user.component.DefaultRatingUserComponent
import com.makeevrserg.empireprojekt.mobile.features.rating.impl.user.component.RatingUserFeature
import com.makeevrserg.empireprojekt.mobile.services.core.di.CoreModule

class DefaultRatingUserModule(
    private val ratingRepository: RatingRepository,
    private val coreModule: CoreModule
) : RatingUserModule {
    override fun buildRatingUserComponent(
        componentContext: ComponentContext,
        userId: RatingUserId,
        userName: String
    ): RatingUserComponent {
        return DefaultRatingUserComponent(
            componentContext = componentContext,
            ratingUserFeatureFactory = RatingUserFeature.Factory {
                RatingUserFeature(
                    userId = userId,
                    userName = userName,
                    ratingRepository = ratingRepository,
                    dispatchers = coreModule.dispatchers
                )
            }
        )
    }
}
