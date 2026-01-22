package register.data.di

import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import register.data.RegisterRepositoryImpl
import register.data.RegisterServiceImpl
import register.domain.RegisterRepository
import register.domain.RegisterService
import register.presentation.RegisterState
import register.presentation.RegisterViewModel

val registerModule = module {
    factoryOf(::RegisterServiceImpl) { bind<RegisterService>() }
    factoryOf(::RegisterRepositoryImpl) { bind<RegisterRepository>() }
    viewModelOf(::RegisterViewModel)
    factory { RegisterState() }
}