package com.wheelmonkeys.rotrafic.auth.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen
import com.wheelmonkeys.rotrafic.auth.data.AuthStrings
import com.wheelmonkeys.rotrafic.core.presentation.theme.RoTraficTheme
import com.wheelmonkeys.rotrafic.core.presentation.util.FillSpaceWithMinSize

class LoginScreen : Screen {
    @Composable
    override fun Content() {
        val loginViewModel = rememberScreenModel { LoginScreenModel() }
        _LoginScreen(loginScreenModel = loginViewModel)
    }
}
@Composable
private fun _LoginScreen(loginScreenModel: LoginScreenModel) {
    Column(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(RoTraficTheme.dimensions.size05)
    ) {
        Header()

        Spacer(modifier = Modifier.height(RoTraficTheme.dimensions.size10))

        Credentials()

        Spacer(modifier = Modifier.height(RoTraficTheme.dimensions.size04))

        AccountControls()

        FillSpaceWithMinSize(RoTraficTheme.dimensions.size10)

        LoginButton()

        Spacer(modifier = Modifier.height(RoTraficTheme.dimensions.size04))
    }
}

@Composable
fun Header(modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(
            text = AuthStrings.LOGIN_TITLE.localize(),
            style = RoTraficTheme.typography.header1,
        )

        Spacer(modifier = Modifier.height(RoTraficTheme.dimensions.size05))

        Text(
            text = AuthStrings.LOGIN_SUBTITLE.localize(),
            style = RoTraficTheme.typography.header2,

            )
    }
}


@Composable
fun Credentials(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(RoTraficTheme.dimensions.size05)
    ) {
        OutlinedTextField(
            modifier = modifier.fillMaxWidth(),
            value = AuthStrings.LOGIN_USERNAME_HINT.localize(),
            onValueChange = {},
        )
        OutlinedTextField(
            modifier = modifier.fillMaxWidth(),
            value = AuthStrings.LOGIN_PASSWORD_HINT.localize(),
            onValueChange = {},
        )
    }

}

@Composable
fun AccountControls(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        TextButton(
            onClick = {},
        ) {
            Text(
                text = AuthStrings.LOGIN_NO_ACCOUNT.localize(),
            )
        }
        TextButton(
            onClick = {},
        ) {
            Text(
                text = AuthStrings.LOGIN_REGISTER.localize(),
            )
        }
    }
}

@Composable
fun LoginButton(modifier: Modifier = Modifier) {
    Button(
        modifier = modifier.fillMaxWidth()
            .height(RoTraficTheme.dimensions.size09),
        onClick = {},
        shape = RoTraficTheme.shapes.roundedCornerShape04,
    ) {
        Text(
            text = AuthStrings.LOGIN_BUTTON_SIGN_IN.localize(),
            style = RoTraficTheme.typography.button2,
        )
    }
}
