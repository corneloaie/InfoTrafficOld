package com.wheelmonkeys.rotrafic.login.data.di

import com.wheelmonkeys.rotrafic.login.data.AuthServiceImpl
import com.wheelmonkeys.rotrafic.login.data.LoginRepositoryImpl
import com.wheelmonkeys.rotrafic.login.domain.AuthService
import com.wheelmonkeys.rotrafic.login.domain.LoginRepository
import com.wheelmonkeys.rotrafic.login.presentation.LoginState
import com.wheelmonkeys.rotrafic.login.presentation.LoginViewModel
import org.koin.dsl.module

val loginModule = module {
    single<AuthService> { AuthServiceImpl(get()) }
    single<LoginRepository> { LoginRepositoryImpl(get(), get()) }
    factory { LoginViewModel(get(), get(), get()) }
    factory { LoginState() }
}
