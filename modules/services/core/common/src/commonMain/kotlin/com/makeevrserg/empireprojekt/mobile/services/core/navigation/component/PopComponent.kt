package com.makeevrserg.empireprojekt.mobile.services.core.navigation.component

import com.arkivanov.decompose.value.Value

interface PopComponent {
    val popModel: Value<Model>

    fun pop()

    fun interface OnPopCallback {
        operator fun invoke()
    }

    class Model(canPop: Boolean, onPopCallback: OnPopCallback) {
        val popActionOrNull: (() -> Unit)? = if (canPop) onPopCallback::invoke else null
    }
}
