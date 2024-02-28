package com.wheelmonkeys.rotrafic.splash.presentation

import com.wheelmonkeys.rotrafic.core.base.BaseViewModel
import com.wheelmonkeys.rotrafic.core.database.extractJWT
import com.wheelmonkeys.rotrafic.splash.domain.SplashRepository
import com.wheelmonkeys.rotrafic.splash.presentation.SplashState.PartialState
import io.github.aakira.napier.Napier
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import moe.tlaster.precompose.stateholder.SavedStateHolder
import pro.respawn.apiresult.onError
import pro.respawn.apiresult.onSuccess

class SplashViewModel(
    initialState: SplashState,
    savedStateHolder: SavedStateHolder,
    private val splashRepository: SplashRepository
) : BaseViewModel<SplashState, PartialState, SplashIntent, SplashEffect>(
    initialState,
    savedStateHolder
) {

    init {
        acceptIntent(SplashIntent.DecideNavigation)
    }

    override fun mapIntents(intent: SplashIntent): Flow<PartialState> =
        when (intent) {
            SplashIntent.DecideNavigation -> getToken()
        }


    override fun reduceUiState(
        previousState: SplashState,
        partialState: PartialState
    ): SplashState =
        when (partialState) {
            PartialState.Loading -> previousState.copy(isLoading = true)
            PartialState.Loaded -> previousState.copy(isLoading = false)
        }


    private fun getToken(): Flow<PartialState> = flow {
        emit(PartialState.Loading)
        val result = splashRepository.getToken()
        result.onSuccess {
            it?.let { token ->
                val jwt = token.extractJWT()
                Napier.d { "JWT: $jwt" }
                sendEffect(SplashEffect.NavigateToFeed)
            } ?: run {
                sendEffect(SplashEffect.NavigateToLogin)
            }
            emit(PartialState.Loaded)
        }.onError {
            sendEffect(SplashEffect.NavigateToLogin)
            emit(PartialState.Loaded)
        }
    }

}