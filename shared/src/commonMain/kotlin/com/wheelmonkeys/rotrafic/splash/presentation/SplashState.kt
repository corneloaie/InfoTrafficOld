package com.wheelmonkeys.rotrafic.splash.presentation

data class SplashState(
    val isLoading: Boolean = false,
    val token: String? = null
) {
    sealed interface PartialState {
        data class Loading(val isLoading: Boolean) : PartialState
        data class Token(val token: String?) : PartialState
    }
}