package onboarding.presentation

sealed interface OnboardingIntent {
    data object RequestLocationPermission : OnboardingIntent
    data object DenyLocationPermission : OnboardingIntent
    data object RequestPushNotificationsPermission : OnboardingIntent
    data object DenyPushNotificationsPermission : OnboardingIntent
}