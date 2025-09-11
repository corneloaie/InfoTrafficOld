package app.presentation.ui

import addPost.data.di.provideAddPostScene
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import app.domain.Screen
import app.presentation.AppIntent
import app.presentation.AppViewModel
import core.database.USER_TOKEN
import core.presentation.theme.InfoTrafficTheme
import feed.data.di.provideFeedScene
import kotlinx.coroutines.launch
import login.data.di.provideLoginScene
import onboarding.data.di.provideOnboardingLocationScene
import onboarding.data.di.provideOnboardingPushNotificationsScene
import org.koin.compose.getKoin
import postDetails.data.di.providePostDetailsScene
import register.data.di.provideRegisterScene
import splash.data.di.provideSplashScene

/**
 * This Kotlin function 'AppNavHost' is a composable function that sets up the navigation host for a mobile application.
 * It configures the initial navigation stack, and applies navigation transitions to navigation actions.
 *
 * @param navController        The Navigator object drives navigation by keeping a back stack of Composables.
 * @param appViewModel     The AppViewModel dictates the behaviour of the application based on the user's interaction.
 */

@Composable
fun AppNavHost(
    navController: NavHostController,
    appViewModel: AppViewModel,
    paddingValues: PaddingValues,
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash,
        modifier = Modifier.padding(paddingValues)
            .consumeWindowInsets(paddingValues)
            .imePadding(),
    ) {
        provideSplashScene(onAcceptIntent = appViewModel::acceptIntent)
        provideLoginScene(onAcceptIntent = appViewModel::acceptIntent)
        provideRegisterScene(onAcceptIntent = appViewModel::acceptIntent)
        provideAddPostScene(onAcceptIntent = appViewModel::acceptIntent)
        providePostDetailsScene(onAcceptIntent = appViewModel::acceptIntent)
        navigation<Screen.Onboarding>(
            startDestination = Screen.OnboardingPushNotifications
        ) {
            provideOnboardingLocationScene(onAcceptIntent = appViewModel::acceptIntent)
            provideOnboardingPushNotificationsScene(onAcceptIntent = appViewModel::acceptIntent)
        }

        navigation<Screen.Main>(startDestination = Screen.Feed) {
            provideFeedScene(onAcceptIntent = appViewModel::acceptIntent)
            composable<Screen.Chat> {
                appViewModel.acceptIntent(
                    AppIntent.ShowBottomNavigationAndFloatingAb(
                        true
                    )
                )
                Text(Screen.Chat.toString())
            }
            composable<Screen.Profile> {
                appViewModel.acceptIntent(
                    AppIntent.ShowBottomNavigationAndFloatingAb(
                        true
                    )
                )
                val scope = rememberCoroutineScope()
                Box(modifier = Modifier.fillMaxSize()
                    .padding(InfoTrafficTheme.dimensions.size06)) {
                    Text(Screen.Profile.toString())

                    val dataStore = getKoin().get<DataStore<Preferences>>()
                    Button(
                        modifier = Modifier.fillMaxWidth()
                            .height(InfoTrafficTheme.dimensions.size09)
                            .align(Alignment.Center),
                        onClick = {
                            scope.launch {
                                dataStore.edit {
                                    it.remove(USER_TOKEN)
                                }
                            }
                            appViewModel.acceptIntent(
                                AppIntent.NavigateToScreen(
                                    Screen.Login,
                                    true
                                )
                            )
                        },
                        shape = MaterialTheme.shapes.large,
                    ) {
                        Text(
                            text = "Logout",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

            }
            composable<Screen.Notifications> {
                appViewModel.acceptIntent(
                    AppIntent.ShowBottomNavigationAndFloatingAb(
                        true
                    )
                )
                Text(Screen.Notifications.toString())
            }
        }

    }
}
