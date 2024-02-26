package com.wheelmonkeys.rotrafic.login.presentation

import com.wheelmonkeys.rotrafic.core.base.BaseStrings
import com.wheelmonkeys.rotrafic.core.base.BaseViewModel
import com.wheelmonkeys.rotrafic.login.domain.LoginRepository
import com.wheelmonkeys.rotrafic.login.domain.model.UserCredentials
import com.wheelmonkeys.rotrafic.login.presentation.LoginState.PartialState
import io.github.aakira.napier.Napier
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import moe.tlaster.precompose.stateholder.SavedStateHolder
import pro.respawn.apiresult.onError
import pro.respawn.apiresult.onSuccess

class LoginViewModel(
    initialState: LoginState,
    savedStateHolder: SavedStateHolder,
    private val loginRepository: LoginRepository
) : BaseViewModel<LoginState, PartialState, LoginIntent, LoginEffect>(
    initialState,
    savedStateHolder
) {
    override fun mapIntents(intent: LoginIntent): Flow<PartialState> =
        when (intent) {
            LoginIntent.ForgotPassword -> TODO()
            is LoginIntent.Login -> login(intent.username, intent.password)

            LoginIntent.Register -> TODO()
            is LoginIntent.PasswordChanged -> onPasswordChangedTextChanged(intent.password)
            is LoginIntent.UsernameChanged -> onUsernameChangedTextChanged(intent.username)
        }


    private fun onUsernameChangedTextChanged(username: String): Flow<PartialState> =
        flowOf(PartialState.UsernameChanged(username))

    private fun onPasswordChangedTextChanged(password: String): Flow<PartialState> =
        flowOf(PartialState.PasswordChanged(password))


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


    private fun login(username: String, password: String): Flow<PartialState> =
        flow {
            emit(PartialState.Loading)
            loginRepository.loginUser(UserCredentials(username.trim(), password.trim()))
                .onSuccess {
                    emit(PartialState.Success)
                    sendEffect(LoginEffect.LoginSuccess)
                    Napier.d { "Login success" }
                }
                .onError {
                    sendEffect(
                        LoginEffect.LoginError(
                            it.message ?: BaseStrings.GENERAL_ERROR.localize()
                        )
                    )
                    emit(PartialState.Error)
                    Napier.e(it) { "Login error" }
                }
        }
}
