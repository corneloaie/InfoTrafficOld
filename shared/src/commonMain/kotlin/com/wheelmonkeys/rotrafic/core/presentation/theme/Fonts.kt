package com.wheelmonkeys.rotrafic.core.presentation.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.Font
import rotrafic.shared.generated.resources.Res

@OptIn(ExperimentalResourceApi::class)
val montserratFontFamily: FontFamily
    @Composable
    get() = FontFamily(
        Font(
            resource = Res.font.montserrat_regular,
            weight = FontWeight.Normal
        ),
        Font(
            resource = Res.font.montserrat_medium,
            weight = FontWeight.Medium
        ),
        Font(
            resource = Res.font.montserrat_semi_bold,
            weight = FontWeight.SemiBold,
        ),
        Font(
            resource = Res.font.montserrat_bold,
            weight = FontWeight.Bold
        ),
        Font(
            resource = Res.font.montserrat_extra_bold,
            weight = FontWeight.ExtraBold
        ),
        Font(
            resource = Res.font.montserrat_black,
            weight = FontWeight.Black
        ),
        Font(
            resource = Res.font.montserrat_light,
            weight = FontWeight.Light
        ),
        Font(
            resource = Res.font.montserrat_thin,
            weight = FontWeight.Thin
        ),
        Font(
            resource = Res.font.montserrat_extra_light,
            weight = FontWeight.ExtraLight
        ),
        Font(
            resource = Res.font.montserrat_italic,
            weight = FontWeight.Normal,
            style = FontStyle.Italic
        ),
        Font(
            resource = Res.font.montserrat_medium_italic,
            weight = FontWeight.Medium,
            style = FontStyle.Italic
        ),
        Font(
            resource = Res.font.montserrat_semi_bold_italic,
            weight = FontWeight.SemiBold,
            style = FontStyle.Italic
        ),
        Font(
            resource = Res.font.montserrat_bold_italic,
            weight = FontWeight.Bold,
            style = FontStyle.Italic
        ),
        Font(
            resource = Res.font.montserrat_extra_bold_italic,
            weight = FontWeight.ExtraBold,
            style = FontStyle.Italic
        ),
        Font(
            resource = Res.font.montserrat_black_italic,
            weight = FontWeight.Black,
            style = FontStyle.Italic
        ),
        Font(
            resource = Res.font.montserrat_light_italic,
            weight = FontWeight.Light,
            style = FontStyle.Italic
        ),
        Font(
            resource = Res.font.montserrat_thin_italic,
            weight = FontWeight.Thin,
            style = FontStyle.Italic
        ),
        Font(
            resource = Res.font.montserrat_extra_light_italic,
            weight = FontWeight.ExtraLight,
            style = FontStyle.Italic
        ),
    )

@OptIn(ExperimentalResourceApi::class)
val robotoFontFamily: FontFamily
    @Composable
    get() = FontFamily(
        Font(
            resource = Res.font.roboto_regular,
            weight = FontWeight.Normal
        ),
        Font(
            resource = Res.font.roboto_medium,
            weight = FontWeight.Medium
        ),
        Font(
            resource = Res.font.roboto_bold,
            weight = FontWeight.Bold
        ),
        Font(
            resource = Res.font.roboto_black,
            weight = FontWeight.Black
        ),
        Font(
            resource = Res.font.roboto_light,
            weight = FontWeight.Light
        ),
        Font(
            resource = Res.font.roboto_thin,
            weight = FontWeight.Thin
        ),
        Font(
            resource = Res.font.roboto_italic,
            weight = FontWeight.Normal,
            style = FontStyle.Italic
        ),
        Font(
            resource = Res.font.roboto_medium_italic,
            weight = FontWeight.Medium,
            style = FontStyle.Italic
        ),
        Font(
            resource = Res.font.roboto_bold_italic,
            weight = FontWeight.Bold,
            style = FontStyle.Italic
        ),
        Font(
            resource = Res.font.roboto_black_italic,
            weight = FontWeight.Black,
            style = FontStyle.Italic
        ),
        Font(
            resource = Res.font.roboto_light_italic,
            weight = FontWeight.Light,
            style = FontStyle.Italic
        ),
        Font(
            resource = Res.font.roboto_thin_italic,
            weight = FontWeight.Thin,
            style = FontStyle.Italic
        ),
    )
