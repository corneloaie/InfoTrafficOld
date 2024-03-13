package app.presentation.ui

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import app.domain.AppRoutes
import app.presentation.AppIntent
import app.presentation.AppViewModel
import feed.data.di.provideFeedScene
import login.data.di.provideLoginScene
import moe.tlaster.precompose.navigation.NavHost
import moe.tlaster.precompose.navigation.Navigator
import moe.tlaster.precompose.navigation.transition.NavTransition
import onboarding.data.di.provideOnboardingScene
import splash.data.di.provideSplashScene

@Composable
fun AppNavHost(
    navigator: Navigator,
    it: PaddingValues,
    appViewModel: AppViewModel
) {
    NavHost(
        navigator = navigator,
        initialRoute = AppRoutes.Onboarding.value,
        modifier = Modifier.padding(it),
        navTransition = NavTransition(
            createTransition = EnterTransition.None,
            destroyTransition = ExitTransition.None,
            pauseTransition = ExitTransition.None,
            resumeTransition = EnterTransition.None,
        )
    ) {

        provideSplashScene {
            appViewModel.acceptIntent(it)
        }

        provideLoginScene {
            appViewModel.acceptIntent(it)
        }
        provideFeedScene {
            appViewModel.acceptIntent(it)
        }

        group(
            route = AppRoutes.Onboarding.value,
            initialRoute = AppRoutes.OnboardingLocation.value
        ) {
            provideOnboardingScene {
                appViewModel.acceptIntent(it)
            }
        }

        scene(AppRoutes.Chat.value) {
            appViewModel.acceptIntent(
                AppIntent.ShowBottomNavigationAndFloatingAb(
                    true
                )
            )
            Text(AppRoutes.Chat.value)
        }
        scene(AppRoutes.Profile.value) {
            appViewModel.acceptIntent(
                AppIntent.ShowBottomNavigationAndFloatingAb(
                    true
                )
            )
            Text(AppRoutes.Profile.value)
        }
        scene(AppRoutes.Notifications.value) {
            appViewModel.acceptIntent(
                AppIntent.ShowBottomNavigationAndFloatingAb(
                    true
                )
            )
            Text(AppRoutes.Notifications.value)
        }
    }
}
