package com.wheelmonkeys.rotrafic.core.base

import cafe.adriel.voyager.core.model.StateScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import io.github.aakira.napier.Napier
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.scan
import kotlinx.coroutines.launch

abstract class BaseStateScreenModel<UI_STATE, PARTIAL_UI_STATE, INTENT, EFFECT>(initialState: UI_STATE) :
    StateScreenModel<UI_STATE>(initialState) {

    private val effectChannel = Channel<EFFECT>(Channel.CONFLATED)
    val effect = effectChannel.receiveAsFlow()
    fun init() {
        screenModelScope.launch {
            merge(
                userIntents(),
                continuousFlows()
            )
                .scan(initial = state.value, operation = ::reduceUiState)
                .catch { cause -> Napier.e(cause.message ?: "", cause) }
                .collect {
                    mutableState.value = it
                }
        }
    }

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

    protected fun sendEffect(event: EFFECT) {
        screenModelScope.launch {
            effectChannel.send(event)
        }
    }

}