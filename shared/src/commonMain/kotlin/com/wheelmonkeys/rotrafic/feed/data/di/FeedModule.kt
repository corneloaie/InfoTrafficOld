package com.wheelmonkeys.rotrafic.feed.data.di

import com.wheelmonkeys.rotrafic.feed.data.FeedRepositoryImpl
import com.wheelmonkeys.rotrafic.feed.data.FeedServiceImpl
import com.wheelmonkeys.rotrafic.feed.domain.FeedRepository
import com.wheelmonkeys.rotrafic.feed.domain.FeedService
import com.wheelmonkeys.rotrafic.feed.presentation.FeedState
import com.wheelmonkeys.rotrafic.feed.presentation.FeedViewModel
import org.koin.dsl.module

val feedModule = module {
    single<FeedService> { FeedServiceImpl(get(), get()) }
    single<FeedRepository> { FeedRepositoryImpl(get()) }
    factory { FeedViewModel(get(), get(), get()) }
    factory { FeedState() }
}