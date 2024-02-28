package com.wheelmonkeys.rotrafic.login.data.di

import com.wheelmonkeys.rotrafic.app.domain.AppRoutes
import com.wheelmonkeys.rotrafic.app.presentation.AppIntent
import com.wheelmonkeys.rotrafic.login.presentation.LoginViewModel
import com.wheelmonkeys.rotrafic.login.presentation.ui.LoginScreen
import moe.tlaster.precompose.koin.koinViewModel
import moe.tlaster.precompose.navigation.RouteBuilder

fun RouteBuilder.provideLoginScene(onAcceptIntent: (AppIntent) -> Unit) {
    scene(AppRoutes.Login.value) {
        onAcceptIntent(AppIntent.ShowBottomNavigationAndFloatingAb(false))
        val loginViewModel = koinViewModel(vmClass = LoginViewModel::class)
        LoginScreen(loginViewModel) { appIntent ->
            onAcceptIntent(appIntent)
        }
    }
}