package login.presentation

sealed interface LoginEffect {
    data object LoginSuccess : LoginEffect
    data class LoginError(val message: String) : LoginEffect
    data object NavigateToRegister : LoginEffect
}