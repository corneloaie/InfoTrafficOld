package com.wheelmonkeys.rotrafic.login.presentation

sealed interface LoginIntent {
    data class Login(val username: String, val password: String): LoginIntent
    data object ForgotPassword: LoginIntent
    data object Register: LoginIntent
    data class UsernameChanged(val username: String): LoginIntent
    data class PasswordChanged(val password: String): LoginIntent
}
