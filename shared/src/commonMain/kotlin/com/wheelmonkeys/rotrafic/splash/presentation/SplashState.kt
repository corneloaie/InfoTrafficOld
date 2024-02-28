package com.wheelmonkeys.rotrafic.splash.presentation

data class SplashState(
    val isLoading: Boolean = false,
) {
    sealed interface PartialState {
        data object Loading : PartialState
        data object Loaded : PartialState
    }
}