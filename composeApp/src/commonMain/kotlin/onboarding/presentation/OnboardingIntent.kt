package onboarding.presentation

sealed interface OnboardingIntent {
    data object RequestLocationPermission : OnboardingIntent
}