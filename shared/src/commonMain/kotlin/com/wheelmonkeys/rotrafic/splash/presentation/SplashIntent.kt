package com.wheelmonkeys.rotrafic.splash.presentation

sealed interface SplashIntent {
    data object DecideNavigation : SplashIntent
}