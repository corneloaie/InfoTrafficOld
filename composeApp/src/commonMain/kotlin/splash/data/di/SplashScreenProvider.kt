package splash.data.di

import app.domain.AppRoutes
import app.presentation.AppIntent
import moe.tlaster.precompose.koin.koinViewModel
import moe.tlaster.precompose.navigation.RouteBuilder
import splash.presentation.SplashViewModel
import splash.presentation.ui.SplashScreen

fun RouteBuilder.provideSplashScene(onAcceptIntent: (AppIntent) -> Unit) {
    scene(AppRoutes.Splash.value) {
        val splashViewModel = koinViewModel(vmClass = SplashViewModel::class)
        SplashScreen(splashViewModel) { appIntent ->
            onAcceptIntent(appIntent)
        }
    }
}