package login.presentation

import kotlinx.serialization.Serializable

@Serializable
data class LoginState(
    val username: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val isUsernameError: Boolean = false,
    val isPasswordError: Boolean = false,
    val usernameSupportingText: String = "",
    val passwordSupportingText: String = ""
) {
    sealed interface PartialState {
        data class UsernameChanged(val username: String) : PartialState
        data class PasswordChanged(val password: String) : PartialState
        data object Loading : PartialState
        data object Error : PartialState
        data object UsernameError : PartialState
        data object PasswordError : PartialState
        data object Success : PartialState
    }
}



