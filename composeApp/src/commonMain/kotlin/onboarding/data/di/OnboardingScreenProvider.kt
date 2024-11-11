package onboarding.data.di

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import app.domain.AppRoutes
import app.presentation.AppIntent
import onboarding.presentation.OnboardingViewModel
import onboarding.presentation.ui.OnboardingLocationScreen
import onboarding.presentation.ui.OnboardingPushNotificationsScreen
import org.koin.compose.viewmodel.koinViewModel

fun NavGraphBuilder.provideOnboardingLocationScene(onAcceptIntent: (AppIntent) -> Unit) {
    composable(AppRoutes.OnboardingLocation.value) {
        val onboardingViewModel = koinViewModel<OnboardingViewModel>()
        OnboardingLocationScreen(onboardingViewModel) { appIntent ->
            onAcceptIntent(appIntent)
        }

    }
}

fun NavGraphBuilder.provideOnboardingPushNotificationsScene(onAcceptIntent: (AppIntent) -> Unit) {
    composable(AppRoutes.OnboardingPushNotifications.value) {
        val onboardingViewModel = koinViewModel<OnboardingViewModel>()
        OnboardingPushNotificationsScreen(onboardingViewModel) { appIntent ->
            onAcceptIntent(appIntent)
        }
    }
}
