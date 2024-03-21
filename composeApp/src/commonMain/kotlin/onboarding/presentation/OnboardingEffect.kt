package onboarding.presentation

sealed interface OnboardingEffect {
    data object NavigateToLocationOnboardingStep : OnboardingEffect
    data object ExitOnboarding : OnboardingEffect
}