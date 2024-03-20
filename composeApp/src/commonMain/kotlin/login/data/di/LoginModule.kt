package login.data.di

import login.data.LoginRepositoryImpl
import login.data.LoginServiceImpl
import login.domain.LoginRepository
import login.domain.LoginService
import login.presentation.LoginState
import login.presentation.LoginViewModel
import org.koin.dsl.module

val loginModule = module {
    factory<LoginService> { LoginServiceImpl(get()) }
    factory<LoginRepository> { LoginRepositoryImpl(get(), get()) }
    factory { LoginViewModel(get(), get(), get()) }
    factory { LoginState() }
}
