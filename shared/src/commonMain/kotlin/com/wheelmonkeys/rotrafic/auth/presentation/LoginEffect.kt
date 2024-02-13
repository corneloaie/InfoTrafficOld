package com.wheelmonkeys.rotrafic.auth.presentation

sealed interface LoginEffect {
    data object LoginSuccess : LoginEffect
    data class LoginError(val message: String) : LoginEffect
}