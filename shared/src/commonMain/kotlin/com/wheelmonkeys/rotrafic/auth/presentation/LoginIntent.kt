package com.wheelmonkeys.rotrafic.auth.presentation

sealed interface LoginIntent {
    data class Login(val username: String, val password: String): LoginIntent
    data object CreateAccount: LoginIntent
    data object Register: LoginIntent

}