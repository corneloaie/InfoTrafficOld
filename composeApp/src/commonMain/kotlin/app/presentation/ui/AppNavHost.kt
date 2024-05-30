package app.presentation.ui

import addPost.data.di.provideAddPostScene
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.*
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
import onboarding.data.di.provideOnboardingLocationScene
import onboarding.data.di.provideOnboardingPushNotificationsScene
import splash.data.di.provideSplashScene

/**
 * This Kotlin function 'AppNavHost' is a composable function that sets up the navigation host for a mobile application.
 * It configures the initial navigation stack, and applies navigation transitions to navigation actions.
 *
 * @param navigator        The Navigator object drives navigation by keeping a back stack of Composables.
 * @param appViewModel     The AppViewModel dictates the behaviour of the application based on the user's interaction.
 */

@Composable
fun AppNavHost(
    navigator: Navigator,
    appViewModel: AppViewModel
) {
    NavHost(
        navigator = navigator,
        initialRoute = AppRoutes.Onboarding.value,
        modifier = Modifier.statusBarsPadding().navigationBarsPadding(),
        navTransition = NavTransition(
            createTransition = EnterTransition.None,
            destroyTransition = ExitTransition.None,
            pauseTransition = ExitTransition.None,
            resumeTransition = EnterTransition.None,
        )
    ) {
        provideSplashScene(onAcceptIntent = appViewModel::acceptIntent)
        provideLoginScene(onAcceptIntent = appViewModel::acceptIntent)
        provideFeedScene(onAcceptIntent = appViewModel::acceptIntent)
        provideAddPostScene(onAcceptIntent = appViewModel::acceptIntent)
        group(
            route = AppRoutes.Onboarding.value,
            initialRoute = AppRoutes.OnboardingPushNotifications.value
        ) {
            provideOnboardingLocationScene(onAcceptIntent = appViewModel::acceptIntent)
            provideOnboardingPushNotificationsScene(onAcceptIntent = appViewModel::acceptIntent)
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
