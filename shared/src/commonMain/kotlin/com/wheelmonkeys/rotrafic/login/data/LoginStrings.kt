package com.wheelmonkeys.rotrafic.login.data

import com.wheelmonkeys.rotrafic.core.localization.Localize
import com.wheelmonkeys.rotrafic.core.localization.SupportedLanguages

enum class LoginStrings(override val supportedLanguages: SupportedLanguages) : Localize {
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
            en = "Forgot your password?",
            ro = "Ți-ai uitat parola?"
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
    LOGIN_HIDE_PASSWORD(
        SupportedLanguages(
            en = "Hide password",
            ro = "Ascunde parola"
        )
    ),
    LOGIN_SHOW_PASSWORD(
        SupportedLanguages(
            en = "Show password",
            ro = "Arată parola"
        )
    ),
    LOGIN_ERROR(
        SupportedLanguages(
            en = "Invalid username or password",
            ro = "Nume de utilizator sau parolă incorecte"
        )
    ),
    PASSWORD_ERROR(
        SupportedLanguages(
            en = "Password must contain at least 8 characters, one uppercase letter, one lowercase letter and one number.",
            ro = "Parola trebuie să conțină cel puțin 8 caractere, o literă mare, o literă mică și un număr."
        )
    ),
    EMAIL_ERROR(
        SupportedLanguages(
            en = "Invalid email address",
            ro = "Adresă de email invalidă"
        )
    ),
}
