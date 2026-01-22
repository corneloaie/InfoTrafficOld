package app.presentation.ui

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.navigation.NavHostController
import androidx.navigation.navOptions
import app.domain.Screen
import app.domain.bottomNavItems
import org.jetbrains.compose.resources.stringResource

/**
 * This is a composable `AppBottomBar` function which provides a bottom navigation bar.
 * The parameters 'currentRoute' and 'navigator' are required to manage the navigation items, and their state.
 *
 * @param currentRoute A `String` representing the current active route of the navigation bar. It's used to highlight
 *                     the currently active item on the bottom navigation bar.
 *
 * @param navController    The `Navigator` instance, allowing navigation to different routes by clicking on the bottom
 *                     navigation items. Each click triggers a call to navigate to the clicked item's route.
 *
 * The function contains a loop iterating through each `bottomNavItems` and creates a `NavigationBarItem` for each item.
 * Each navigation item has:
 * - An `icon` getting its visual representation from `rememberVectorPainter` with the item's third attribute providing
 *   the vector resource.
 * - A `label` displayed as a `Text` which is the item's second attribute.
 * - A `selected` status, which becomes true if the current route is equal to the item's first attribute.
 * - An `onClick` function, allowing to navigate to the item's route when it's clicked.
 */
@Composable
fun AppBottomBar(
    currentRoute: Screen,
    navController: NavHostController
) {
    NavigationBar {
        bottomNavItems.forEach { navItem ->
            NavigationBarItem(
                icon = {
                    Icon(
                        painter = rememberVectorPainter(navItem.third),
                        contentDescription = stringResource(navItem.second)
                    )
                },
                label = { Text(stringResource(navItem.second)) },
                selected = currentRoute == navItem.first,
                onClick = {
                    navController.navigate(
                        route = navItem.first, navOptions {
                            popUpTo(Screen.Main) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    )
                }
            )
        }
    }
}
