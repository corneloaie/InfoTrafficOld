package feed.data.di

import feed.data.FeedRepositoryImpl
import feed.data.FeedServiceImpl
import feed.domain.FeedRepository
import feed.domain.FeedService
import feed.presentation.FeedState
import feed.presentation.FeedViewModel
import org.koin.dsl.module

val feedModule = module {
    single<FeedService> { FeedServiceImpl(get(), get()) }
    single<FeedRepository> { FeedRepositoryImpl(get()) }
    factory { FeedViewModel(get(), get(), get()) }
    factory { FeedState() }
}