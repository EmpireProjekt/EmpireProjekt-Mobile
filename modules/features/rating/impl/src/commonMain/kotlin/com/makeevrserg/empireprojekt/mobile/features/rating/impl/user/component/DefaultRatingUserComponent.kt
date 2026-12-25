package com.makeevrserg.empireprojekt.mobile.features.rating.impl.user.component

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.essenty.instancekeeper.getOrCreate
import com.makeevrserg.empireprojekt.mobile.features.rating.api.user.component.RatingUserComponent

internal class DefaultRatingUserComponent(
    componentContext: ComponentContext,
    ratingUserFeatureFactory: RatingUserFeature.Factory
) : RatingUserComponent,
    ComponentContext by componentContext {
    private val ratingUserFeature = instanceKeeper.getOrCreate { ratingUserFeatureFactory.invoke() }

    override val model = ratingUserFeature.model

    override fun reset() {
        ratingUserFeature.reset()
    }

    override fun loadNextPage() {
        ratingUserFeature.loadNextPage()
    }
}
