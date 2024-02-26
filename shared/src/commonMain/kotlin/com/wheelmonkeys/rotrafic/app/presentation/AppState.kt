package com.wheelmonkeys.rotrafic.app.presentation

data class AppState(
    val loggedIn: Boolean = false,
    val showBottomNavigation: Boolean = false,
    val showFloatingActionButton: Boolean = false,
) {
    sealed interface PartialState {
        data object LoggedIn : PartialState
        data class ShowBottomNavigation(val value: Boolean = false) : PartialState
        data class ShowFloatingActionButton(val value: Boolean = false) : PartialState
        data class ShowBottomNavigationAndFloatingAb(val value: Boolean = false) : PartialState
    }
}
