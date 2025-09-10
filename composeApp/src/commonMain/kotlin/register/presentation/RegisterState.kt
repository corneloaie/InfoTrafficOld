package register.presentation

import kotlinx.serialization.Serializable

@Serializable
data class RegisterState(
    val email: String = "",
    val password: String = "",
    val repeatedPassword: String = "",
    val code: String = "",
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val isRegisterSuccess: Boolean = false,
    val isEmailError: Boolean = false,
    val isPasswordError: Boolean = false,
    val isRepeatedPasswordError: Boolean = false,
    val emailSupportingText: String = "",
    val passwordSupportingText: String = "",
    val repeatedPasswordSupportingText: String = ""
) {
    sealed interface PartialState {
        data class EmailChanged(val email: String) : PartialState
        data class PasswordChanged(val password: String) : PartialState
        data class RepeatedPasswordChanged(val repeatedPassword: String) : PartialState
        data object Loading : PartialState
        data object Error : PartialState
        data class EmailError(val message: String) : PartialState
        data class PasswordError(val message: String) : PartialState
        data class RepeatedPasswordError(val message: String) : PartialState
        data object RegisterSuccess : PartialState
    }
}
