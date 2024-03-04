package login.data.di

import app.domain.AppRoutes
import app.presentation.AppIntent
import login.presentation.LoginViewModel
import login.presentation.ui.LoginScreen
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