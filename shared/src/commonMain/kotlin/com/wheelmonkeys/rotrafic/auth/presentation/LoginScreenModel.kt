package com.wheelmonkeys.rotrafic.auth.presentation

import com.wheelmonkeys.rotrafic.auth.domain.LoginRepository
import com.wheelmonkeys.rotrafic.auth.domain.model.UserCredentials
import com.wheelmonkeys.rotrafic.auth.presentation.LoginState.PartialState
import com.wheelmonkeys.rotrafic.core.base.BaseStateScreenModel
import kotlinx.coroutines.flow.Flow

class LoginScreenModel(initialState: LoginState, private val loginRepository: LoginRepository) :
    BaseStateScreenModel<LoginState, PartialState, LoginIntent>(initialState) {
    override fun mapIntents(intent: LoginIntent): Flow<PartialState> {
        when (intent) {
            LoginIntent.CreateAccount -> TODO()
            is LoginIntent.Login -> TODO()
            LoginIntent.Register -> TODO()
        }
    }

    override fun reduceUiState(
        previousState: LoginState,
        partialState: PartialState
    ): LoginState {
        TODO("Not yet implemented")
    }


    suspend fun login(username: String, password: String) {
        loginRepository.loginUser(UserCredentials(username, password))

    }
}
