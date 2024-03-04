package splash.presentation

sealed interface SplashEffect {
    data object NavigateToLogin : SplashEffect
    data object NavigateToFeed : SplashEffect
}