package core.presentation.util

import core.presentation.util.ValidationResult.InputError
import core.presentation.util.ValidationResult.InputSuccess
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.getString
import infotraffic.composeapp.generated.resources.*
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.empty_mandatory_field
import infotraffic.composeapp.generated.resources.general_error_field
import infotraffic.composeapp.generated.resources.password_error

const val REGEX_PASSWORD = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[A-Za-z\\d$@!%*?&]{8,}"
const val REGEX_EMAIL = "^[A-Za-z](.*)(@)(.+)(\\.)(.+)"

sealed interface ValidationResult {
    data class InputError(val message: String) : ValidationResult
    data object InputSuccess : ValidationResult
}

@OptIn(ExperimentalResourceApi::class)
private suspend fun validateField(
    input: String,
    isMandatoryField: Boolean,
    additionalValidation: ((String) -> Boolean?)?,
    additionalValidationError: String?
): ValidationResult =
    if (isMandatoryField && input.isEmpty()) {
        InputError(getString(Res.string.empty_mandatory_field))
    } else if (additionalValidation != null && additionalValidation(input) == false) {
        InputError(additionalValidationError ?: getString(Res.string.general_error_field))
    } else {
        InputSuccess
    }


@OptIn(ExperimentalResourceApi::class)
suspend fun validatePasswordField(password: String): ValidationResult =
    validateField(
        password,
        isMandatoryField = true,
        additionalValidation = { it.matches(Regex(REGEX_PASSWORD)) },
        additionalValidationError = getString(Res.string.password_error)
    )


@OptIn(ExperimentalResourceApi::class)
suspend fun validateEmailField(email: String): ValidationResult =
    validateField(
        email,
        isMandatoryField = true,
        additionalValidation = { it.matches(Regex(REGEX_EMAIL)) },
        additionalValidationError = getString(Res.string.email_error)
    )
