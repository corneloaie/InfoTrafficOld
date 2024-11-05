package app.presentation.model

import infotraffic.composeapp.generated.resources.*
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource

data class ActionItem(
    val icon: DrawableResource,
    val title: StringResource,
    val action: Action
)

enum class Action {
    POST,
    TRAFFIC_EVENT,
    REPORT_PARKING,
    REPORT_CAR_ISSUE,
    POLICE,
    CRASH
}

val actionItems = listOf(
    ActionItem(icon = Res.drawable.ic_post, title = Res.string.add_post_action, action = Action.POST),
    ActionItem(icon = Res.drawable.ic_crash, title = Res.string.add_crash_action, action = Action.CRASH),
    ActionItem(icon = Res.drawable.ic_traffic, title = Res.string.add_traffic_action, action = Action.TRAFFIC_EVENT),
    ActionItem(icon = Res.drawable.ic_police, title = Res.string.add_police_action, action = Action.POLICE),
    ActionItem(
        icon = Res.drawable.ic_car_issue,
        title = Res.string.add_car_issue_action,
        action = Action.REPORT_CAR_ISSUE
    ),
    ActionItem(
        icon = Res.drawable.ic_parking_car,
        title = Res.string.add_report_parking_action,
        action = Action.REPORT_PARKING
    )
)
