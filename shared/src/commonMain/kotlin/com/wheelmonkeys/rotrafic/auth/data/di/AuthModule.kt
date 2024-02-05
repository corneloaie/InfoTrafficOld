package com.wheelmonkeys.rotrafic.auth.data.di

import com.wheelmonkeys.rotrafic.auth.data.AuthServiceImpl
import com.wheelmonkeys.rotrafic.auth.data.LoginRepositoryImpl
import com.wheelmonkeys.rotrafic.auth.domain.AuthService
import com.wheelmonkeys.rotrafic.auth.domain.LoginRepository
import org.koin.dsl.module

val authModule = module {
    single<AuthService> { AuthServiceImpl(get()) }
    single<LoginRepository> { LoginRepositoryImpl(get()) }
}
