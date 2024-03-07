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
        days == 1L -> getString(Res.string.day, days)
        days > 0 -> getString(Res.string.days, days)
        hours == 1L -> getString(Res.string.hour, hours)
        hours > 0 -> getString(Res.string.hours, hours)
        minutes == 1L -> getString(Res.string.minute, minutes)
        minutes > 0 -> getString(Res.string.minutes, minutes)
        else -> getString(Res.string.just_now)
    }
}