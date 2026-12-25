package com.makeevrserg.empireprojekt.mobile.features.towny.towns.impl.paging

import com.makeevrserg.empireprojekt.mobile.features.towny.towns.api.model.TownsFilter
import com.makeevrserg.empireprojekt.mobile.features.towny.towns.impl.model.TownyPageContext
import ru.astrainteractive.klibs.kstorage.api.CachedMutableKrate
import ru.astrainteractive.klibs.paging.collector.DefaultPagingCollector
import ru.astrainteractive.klibs.paging.collector.PagingCollector
import ru.astrainteractive.klibs.paging.data.PagedListDataSource
import ru.astrainteractive.klibs.paging.state.PageResult
import ru.astrainteractive.klibs.paging.state.PagingState

internal class TownyPagingCollector<T>(
    private val initialPage: Int,
    private val pager: PagedListDataSource<T, TownyPageContext>,
    private val townsFilterStorageValue: CachedMutableKrate<TownsFilter>
) : PagingCollector<T, TownyPageContext> by DefaultPagingCollector(
    initialPagingStateFactory = {
        PagingState(
            pageContext = TownyPageContext(page = initialPage, filter = townsFilterStorageValue.cachedValue),
            pageResult = PageResult.Pending,
            items = emptyList()
        )
    },
    pager = pager,
    pageContextFactory = TownyPageContextNavigator
)
