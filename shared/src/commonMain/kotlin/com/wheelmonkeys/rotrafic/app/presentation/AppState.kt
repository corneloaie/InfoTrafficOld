package com.wheelmonkeys.rotrafic.app.presentation

data class AppState(
    val loggedIn: Boolean = false
) {
    sealed interface PartialState
}
