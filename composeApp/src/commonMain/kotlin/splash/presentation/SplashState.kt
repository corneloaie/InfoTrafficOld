package splash.presentation

import kotlinx.serialization.Serializable

@Serializable
data class SplashState(
    val isLoading: Boolean = false,
) {
    sealed interface PartialState {
        data object Loading : PartialState
        data object Loaded : PartialState
    }
}
