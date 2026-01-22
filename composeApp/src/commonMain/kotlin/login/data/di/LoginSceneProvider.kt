package login.data.di

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import app.domain.Screen
import app.presentation.AppIntent
import login.presentation.LoginViewModel
import login.presentation.ui.LoginScreenSetup
import org.koin.compose.viewmodel.koinViewModel

/**
 * The extension function 'provideLoginScene' for 'RouteBuilder', which configures a login scene in the application's routing logic.
 * This function receives a lambda 'onAcceptIntent' with 'AppIntent' as a parameter to handle app-specific intent events.
 *
 * Firstly, 'onAcceptIntent' is invoked with 'AppIntent.ShowBottomNavigationAndFloatingAb(false)' to control the UI state.
 * Then, 'LoginViewModel' instance is fetched from koin service locator.
 * Finally, a new 'LoginScreen' is created with 'loginViewModel' as a parameter for representing the login UI.
 *
 * Note: Any triggered intent in 'LoginScreen' is propagated back via the 'onAcceptIntent' function.
 */

fun NavGraphBuilder.provideLoginScene(onAcceptIntent: (AppIntent) -> Unit) {
    composable<Screen.Login> {
        onAcceptIntent(AppIntent.ShowBottomNavigationAndFloatingAb(false))
        val loginViewModel = koinViewModel<LoginViewModel>()
        LoginScreenSetup(loginViewModel) { appIntent ->
            onAcceptIntent(appIntent)
        }
    }
}
