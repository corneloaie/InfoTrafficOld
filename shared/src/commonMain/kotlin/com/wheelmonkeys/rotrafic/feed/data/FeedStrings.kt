package com.wheelmonkeys.rotrafic.feed.data

import com.wheelmonkeys.rotrafic.core.localization.Localize
import com.wheelmonkeys.rotrafic.core.localization.SupportedLanguages

enum class FeedStrings(override val supportedLanguages: SupportedLanguages): Localize {
    FEED_ERROR(
        SupportedLanguages(
            en = "Error loading feed",
            ro = "Eroare la încărcarea feed-ului"
        )
    )
}