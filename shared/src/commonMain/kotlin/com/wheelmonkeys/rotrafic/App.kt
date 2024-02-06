package com.wheelmonkeys.rotrafic

import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import cafe.adriel.voyager.navigator.CurrentScreen
import cafe.adriel.voyager.navigator.Navigator
import com.wheelmonkeys.rotrafic.auth.presentation.ui.LoginScreen
import com.wheelmonkeys.rotrafic.core.presentation.theme.RoTraficTheme


@Composable
fun App() {
    RoTraficTheme {
        Surface {
            Navigator(LoginScreen()) { _ ->
                CurrentScreen()
            }
        }
    }
}
