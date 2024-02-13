package com.wheelmonkeys.rotrafic.core.presentation.util

import com.wheelmonkeys.rotrafic.login.data.LoginStrings
import com.wheelmonkeys.rotrafic.core.base.BaseStrings
import com.wheelmonkeys.rotrafic.core.presentation.util.ValidationResult.InputError
import com.wheelmonkeys.rotrafic.core.presentation.util.ValidationResult.InputSuccess

const val REGEX_PASSWORD = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[A-Za-z\\d\$@\$!%*?&]{8,}"
const val REGEX_EMAIL = "^[A-Za-z](.*)([@]{1})(.{1,})(\\.)(.{1,})"

sealed interface ValidationResult {
    data class InputError(val message: String) : ValidationResult
    data object InputSuccess : ValidationResult
}

private fun validateField(
    input: String,
    isMandatoryField: Boolean,
    additionalValidation: ((String) -> Boolean?)?,
    additionalValidationError: String?
): ValidationResult =
    if (isMandatoryField && input.isEmpty()) {
        InputError(BaseStrings.EMPTY_MANDATORY_FIELD.localize())
    } else if (additionalValidation != null && additionalValidation(input) == false) {
        InputError(additionalValidationError ?: BaseStrings.GENERAL_ERROR_FIELD.localize())
    } else {
        InputSuccess
    }


fun validatePasswordField(password: String): ValidationResult =
    validateField(
        password,
        isMandatoryField = true,
        additionalValidation = { it.matches(Regex(REGEX_PASSWORD)) },
        additionalValidationError = LoginStrings.PASSWORD_ERROR.localize()
    )


fun validateEmailField(email: String): ValidationResult =
    validateField(
        email,
        isMandatoryField = true,
        additionalValidation = { it.matches(Regex(REGEX_EMAIL)) },
        additionalValidationError = LoginStrings.EMAIL_ERROR.localize()
    )
