package com.wheelmonkeys.rotrafic.app.presentation

import com.wheelmonkeys.rotrafic.app.presentation.AppEffect.NavigateToScreen
import com.wheelmonkeys.rotrafic.app.presentation.AppEffect.ShowSnackbar
import com.wheelmonkeys.rotrafic.app.presentation.AppState.PartialState
import com.wheelmonkeys.rotrafic.core.base.BaseViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import moe.tlaster.precompose.stateholder.SavedStateHolder

class AppViewModel(initialState: AppState, savedStateHolder: SavedStateHolder) :
    BaseViewModel<AppState, PartialState, AppIntent, AppEffect>(initialState, savedStateHolder) {
    override fun mapIntents(intent: AppIntent): Flow<PartialState> =
        when (intent) {
            is AppIntent.ShowSnackbar -> flow {
                sendEffect(ShowSnackbar(intent.snackbarUiModel))
            }

            is AppIntent.NavigateToScreen -> flow {
                sendEffect(NavigateToScreen(intent.route))

            }

            is AppIntent.ShowBottomNavigation -> flowOf(PartialState.ShowBottomNavigation(intent.value))
            is AppIntent.ShowBottomNavigationAndFloatingAb -> flowOf(
                PartialState.ShowBottomNavigationAndFloatingAb(
                    intent.value
                )
            )

            is AppIntent.ShowFloatingActionButton -> flowOf(
                PartialState.ShowFloatingActionButton(
                    intent.value
                )
            )
        }


    override fun reduceUiState(previousState: AppState, partialState: PartialState): AppState =
        when (partialState) {
            is PartialState.LoggedIn -> previousState.copy(loggedIn = true)
            is PartialState.ShowBottomNavigation -> previousState.copy(showBottomNavigation = partialState.value)
            is PartialState.ShowFloatingActionButton -> previousState.copy(
                showFloatingActionButton = partialState.value
            )

            is PartialState.ShowBottomNavigationAndFloatingAb -> previousState.copy(
                showBottomNavigation = partialState.value,
                showFloatingActionButton = partialState.value
            )
        }
}