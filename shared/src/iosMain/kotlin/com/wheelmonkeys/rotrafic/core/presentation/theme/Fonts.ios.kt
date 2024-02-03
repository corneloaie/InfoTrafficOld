package com.wheelmonkeys.rotrafic.core.presentation.theme

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.platform.Font
import kotlinx.coroutines.runBlocking
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.resource

private val cache: MutableMap<String, Font> = mutableMapOf()

@OptIn(ExperimentalResourceApi::class)
fun font(
    resId: String,
    weight: FontWeight,
    style: FontStyle
): Font {
    return cache.getOrPut(resId) {
        val byteArray = runBlocking {
            resource("font/$resId.ttf").readBytes()
        }
        Font(resId, byteArray, weight, style)
    }
}

actual val montserratFontFamily: FontFamily
    get() = FontFamily(
        font(
            resId = "montserrat_regular",
            weight = FontWeight.Normal,
            style = FontStyle.Normal
        ),
        font(
            resId = "montserrat_medium",
            weight = FontWeight.Medium,
            style = FontStyle.Normal
        ),
        font(
            resId = "montserrat_semi_bold",
            weight = FontWeight.SemiBold,
            style = FontStyle.Normal
        ),
        font(
            resId = "montserrat_bold",
            weight = FontWeight.Bold,
            style = FontStyle.Normal
        ),
        font(
            resId = "montserrat_extra_bold",
            weight = FontWeight.ExtraBold,
            style = FontStyle.Normal
        ),
        font(
            resId = "montserrat_black",
            weight = FontWeight.Black,
            style = FontStyle.Normal
        ),
        font(
            resId = "montserrat_light",
            weight = FontWeight.Light,
            style = FontStyle.Normal
        ),
        font(
            resId = "montserrat_thin",
            weight = FontWeight.Thin,
            style = FontStyle.Normal
        ),
        font(
            resId = "montserrat_extra_light",
            weight = FontWeight.ExtraLight,
            style = FontStyle.Normal
        ),
        font(
            resId = "montserrat_italic",
            weight = FontWeight.Normal,
            style = FontStyle.Italic
        ),
        font(
            resId = "montserrat_medium_italic",
            weight = FontWeight.Medium,
            style = FontStyle.Italic
        ),
        font(
            resId = "montserrat_semi_bold_italic",
            weight = FontWeight.SemiBold,
            style = FontStyle.Italic
        ),
        font(
            resId = "montserrat_bold_italic",
            weight = FontWeight.Bold,
            style = FontStyle.Italic
        ),
        font(
            resId = "montserrat_extra_bold_italic",
            weight = FontWeight.ExtraBold,
            style = FontStyle.Italic
        ),
        font(
            resId = "montserrat_black_italic",
            weight = FontWeight.Black,
            style = FontStyle.Italic
        ),
        font(
            resId = "montserrat_light_italic",
            weight = FontWeight.Light,
            style = FontStyle.Italic
        ),
        font(
            resId = "montserrat_thin_italic",
            weight = FontWeight.Thin,
            style = FontStyle.Italic
        ),
        font(
            resId = "montserrat_extra_light_italic",
            weight = FontWeight.ExtraLight,
            style = FontStyle.Italic
        ),
    )

actual val robotoFontFamily: FontFamily
    get() = FontFamily(
        font(
            resId = "roboto_regular",
            weight = FontWeight.Normal,
            style = FontStyle.Normal
        ),
        font(
            resId = "roboto_medium",
            weight = FontWeight.Medium,
            style = FontStyle.Normal
        ),
        font(
            resId = "roboto_bold",
            weight = FontWeight.Bold,
            style = FontStyle.Normal
        ),
        font(
            resId = "roboto_black",
            weight = FontWeight.Black,
            style = FontStyle.Normal
        ),
        font(
            resId = "roboto_light",
            weight = FontWeight.Light,
            style = FontStyle.Normal
        ),
        font(
            resId = "roboto_thin",
            weight = FontWeight.Thin,
            style = FontStyle.Normal
        ),
        font(
            resId = "roboto_italic",
            weight = FontWeight.Normal,
            style = FontStyle.Italic
        ),
        font(
            resId = "roboto_medium_italic",
            weight = FontWeight.Medium,
            style = FontStyle.Italic
        ),
        font(
            resId = "roboto_bold_italic",
            weight = FontWeight.Bold,
            style = FontStyle.Italic
        ),
        font(
            resId = "roboto_black_italic",
            weight = FontWeight.Black,
            style = FontStyle.Italic
        ),
        font(
            resId = "roboto_light_italic",
            weight = FontWeight.Light,
            style = FontStyle.Italic
        ),
        font(
            resId = "roboto_thin_italic",
            weight = FontWeight.Thin,
            style = FontStyle.Italic
        ),
    )
