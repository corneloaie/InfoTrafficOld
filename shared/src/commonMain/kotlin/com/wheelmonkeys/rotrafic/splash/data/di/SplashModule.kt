package com.wheelmonkeys.rotrafic.splash.data.di

import com.wheelmonkeys.rotrafic.splash.data.SplashRepositoryImpl
import com.wheelmonkeys.rotrafic.splash.domain.SplashRepository
import com.wheelmonkeys.rotrafic.splash.presentation.SplashState
import com.wheelmonkeys.rotrafic.splash.presentation.SplashViewModel
import org.koin.dsl.module

val splashModule = module {
    single<SplashRepository> { SplashRepositoryImpl(get()) }
    factory { SplashViewModel(get(), get(), get()) }
    factory { SplashState() }
}