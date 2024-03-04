package splash.data.di

import splash.data.SplashRepositoryImpl
import splash.domain.SplashRepository
import splash.presentation.SplashState
import splash.presentation.SplashViewModel
import org.koin.dsl.module

val splashModule = module {
    single<SplashRepository> { SplashRepositoryImpl(get()) }
    factory { SplashViewModel(get(), get(), get()) }
    factory { SplashState() }
}