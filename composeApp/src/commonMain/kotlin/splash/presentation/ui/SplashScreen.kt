package splash.presentation.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.domain.Screen
import app.presentation.AppIntent
import core.presentation.theme.montserratFontFamily
import splash.presentation.SplashEffect
import splash.presentation.SplashViewModel

@Composable
fun SplashScreen(splashViewModel: SplashViewModel, onAcceptIntent: (AppIntent) -> Unit) {
    val state by splashViewModel.uiState.collectAsStateWithLifecycle()


    LaunchedEffect(Unit) {
        splashViewModel.effect.collect {
            when (it) {
                SplashEffect.NavigateToFeed -> onAcceptIntent(
                    AppIntent.NavigateToScreen(
                        route = Screen.Main,
                        clearBackStack = true
                    )
                )

                SplashEffect.NavigateToLogin -> onAcceptIntent(
                    AppIntent.NavigateToScreen(
                        route = Screen.Login,
                        clearBackStack = true
                    )
                )
            }
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Splash Screen",
            fontFamily = montserratFontFamily,
            style = MaterialTheme.typography.displaySmall
        )
    }


}
