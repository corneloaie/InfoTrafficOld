package com.wheelmonkeys.rotrafic

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import com.wheelmonkeys.rotrafic.auth.presentation.LoginScreen
import com.wheelmonkeys.rotrafic.core.presentation.theme.RoTraficTheme


@Composable
fun App() {
    RoTraficTheme {
        Scaffold{
            LoginScreen()
        }
    }
}
