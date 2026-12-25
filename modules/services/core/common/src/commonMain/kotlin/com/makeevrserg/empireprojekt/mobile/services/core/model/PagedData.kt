package com.makeevrserg.empireprojekt.mobile.services.core.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class PagedData<T>(
    @SerialName("data")
    val data: List<T>,
    @SerialName("total")
    val total: Long,
    @SerialName("page")
    val page: Int
)
