package splash.data.di

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import app.domain.Screen
import app.presentation.AppIntent
import org.koin.compose.viewmodel.koinViewModel
import splash.presentation.SplashViewModel
import splash.presentation.ui.SplashScreen

fun NavGraphBuilder.provideSplashScene(onAcceptIntent: (AppIntent) -> Unit) {
    composable<Screen.Splash> {
        val splashViewModel = koinViewModel<SplashViewModel>()
        SplashScreen(splashViewModel) { appIntent ->
            onAcceptIntent(appIntent)
        }
    }
}
