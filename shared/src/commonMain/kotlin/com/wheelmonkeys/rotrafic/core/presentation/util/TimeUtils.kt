package com.wheelmonkeys.rotrafic.core.presentation.util

import com.wheelmonkeys.rotrafic.core.base.BaseStrings

fun computeTimeElapsed(currentTimeUnix: Long, createdAtUnix: Long): String {
    val elapsedMillis = currentTimeUnix - createdAtUnix

    val seconds = elapsedMillis / 1000
    val minutes = seconds / 60
    val hours = minutes / 60
    val days = hours / 24

    return when {
        days == 1L -> "$days ${BaseStrings.DAY.localize()}"
        days > 0 -> "$days ${BaseStrings.DAYS.localize()}"
        hours == 1L -> "$hours ${BaseStrings.HOUR.localize()}"
        hours > 0 -> "$hours ${BaseStrings.HOURS.localize()}"
        minutes == 1L -> "$minutes ${BaseStrings.MINUTE.localize()}"
        minutes > 0 -> "$minutes ${BaseStrings.MINUTES.localize()}"
        else -> BaseStrings.JUST_NOW.localize()
    }
}