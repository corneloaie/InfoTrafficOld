package splash.presentation

import core.base.BaseViewModel
import core.database.extractJWT
import io.github.aakira.napier.Napier
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import moe.tlaster.precompose.stateholder.SavedStateHolder
import pro.respawn.apiresult.onError
import pro.respawn.apiresult.onSuccess
import splash.domain.SplashRepository
import splash.presentation.SplashState.PartialState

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