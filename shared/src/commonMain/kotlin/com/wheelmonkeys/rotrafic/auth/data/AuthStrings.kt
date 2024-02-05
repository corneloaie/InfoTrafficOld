package com.wheelmonkeys.rotrafic.auth.data

import com.wheelmonkeys.rotrafic.core.presentation.util.Localize
import com.wheelmonkeys.rotrafic.core.presentation.util.SupportedLanguages

enum class AuthStrings (override val supportedLanguages: SupportedLanguages) : Localize {
    LOGIN_TITLE(
        SupportedLanguages(
            en = "Let\'s sign you in.",
            ro = "Să te conectăm."
        )
    ),
    LOGIN_SUBTITLE(
        SupportedLanguages(
            en = "Welcome back.\nYou\'ve been missed!",
            ro = "Bine ai revenit.\nȚi-am simțit lipsa!"
        )
    ),
    LOGIN_BUTTON_SIGN_IN(
        SupportedLanguages(
            en = "Sign in",
            ro = "Conectează-te"
        )
    ),
    LOGIN_REGISTER(
        SupportedLanguages(
            en = "Register",
            ro = "Înregistrează-te"
        )
    ),
    LOGIN_NO_ACCOUNT(
        SupportedLanguages(
            en = "Don\'t have an account?",
            ro = "Nu aveți cont?"
        )
    ),
    LOGIN_USERNAME_HINT(
        SupportedLanguages(
            en = "Email",
            ro = "Email"
        )
    ),
    LOGIN_PASSWORD_HINT(
        SupportedLanguages(
            en = "Password",
            ro = "Parolă"
        )
    ),
}
