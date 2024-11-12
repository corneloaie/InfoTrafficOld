package feed.data.di

import feed.data.FeedRepositoryImpl
import feed.data.FeedServiceImpl
import feed.domain.FeedRepository
import feed.domain.FeedService
import feed.presentation.FeedState
import feed.presentation.FeedViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

/**
 * This is the `feedModule` object provided by the Koin dependency injection library.
 * This object holds all the factories used for providing instances of Feed Service, Feed Repository, Feed ViewModel, and Feed State.
 *
 * @factory<FeedService>: Provides instances of the FeedService interface. The actual implementation of this interface is
 * FeedServiceImpl and it requires two dependencies which are provided by Koin using get() function.
 *
 * @factory<FeedRepository>: Provides instances of the FeedRepository interface. The actual implementation of this
 * interface is FeedRepositoryImpl and it requires one dependency that is provided by Koin using get() function.
 *
 * @factory: This factory provides instances of FeedViewModel which requires three dependencies. All these dependencies are
 * provided by the Koin using get() function.
 *
 * @factory: This factory is for providing instances of FeedState which do not require any dependencies.
 **/
val feedModule = module {
    factory<FeedService> { FeedServiceImpl(get(), get()) }
    factory<FeedRepository> { FeedRepositoryImpl(get(), get()) }
    viewModelOf(::FeedViewModel)
    factory { FeedState() }
}
