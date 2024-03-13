package onboarding.presentation

sealed interface OnboardingEffect {
    data object LocationPermissionAccepted : OnboardingEffect
    data object LocationPermissionDenied : OnboardingEffect
}