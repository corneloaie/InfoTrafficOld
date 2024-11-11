package splash.data.di

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import app.domain.AppRoutes
import app.presentation.AppIntent
import org.koin.compose.viewmodel.koinViewModel
import splash.presentation.SplashViewModel
import splash.presentation.ui.SplashScreen

fun NavGraphBuilder.provideSplashScene(onAcceptIntent: (AppIntent) -> Unit) {
    composable(route = AppRoutes.Splash.value) {
        val splashViewModel = koinViewModel<SplashViewModel>()
        SplashScreen(splashViewModel) { appIntent ->
            onAcceptIntent(appIntent)
        }
    }
}
