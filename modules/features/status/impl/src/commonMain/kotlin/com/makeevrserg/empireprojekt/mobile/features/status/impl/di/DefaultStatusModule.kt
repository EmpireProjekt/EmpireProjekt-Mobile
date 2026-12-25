package com.makeevrserg.empireprojekt.mobile.features.status.impl.di

import com.arkivanov.mvikotlin.core.store.StoreFactory
import com.arkivanov.mvikotlin.main.store.DefaultStoreFactory
import com.makeevrserg.empireprojekt.mobile.features.status.api.di.StatusModule
import com.makeevrserg.empireprojekt.mobile.features.status.api.root.component.RootStatusComponent
import com.makeevrserg.empireprojekt.mobile.features.status.api.url.component.UrlStatusComponent
import com.makeevrserg.empireprojekt.mobile.features.status.impl.root.component.DefaultRootStatusComponent
import com.makeevrserg.empireprojekt.mobile.features.status.impl.url.api.UrlStatusRepository
import com.makeevrserg.empireprojekt.mobile.features.status.impl.url.component.DefaultUrlStatusComponent
import com.makeevrserg.empireprojekt.mobile.features.status.impl.url.ktor.KtorMinecraftStatusRepository
import com.makeevrserg.empireprojekt.mobile.features.status.impl.url.ktor.KtorUrlStatusRepository
import com.makeevrserg.empireprojekt.mobile.features.status.impl.url.mvikotlin.buildUrlStatusStore
import com.makeevrserg.empireprojekt.mobile.services.core.di.CoreModule

class DefaultStatusModule(
    private val coreModule: CoreModule
) : StatusModule {

    override val rootStatusComponent: RootStatusComponent by lazy {
        val storeFactory = DefaultStoreFactory()
        val minecraftStatusRepository = KtorMinecraftStatusRepository(
            httpClient = coreModule.httpClient,
            dispatchers = coreModule.dispatchers
        )
        DefaultRootStatusComponent(
            statusComponents = listOf(
                buildUrlStatusComponent(
                    title = "empireprojekt.ru",
                    urlStatusRepository = buildUrlStatusRepository("https://empireprojekt.ru"),
                    storeFactory = storeFactory
                ),
                buildUrlStatusComponent(
                    title = "astrainteractive.ru",
                    urlStatusRepository = buildUrlStatusRepository("https://astrainteractive.ru"),
                    storeFactory = storeFactory
                ),
                buildUrlStatusComponent(
                    title = "Dev: AstraLearner",
                    urlStatusRepository = buildUrlStatusRepository(
                        "http://astralearner.empireprojekt.ru:8081/dictionaries/7"
                    ),
                    storeFactory = storeFactory
                ),
                buildUrlStatusComponent(
                    title = "Prod: AstraLearner",
                    urlStatusRepository = buildUrlStatusRepository(
                        "http://astralearner.empireprojekt.ru:8081/dictionaries/7"
                    ),
                    storeFactory = storeFactory
                ),
                buildUrlStatusComponent(
                    title = "Prod: EmpireApi",
                    urlStatusRepository = buildUrlStatusRepository("https://empireapi.astrainteractive.ru/status"),
                    storeFactory = storeFactory
                ),
                buildUrlStatusComponent(
                    title = "Empire SMP",
                    urlStatusRepository = minecraftStatusRepository,
                    storeFactory = storeFactory
                )
            )
        )
    }

    private fun buildUrlStatusRepository(url: String): UrlStatusRepository {
        return KtorUrlStatusRepository(
            url = url,
            httpClient = coreModule.httpClient,
            dispatchers = coreModule.dispatchers
        )
    }

    private fun buildUrlStatusComponent(
        title: String,
        urlStatusRepository: UrlStatusRepository,
        storeFactory: StoreFactory
    ): UrlStatusComponent {
        return DefaultUrlStatusComponent(
            title = title,
            urlStatusStore = buildUrlStatusStore(storeFactory = storeFactory, urlStatusRepository = urlStatusRepository)
        )
    }
}
