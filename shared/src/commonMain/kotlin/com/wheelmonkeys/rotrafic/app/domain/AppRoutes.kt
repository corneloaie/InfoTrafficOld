package com.wheelmonkeys.rotrafic.app.domain

import kotlinx.serialization.Serializable
import tech.annexflow.precompose.navigation.typesafe.Route

sealed interface AppRoutes : Route {
    @Serializable
    data object Login : AppRoutes

    @Serializable
    data object Feed : AppRoutes

    @Serializable
    data object Profile : AppRoutes

    @Serializable
    data object Notifications : AppRoutes

    @Serializable
    data object Chat : AppRoutes

    @Serializable
    data object Onboarding : AppRoutes
}