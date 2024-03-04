package feed.data

import core.localization.Localize
import core.localization.SupportedLanguages

enum class FeedStrings(override val supportedLanguages: SupportedLanguages) : Localize {
    FEED_ERROR(
        SupportedLanguages(
            en = "Error loading feed",
            ro = "Eroare la încărcarea feed-ului"
        )
    )
}