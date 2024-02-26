package com.wheelmonkeys.rotrafic.app.presentation

import com.wheelmonkeys.rotrafic.app.presentation.AppEffect.NavigateToScreen
import com.wheelmonkeys.rotrafic.app.presentation.AppEffect.ShowSnackbar
import com.wheelmonkeys.rotrafic.app.presentation.AppState.PartialState
import com.wheelmonkeys.rotrafic.core.base.BaseViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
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
        }


    override fun reduceUiState(previousState: AppState, partialState: PartialState): AppState {
        TODO("Not yet implemented")
    }

}