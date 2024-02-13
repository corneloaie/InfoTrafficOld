package com.wheelmonkeys.rotrafic.core.base

import com.wheelmonkeys.rotrafic.core.localization.Localize
import com.wheelmonkeys.rotrafic.core.localization.SupportedLanguages

enum class BaseStrings (override val supportedLanguages: SupportedLanguages) : Localize {
    EMPTY_MANDATORY_FIELD(
        SupportedLanguages(
            en = "This field is mandatory",
            ro = "Acest câmp este obligatoriu"
        )
    ),

    GENERAL_ERROR_FIELD(
        SupportedLanguages(
            en = "Invalid value for the current field.",
            ro = "Valoare invalidă pentru câmpul curent."
        )
    ),

    GENERAL_ERROR(
        SupportedLanguages(
            en = "An error occurred",
            ro = "A apărut o eroare"
        )
    ),
}