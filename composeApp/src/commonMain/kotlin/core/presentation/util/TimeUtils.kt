package core.presentation.util

import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.getString
import infotraffic.composeapp.generated.resources.*
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.day
import infotraffic.composeapp.generated.resources.days
import infotraffic.composeapp.generated.resources.hour

/**
 * Annotated with @OptIn(ExperimentalResourceApi::class), this function is a suspending function and
 * may cause the enclosing coroutine to be suspended.
 *
 * Utilizes the ExperimentalResourceApi which may change or be removed in the future. To use this function,
 * you should opt-in.
 *
 * The function takes in two Long parameters: currentTimeUnix and createdAtUnix. Both parameters represent
 * a Unix time in milliseconds.
 *
 * First, the elapsed time in milliseconds is computed by subtracting createdAtUnix from currentTimeUnix.
 * Then, the elapsed time is converted into seconds, minutes, hours and days by successive division.
 *
 * The function then returns a string that represents the time elapsed in a user-friendly way. If the elapsed
 * time is exactly one day/hour/minute, it will return the time with a singular unit. If it is more than one
 * day/hour/minute, it will use a plural unit. If the elapsed time is less than a minute, it simply returns "just now".
 *
 * @param currentTimeUnix The current Unix time in milliseconds.
 * @param createdAtUnix The Unix time at which an event was created, in milliseconds.
 * @return A string representing the time elapsed between the createdAtUnix and the currentTimeUnix in
 *         a user-friendly way.
 */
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
