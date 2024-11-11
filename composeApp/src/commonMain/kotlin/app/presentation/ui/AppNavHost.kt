package app.presentation.ui

import addPost.data.di.provideAddPostScene
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import app.domain.AppRoutes
import app.presentation.AppIntent
import app.presentation.AppViewModel
import feed.data.di.provideFeedScene
import login.data.di.provideLoginScene
import onboarding.data.di.provideOnboardingLocationScene
import onboarding.data.di.provideOnboardingPushNotificationsScene
import splash.data.di.provideSplashScene

/**
 * This Kotlin function 'AppNavHost' is a composable function that sets up the navigation host for a mobile application.
 * It configures the initial navigation stack, and applies navigation transitions to navigation actions.
 *
 * @param navController        The Navigator object drives navigation by keeping a back stack of Composables.
 * @param appViewModel     The AppViewModel dictates the behaviour of the application based on the user's interaction.
 */

@Composable
fun AppNavHost(
    navController: NavHostController,
    appViewModel: AppViewModel
) {
    NavHost(
        navController = navController,
        startDestination = AppRoutes.Splash.value,
        modifier = Modifier.statusBarsPadding().navigationBarsPadding(),
    ) {
        provideSplashScene(onAcceptIntent = appViewModel::acceptIntent)
        provideLoginScene(onAcceptIntent = appViewModel::acceptIntent)
        provideFeedScene(onAcceptIntent = appViewModel::acceptIntent)
        provideAddPostScene(onAcceptIntent = appViewModel::acceptIntent)
        navigation(
            route = AppRoutes.Onboarding.value,
            startDestination = AppRoutes.OnboardingPushNotifications.value
        ) {
            provideOnboardingLocationScene(onAcceptIntent = appViewModel::acceptIntent)
            provideOnboardingPushNotificationsScene(onAcceptIntent = appViewModel::acceptIntent)
        }

        composable(AppRoutes.Chat.value) {
            appViewModel.acceptIntent(
                AppIntent.ShowBottomNavigationAndFloatingAb(
                    true
                )
            )
            Text(AppRoutes.Chat.value)
        }
        composable(AppRoutes.Profile.value) {
            appViewModel.acceptIntent(
                AppIntent.ShowBottomNavigationAndFloatingAb(
                    true
                )
            )
            Text(AppRoutes.Profile.value)
        }
        composable(AppRoutes.Notifications.value) {
            appViewModel.acceptIntent(
                AppIntent.ShowBottomNavigationAndFloatingAb(
                    true
                )
            )
            Text(AppRoutes.Notifications.value)
        }
    }
}
