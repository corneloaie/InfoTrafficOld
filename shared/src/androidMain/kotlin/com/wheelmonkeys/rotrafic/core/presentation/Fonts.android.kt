package com.wheelmonkeys.rotrafic.core.presentation

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.wheelmonkeys.rotrafic.R

actual val montserratFontFamily: FontFamily
    get() = FontFamily(
        Font(
            resId = R.font.montserrat_regular,
            weight = FontWeight.Normal
        ),
    )