package onboarding.presentation

import kotlinx.serialization.Serializable

@Serializable
data class OnboardingState(
    val isLoading: Boolean = false
) {
    sealed interface PartialState {
        data object LocationPermissionDenied : PartialState
    }
}
