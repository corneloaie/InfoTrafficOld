package login.presentation

import androidx.lifecycle.SavedStateHandle
import core.base.BaseViewModel
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.general_error
import io.github.aakira.napier.Napier
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import login.domain.LoginRepository
import login.domain.model.LoginUserCredentials
import login.presentation.LoginState.PartialState
import org.jetbrains.compose.resources.getString
import pro.respawn.apiresult.onError
import pro.respawn.apiresult.onSuccess

class LoginViewModel(
    initialState: LoginState,
    savedStateHandle: SavedStateHandle,
    private val loginRepository: LoginRepository
) : BaseViewModel<LoginState, PartialState, LoginIntent, LoginEffect>(
    initialState = initialState,
    savedStateHandle = savedStateHandle,
    uiStateClass = LoginState::class,
) {
    override fun mapIntents(intent: LoginIntent): Flow<PartialState> =
        when (intent) {
            LoginIntent.ForgotPassword -> TODO()
            is LoginIntent.Login -> login(intent.username, intent.password)

            LoginIntent.Register -> navigateToRegister()
            is LoginIntent.PasswordChanged -> onPasswordChangedTextChanged(intent.password)
            is LoginIntent.UsernameChanged -> onUsernameChangedTextChanged(intent.username)
        }

    override fun reduceUiState(
        previousState: LoginState,
        partialState: PartialState
    ): LoginState = when (partialState) {
        PartialState.Error -> previousState.copy(isError = true, isLoading = false)
        PartialState.Loading -> previousState.copy(isLoading = true)
        is PartialState.PasswordChanged -> previousState.copy(
            password = partialState.password,
            isError = false
        )

        PartialState.PasswordError -> TODO()
        is PartialState.UsernameChanged -> previousState.copy(
            username = partialState.username,
            isError = false
        )

        PartialState.UsernameError -> TODO()
        PartialState.Success -> previousState.copy(isError = false, isLoading = false)
    }

    private fun onUsernameChangedTextChanged(username: String): Flow<PartialState> =
        flowOf(PartialState.UsernameChanged(username))

    private fun onPasswordChangedTextChanged(password: String): Flow<PartialState> =
        flowOf(PartialState.PasswordChanged(password))

    private fun navigateToRegister(): Flow<PartialState> = flow {
        sendEffect(LoginEffect.NavigateToRegister)
    }

    private fun login(username: String, password: String): Flow<PartialState> =
        flow {
            emit(PartialState.Loading)
            loginRepository.loginUser(LoginUserCredentials(email = username.trim(), password = password.trim()))
                .onSuccess {
                    emit(PartialState.Success)
                    sendEffect(LoginEffect.LoginSuccess)
                }
                .onError {
                    sendEffect(
                        LoginEffect.LoginError(
                            it.message ?: getString(Res.string.general_error)
                        )
                    )
                    emit(PartialState.Error)
                    Napier.e(it) { "Login error" }
                }
        }
}
