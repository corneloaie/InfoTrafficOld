package com.wheelmonkeys.rotrafic.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.wheelmonkeys.rotrafic.app.presentation.ui.App
import com.wheelmonkeys.rotrafic.core.presentation.theme.RoTraficTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            App()
        }
    }
}

@Preview
@Composable
fun DefaultPreview() {
    RoTraficTheme {
        App()
    }
}
