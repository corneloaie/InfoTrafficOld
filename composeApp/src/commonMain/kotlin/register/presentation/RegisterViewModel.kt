package register.presentation

import androidx.lifecycle.SavedStateHandle
import core.base.BaseViewModel
import core.presentation.util.ValidationResult
import core.presentation.util.validateEmailField
import core.presentation.util.validatePasswordField
import core.presentation.util.validateRepeatedPasswordField
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.general_error
import io.github.aakira.napier.Napier
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import org.jetbrains.compose.resources.getString
import pro.respawn.apiresult.onError
import pro.respawn.apiresult.onSuccess
import register.domain.RegisterRepository
import register.presentation.RegisterState.PartialState

class RegisterViewModel(
    initialState: RegisterState,
    savedStateHandle: SavedStateHandle,
    val registerRepository: RegisterRepository,
) : BaseViewModel<RegisterState, PartialState, RegisterIntent, RegisterEffect>(
    initialState = initialState,
    savedStateHandle = savedStateHandle,
    uiStateClass = RegisterState::class,
) {
    override fun mapIntents(intent: RegisterIntent): Flow<PartialState> = when (intent) {
        is RegisterIntent.PasswordChanged -> onPasswordTextChanged(intent.password)
        is RegisterIntent.Register -> register(
            email = intent.email,
            password = intent.password,
            repeatedPassword = intent.repeatedPassword
        )

        is RegisterIntent.RepeatedPasswordChanged -> onRepeatedPasswordTextChanged(
            repeatedPassword = intent.repeatedPassword
        )

        is RegisterIntent.EmailChanged -> onEmailTextChanged(intent.email)
        is RegisterIntent.ValidateRegistration -> validateRegistration(
            code = intent.code,
            email = uiState.value.email,
        )

        is RegisterIntent.CodeChanged -> onCodeTextChanged(intent.code)
    }

    override fun reduceUiState(
        previousState: RegisterState,
        partialState: PartialState
    ): RegisterState = when (partialState) {
        PartialState.Error -> previousState.copy(isLoading = false, isError = true)
        PartialState.Loading -> previousState.copy(isLoading = true)
        is PartialState.PasswordChanged -> previousState.copy(
            password = partialState.password,
            isPasswordError = false
        )

        is PartialState.PasswordError -> previousState.copy(
            isPasswordError = true,
            passwordSupportingText = partialState.message
        )

        is PartialState.RepeatedPasswordChanged -> previousState.copy(repeatedPassword = partialState.repeatedPassword)
        PartialState.RegisterSuccess -> previousState.copy(
            isLoading = false,
            isRegisterSuccess = true
        )

        is PartialState.EmailChanged -> previousState.copy(
            email = partialState.email,
            isEmailError = false
        )

        is PartialState.EmailError -> previousState.copy(
            isEmailError = true,
            emailSupportingText = partialState.message
        )

        is PartialState.RepeatedPasswordError -> previousState.copy(
            isRepeatedPasswordError = true,
            repeatedPasswordSupportingText = partialState.message
        )
    }

    private fun onCodeTextChanged(code: String): Flow<PartialState> =
        flowOf(PartialState.EmailChanged(code))

    private fun onEmailTextChanged(email: String): Flow<PartialState> =
        flowOf(PartialState.EmailChanged(email))

    private fun onPasswordTextChanged(password: String): Flow<PartialState> =
        flowOf(PartialState.PasswordChanged(password))


    private fun onRepeatedPasswordTextChanged(
        repeatedPassword: String
    ): Flow<PartialState> = flowOf(PartialState.RepeatedPasswordChanged(repeatedPassword))

    private fun validateRegistration(
        code: String,
        email: String
    ): Flow<PartialState> = flow {
        registerRepository.validateRegistration(email = email, code = code).onSuccess {
            sendEffect(RegisterEffect.RegisterValidationSuccess)
        }
            .onError {
                sendEffect(
                    RegisterEffect.RegisterValidationFailed(
                        it.message ?: getString(Res.string.general_error)
                    )
                )
                emit(PartialState.Error)
                Napier.e(it) { "Register error" }
            }
    }

    private fun register(
        email: String,
        password: String,
        repeatedPassword: String
    ): Flow<PartialState> =
        flow {
            val emailValidationResult = validateEmailField(email)
            val passwordValidationResult = validatePasswordField(password)
            val repeatedPasswordValidationResult =
                validateRepeatedPasswordField(password, repeatedPassword)
            when {
                emailValidationResult is ValidationResult.InputError -> {
                    emit(PartialState.EmailError(emailValidationResult.message))
                }

                passwordValidationResult is ValidationResult.InputError -> {
                    emit(PartialState.PasswordError(passwordValidationResult.message))
                }

                repeatedPasswordValidationResult is ValidationResult.InputError -> {
                    emit(PartialState.RepeatedPasswordError(repeatedPasswordValidationResult.message))
                }

                emailValidationResult is ValidationResult.InputSuccess &&
                        passwordValidationResult is ValidationResult.InputSuccess &&
                        repeatedPasswordValidationResult is ValidationResult.InputSuccess -> {
                    emit(PartialState.Loading)
                    registerRepository.register(
                        email = email.trim(),
                        password = password.trim()

                    ).onSuccess {
                        emit(PartialState.RegisterSuccess)
                    }
                        .onError {
                            sendEffect(
                                RegisterEffect.RegisterError(
                                    it.message ?: getString(Res.string.general_error)
                                )
                            )
                            emit(PartialState.Error)
                            Napier.e(it) { "Register error" }
                        }
                }
            }

        }
}