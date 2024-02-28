package com.wheelmonkeys.rotrafic.core.base

import io.github.aakira.napier.Napier
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.scan
import kotlinx.coroutines.launch
import moe.tlaster.precompose.stateholder.SavedStateHolder
import moe.tlaster.precompose.viewmodel.ViewModel
import moe.tlaster.precompose.viewmodel.viewModelScope

private const val SAVED_UI_STATE_KEY = "savedUiStateKey"

@Suppress("UNCHECKED_CAST")
abstract class BaseViewModel<UI_STATE, PARTIAL_UI_STATE, INTENT, EFFECT>(
    initialState: UI_STATE,
    savedStateHolder: SavedStateHolder,
) : ViewModel() {

    private val mutableState = MutableStateFlow(
        savedStateHolder.consumeRestored(SAVED_UI_STATE_KEY) as UI_STATE ?: initialState
    )
    val uiState: StateFlow<UI_STATE> = mutableState

    private val effectChannel = Channel<EFFECT>(Channel.CONFLATED)
    val effect = effectChannel.receiveAsFlow()

    private val intentFlowListenerStarted = CompletableDeferred<Unit>()
    private val continuousFlowPartialStateListenerStarted = CompletableDeferred<Unit>()

    private val intentFlow = MutableSharedFlow<INTENT>()
    private val continuousPartialStateFlow = MutableSharedFlow<PARTIAL_UI_STATE>()

    init {
        savedStateHolder.registerProvider(SAVED_UI_STATE_KEY) {
            mutableState.value
        }

        viewModelScope.launch {
            merge(
                userIntents(),
                continuousFlows()
            )
                .scan(initial = mutableState.value, operation = ::reduceUiState)
                .catch { cause -> Napier.e(cause.message ?: "", cause) }
                .collect {
                    mutableState.value = it
                }
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun userIntents(): Flow<PARTIAL_UI_STATE> =
        intentFlow
            .onStart { intentFlowListenerStarted.complete(Unit) }
            .flatMapConcat(transform = ::mapIntents)

    private fun continuousFlows(): Flow<PARTIAL_UI_STATE> =
        continuousPartialStateFlow
            .onStart { continuousFlowPartialStateListenerStarted.complete(Unit) }

    fun acceptIntent(intent: INTENT) {
        viewModelScope.launch {
            intentFlowListenerStarted.await()
            intentFlow.emit(intent)
        }
    }

    protected fun observeContinuousChanges(changesFlow: Flow<PARTIAL_UI_STATE>): Job =
        viewModelScope.launch {
            continuousFlowPartialStateListenerStarted.await()
            continuousPartialStateFlow.emitAll(changesFlow)
        }

    protected abstract fun mapIntents(intent: INTENT): Flow<PARTIAL_UI_STATE>

    protected abstract fun reduceUiState(
        previousState: UI_STATE,
        partialState: PARTIAL_UI_STATE
    ): UI_STATE

    protected fun sendEffect(event: EFFECT) {
        viewModelScope.launch {
            effectChannel.send(event)
        }
    }
}
