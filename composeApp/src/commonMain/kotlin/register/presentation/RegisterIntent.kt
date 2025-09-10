package register.presentation

sealed interface RegisterIntent {
    data class Register(val email: String, val password: String, val repeatedPassword: String) : RegisterIntent
    data class ValidateRegistration(val code: String) : RegisterIntent

    data class EmailChanged(val email: String) : RegisterIntent
    data class PasswordChanged(val password: String) : RegisterIntent
    data class CodeChanged(val code: String) : RegisterIntent

    data class RepeatedPasswordChanged(val repeatedPassword: String) :
        RegisterIntent
}