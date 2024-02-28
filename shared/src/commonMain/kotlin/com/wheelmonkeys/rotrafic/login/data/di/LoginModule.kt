package com.wheelmonkeys.rotrafic.login.data.di

import com.wheelmonkeys.rotrafic.login.data.LoginRepositoryImpl
import com.wheelmonkeys.rotrafic.login.data.LoginServiceImpl
import com.wheelmonkeys.rotrafic.login.domain.LoginRepository
import com.wheelmonkeys.rotrafic.login.domain.LoginService
import com.wheelmonkeys.rotrafic.login.presentation.LoginState
import com.wheelmonkeys.rotrafic.login.presentation.LoginViewModel
import org.koin.dsl.module

val loginModule = module {
    single<LoginService> { LoginServiceImpl(get()) }
    single<LoginRepository> { LoginRepositoryImpl(get(), get()) }
    factory { LoginViewModel(get(), get(), get()) }
    factory { LoginState() }
}
