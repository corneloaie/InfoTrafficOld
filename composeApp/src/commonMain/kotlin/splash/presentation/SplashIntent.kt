package splash.presentation

sealed interface SplashIntent {
    data object DecideNavigation : SplashIntent
}