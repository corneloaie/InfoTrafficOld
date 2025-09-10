package register.data.di

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import app.domain.Screen
import app.presentation.AppIntent
import org.koin.compose.viewmodel.koinViewModel
import register.presentation.RegisterViewModel
import register.presentation.ui.RegisterScreenSetup

fun NavGraphBuilder.provideRegisterScene(onAcceptIntent: (AppIntent) -> Unit) {
    composable<Screen.Register> {
        onAcceptIntent(AppIntent.ShowBottomNavigationAndFloatingAb(false))
        val registerViewModel = koinViewModel<RegisterViewModel>()

        RegisterScreenSetup(registerViewModel) { appIntent ->
            onAcceptIntent(appIntent)
        }
    }
}
