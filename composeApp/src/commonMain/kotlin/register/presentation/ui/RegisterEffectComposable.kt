package register.presentation.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import app.domain.Screen
import app.presentation.AppIntent
import app.presentation.AppIntent.NavigateToScreen
import app.presentation.AppIntent.ShowSnackbar
import app.presentation.model.SnackbarUiModel
import register.presentation.RegisterEffect
import register.presentation.RegisterViewModel

@Composable
fun RegisterEffectComposable(
    registerViewModel: RegisterViewModel,
    onAcceptIntent: (AppIntent) -> Unit
) {
    LaunchedEffect(registerViewModel) {
        registerViewModel.effect.collect {
            when (it) {

                is RegisterEffect.RegisterError -> {
                    onAcceptIntent(
                        ShowSnackbar(
                            SnackbarUiModel(
                                message = it.message,
                            )
                        )
                    )
                }

                is RegisterEffect.RegisterValidationFailed -> {
                    onAcceptIntent(
                        ShowSnackbar(
                            SnackbarUiModel(
                                message = it.message,
                            )
                        )
                    )
                }

                RegisterEffect.RegisterValidationSuccess -> {
                    onAcceptIntent(
                        NavigateToScreen(
                            route = Screen.Main,
                            clearBackStack = true
                        )
                    )
                }
            }
        }
    }
}