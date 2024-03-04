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
import app.domain.AppRoutes
import app.presentation.AppIntent
import com.wheelmonkeys.rotrafic.core.presentation.theme.montserratFontFamily
import moe.tlaster.precompose.flow.collectAsStateWithLifecycle
import splash.presentation.SplashEffect
import splash.presentation.SplashViewModel

@Composable
fun SplashScreen(splashViewModel: SplashViewModel, onAcceptIntent: (AppIntent) -> Unit) {
    val state by splashViewModel.uiState.collectAsStateWithLifecycle()


    LaunchedEffect(Unit) {
        splashViewModel.effect.collect {
            when (it) {
                SplashEffect.NavigateToFeed -> onAcceptIntent(AppIntent.NavigateToScreen(AppRoutes.Feed))
                SplashEffect.NavigateToLogin -> onAcceptIntent(AppIntent.NavigateToScreen(AppRoutes.Login))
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
