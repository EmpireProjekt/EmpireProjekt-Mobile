package com.makeevrserg.empireprojekt.mobile.features.rating.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.jvm.JvmInline

@Serializable
@JvmInline
value class RatingUserId(
    @SerialName("value")
    val value: Long
)
