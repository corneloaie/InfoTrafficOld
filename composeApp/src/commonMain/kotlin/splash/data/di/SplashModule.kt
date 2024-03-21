package splash.data.di

import org.koin.dsl.module
import splash.data.SplashRepositoryImpl
import splash.domain.SplashRepository
import splash.presentation.SplashState
import splash.presentation.SplashViewModel

val splashModule = module {
    factory<SplashRepository> { SplashRepositoryImpl(get()) }
    factory { SplashViewModel(get(), get(), get()) }
    factory { SplashState() }
}