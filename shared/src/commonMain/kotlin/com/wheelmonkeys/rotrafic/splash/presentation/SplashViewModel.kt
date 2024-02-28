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
            is PartialState.Loading -> previousState.copy(isLoading = partialState.isLoading)
            is PartialState.Token -> previousState.copy(token = partialState.token)
        }


    private fun getToken(): Flow<PartialState> = flow {
        val result = splashRepository.getToken()
        result.onSuccess {
            val jwt = it?.extractJWT()
            Napier.d { "JWT: $jwt" }
            emit(PartialState.Token(it))
            sendEffect(SplashEffect.NavigateToFeed)
        }.onError {
            emit(PartialState.Token(null))
            sendEffect(SplashEffect.NavigateToLogin)
        }
    }

}