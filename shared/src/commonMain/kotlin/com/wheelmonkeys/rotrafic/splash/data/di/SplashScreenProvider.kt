package com.wheelmonkeys.rotrafic.splash.data.di

import com.wheelmonkeys.rotrafic.app.domain.AppRoutes
import com.wheelmonkeys.rotrafic.app.presentation.AppIntent
import com.wheelmonkeys.rotrafic.splash.presentation.SplashViewModel
import com.wheelmonkeys.rotrafic.splash.presentation.ui.SplashScreen
import moe.tlaster.precompose.koin.koinViewModel
import moe.tlaster.precompose.navigation.RouteBuilder

fun RouteBuilder.provideSplashScene(onAcceptIntent: (AppIntent) -> Unit) {
    scene(AppRoutes.Splash.value) {
        val splashViewModel = koinViewModel(vmClass = SplashViewModel::class)
        SplashScreen(splashViewModel) { appIntent ->
            onAcceptIntent(appIntent)
        }
    }
}