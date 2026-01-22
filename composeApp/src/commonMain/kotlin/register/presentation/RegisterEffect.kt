package register.presentation

sealed interface RegisterEffect {

    data object RegisterValidationSuccess : RegisterEffect
    data class RegisterValidationFailed(val message: String) : RegisterEffect
    data class RegisterError(val message: String) : RegisterEffect
}