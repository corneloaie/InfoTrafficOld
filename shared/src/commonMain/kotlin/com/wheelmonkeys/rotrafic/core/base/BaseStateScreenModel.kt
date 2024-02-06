package com.wheelmonkeys.rotrafic.core.base

import cafe.adriel.voyager.core.model.StateScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

abstract class BaseStateScreenModel<UI_STATE, PARTIAL_UI_STATE, INTENT>(initialState: UI_STATE) :
    StateScreenModel<UI_STATE>(initialState) {

    private val intentFlowListenerStarted = CompletableDeferred<Unit>()
    private val continuousFlowPartialStateListenerStarted = CompletableDeferred<Unit>()

    private val intentFlow = MutableSharedFlow<INTENT>()
    private val continuousPartialStateFlow = MutableSharedFlow<PARTIAL_UI_STATE>()

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun userIntents(): Flow<PARTIAL_UI_STATE> =
        intentFlow
            .onStart { intentFlowListenerStarted.complete(Unit) }
            .flatMapConcat(transform = ::mapIntents)

    private fun continuousFlows(): Flow<PARTIAL_UI_STATE> =
        continuousPartialStateFlow
            .onStart { continuousFlowPartialStateListenerStarted.complete(Unit) }

    fun acceptIntent(intent: INTENT) {
        screenModelScope.launch {
            intentFlowListenerStarted.await()
            intentFlow.emit(intent)
        }
    }

    protected fun observeContinuousChanges(changesFlow: Flow<PARTIAL_UI_STATE>): Job =
        screenModelScope.launch {
            continuousFlowPartialStateListenerStarted.await()
            continuousPartialStateFlow.emitAll(changesFlow)
        }

    protected abstract fun mapIntents(intent: INTENT): Flow<PARTIAL_UI_STATE>

    protected abstract fun reduceUiState(
        previousState: UI_STATE,
        partialState: PARTIAL_UI_STATE
    ): UI_STATE

}