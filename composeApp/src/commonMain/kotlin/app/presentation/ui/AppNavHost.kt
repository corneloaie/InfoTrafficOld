package app.presentation.ui

import addPost.data.di.provideAddPostScene
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import app.domain.Screen
import app.presentation.AppIntent
import app.presentation.AppViewModel
import feed.data.di.provideFeedScene
import login.data.di.provideLoginScene
import onboarding.data.di.provideOnboardingLocationScene
import onboarding.data.di.provideOnboardingPushNotificationsScene
import postDetails.data.di.providePostDetailsScene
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
    appViewModel: AppViewModel,
    paddingValues: PaddingValues,
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash,
        modifier = Modifier.statusBarsPadding().navigationBarsPadding(),
    ) {
        provideSplashScene(onAcceptIntent = appViewModel::acceptIntent)
        provideLoginScene(onAcceptIntent = appViewModel::acceptIntent)
        provideFeedScene(onAcceptIntent = appViewModel::acceptIntent, paddingValues = paddingValues)
        provideAddPostScene(onAcceptIntent = appViewModel::acceptIntent)
        providePostDetailsScene(onAcceptIntent = appViewModel::acceptIntent)
        navigation<Screen.Onboarding>(
            startDestination = Screen.OnboardingPushNotifications
        ) {
            provideOnboardingLocationScene(onAcceptIntent = appViewModel::acceptIntent)
            provideOnboardingPushNotificationsScene(onAcceptIntent = appViewModel::acceptIntent)
        }

        composable<Screen.Chat> {
            appViewModel.acceptIntent(
                AppIntent.ShowBottomNavigationAndFloatingAb(
                    true
                )
            )
            Text(Screen.Chat.toString())
        }
        composable<Screen.Profile> {
            appViewModel.acceptIntent(
                AppIntent.ShowBottomNavigationAndFloatingAb(
                    true
                )
            )
            Text(Screen.Profile.toString())
        }
        composable<Screen.Notifications> {
            appViewModel.acceptIntent(
                AppIntent.ShowBottomNavigationAndFloatingAb(
                    true
                )
            )
            Text(Screen.Notifications.toString())
        }
    }
}
