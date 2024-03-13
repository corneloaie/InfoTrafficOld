package onboarding.presentation

data class OnboardingState(
    val isLoading: Boolean = false
) {
    sealed interface PartialState {
        data object LocationPermissionDenied : PartialState
    }
}