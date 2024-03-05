package core.presentation.util

import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.getString
import rotrafic.composeapp.generated.resources.*
import rotrafic.composeapp.generated.resources.Res
import rotrafic.composeapp.generated.resources.day
import rotrafic.composeapp.generated.resources.days
import rotrafic.composeapp.generated.resources.hour

@OptIn(ExperimentalResourceApi::class)
suspend fun computeTimeElapsed(currentTimeUnix: Long, createdAtUnix: Long): String {
    val elapsedMillis = currentTimeUnix - createdAtUnix

    val seconds = elapsedMillis / 1000
    val minutes = seconds / 60
    val hours = minutes / 60
    val days = hours / 24

    return when {
        days == 1L -> "$days ${getString(Res.string.day)}}"
        days > 0 -> "$days ${getString(Res.string.days)}"
        hours == 1L -> "$hours ${getString(Res.string.hour)}"
        hours > 0 -> "$hours ${getString(Res.string.hours)}"
        minutes == 1L -> "$minutes ${getString(Res.string.minute)}}"
        minutes > 0 -> "$minutes ${getString(Res.string.minutes)}}"
        else -> getString(Res.string.just_now)
    }
}