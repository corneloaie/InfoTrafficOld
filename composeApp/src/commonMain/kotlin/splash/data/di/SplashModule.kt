package splash.data.di

import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import splash.data.SplashRepositoryImpl
import splash.domain.SplashRepository
import splash.presentation.SplashState
import splash.presentation.SplashViewModel

val splashModule = module {
    factoryOf(::SplashRepositoryImpl) { bind<SplashRepository>() }
    viewModelOf(::SplashViewModel)
    factory { SplashState() }
}
