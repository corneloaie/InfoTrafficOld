package onboarding.data.di

import app.domain.AppRoutes
import app.presentation.AppIntent
import moe.tlaster.precompose.navigation.RouteBuilder
import onboarding.presentation.OnboardingViewModel
import onboarding.presentation.ui.OnboardingLocationScreen
import onboarding.presentation.ui.OnboardingPushNotificationsScreen
import org.koin.compose.viewmodel.koinViewModel

fun RouteBuilder.provideOnboardingLocationScene(onAcceptIntent: (AppIntent) -> Unit) {
    scene(AppRoutes.OnboardingLocation.value) {
        val onboardingViewModel = koinViewModel<OnboardingViewModel>()
        OnboardingLocationScreen(onboardingViewModel) { appIntent ->
            onAcceptIntent(appIntent)
        }

    }
}

fun RouteBuilder.provideOnboardingPushNotificationsScene(onAcceptIntent: (AppIntent) -> Unit) {
    scene(AppRoutes.OnboardingPushNotifications.value) {
        val onboardingViewModel = koinViewModel<OnboardingViewModel>()
        OnboardingPushNotificationsScreen(onboardingViewModel) { appIntent ->
            onAcceptIntent(appIntent)
        }
    }
}
