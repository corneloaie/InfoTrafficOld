package com.wheelmonkeys.rotrafic.core.localization

import com.wheelmonkeys.rotrafic.core.currentDeviceLanguage

interface Localize {
    val supportedLanguages: SupportedLanguages

    /**
     * This is where the translation is happening depending on passed localization.
     */
    fun localize(vararg args: Any): String {
        val builder = StringBuilder().also { stringBuilder ->
            args.forEach { arg ->
                stringBuilder.append("$arg ")
            }
        }

        // TODO: later get language from app's setting instead of device language.
        return when (currentDeviceLanguage) {
            Locales.ROMANIAN.value -> if (builder.isEmpty()) supportedLanguages.ro
            else "${supportedLanguages.ro} $builder"

            Locales.ENGLISH.value -> if (builder.isEmpty()) supportedLanguages.en
            else "${supportedLanguages.en} $builder"

            else -> if (builder.isEmpty()) supportedLanguages.en
            else "${supportedLanguages.en} $builder"
        }
    }
}
