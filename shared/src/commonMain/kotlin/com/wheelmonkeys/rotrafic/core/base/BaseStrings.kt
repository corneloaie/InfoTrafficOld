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

    DAY(
        SupportedLanguages(
            en = "day",
            ro = "zi"
        )
    ),

    DAYS(
        SupportedLanguages(
            en = "days",
            ro = "zile"
        )
    ),

    HOUR(
        SupportedLanguages(
            en = "hour",
            ro = "oră"
        )
    ),

    HOURS(
        SupportedLanguages(
            en = "hours",
            ro = "ore"
        )
    ),

    MINUTE(
        SupportedLanguages(
            en = "minute",
            ro = "minut"
        )
    ),

    MINUTES(
        SupportedLanguages(
            en = "minutes",
            ro = "minute"
        )
    ),

    JUST_NOW(
        SupportedLanguages(
            en = "Just now",
            ro = "Chiar acum"
        )
    );

}