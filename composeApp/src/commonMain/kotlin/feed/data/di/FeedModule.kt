package feed.data.di

import feed.data.FeedRepositoryImpl
import feed.data.FeedServiceImpl
import feed.domain.FeedRepository
import feed.domain.FeedService
import feed.presentation.FeedState
import feed.presentation.FeedViewModel
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

/**
 * This is the `feedModule` object provided by the Koin dependency injection library.
 * This object holds all the factories used for providing instances of Feed Service, Feed Repository, Feed ViewModel, and Feed State.
 **/
val feedModule = module {
    factoryOf(::FeedServiceImpl) { bind<FeedService>() }
    factoryOf(::FeedRepositoryImpl) { bind<FeedRepository>() }
    viewModelOf(::FeedViewModel)
    factory { FeedState() }
}
