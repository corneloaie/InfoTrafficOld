package login.presentation.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import app.domain.Screen
import app.presentation.AppIntent
import app.presentation.AppIntent.*
import app.presentation.model.SnackbarUiModel
import login.presentation.LoginEffect
import login.presentation.LoginEffect.LoginError
import login.presentation.LoginEffect.LoginSuccess
import login.presentation.LoginViewModel

/**
 * Represents a Composable function that listens for specific login effects and allows the user to navigate based on those effects.
 *
 * @param loginViewModel An instance of the LoginViewModel that provides the necessary information for login success or error.
 * @param onAcceptIntent A function that takes the AppIntent as a parameter and executes a specific task based on the current AppIntent.
 *                       This function gets triggered once the LoginEffect from the ViewModel is collected.
 */
@Composable
fun LoginEffectComposable(
    loginViewModel: LoginViewModel,
    onAcceptIntent: (AppIntent) -> Unit
) {
    LaunchedEffect(loginViewModel) {
        loginViewModel.effect.collect {
            when (it) {
                is LoginSuccess -> {
                    onAcceptIntent(
                        NavigateToScreen(
                            route = Screen.Main,
                            clearBackStack = true
                        )
                    )
                }

                is LoginError -> {
                    onAcceptIntent(
                        ShowSnackbar(
                            SnackbarUiModel(
                                message = it.message,
                            )
                        )
                    )
                }

                LoginEffect.NavigateToRegister -> {
                    onAcceptIntent(
                        NavigateToScreen(
                            route = Screen.Register
                        )
                    )
                }
            }
        }
    }
}
