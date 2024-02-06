package com.wheelmonkeys.rotrafic.auth.presentation.ui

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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.getScreenModel
import com.wheelmonkeys.rotrafic.auth.data.AuthStrings
import com.wheelmonkeys.rotrafic.auth.presentation.LoginIntent
import com.wheelmonkeys.rotrafic.auth.presentation.LoginScreenModel
import com.wheelmonkeys.rotrafic.core.presentation.theme.RoTraficTheme
import com.wheelmonkeys.rotrafic.core.presentation.util.FillSpaceWithMinSize

class LoginScreen : Screen {
    @Composable
    override fun Content() {
        val loginScreenModel = getScreenModel<LoginScreenModel>()
        _LoginScreen(loginScreenModel = loginScreenModel)
    }
}

@Composable
private fun _LoginScreen(loginScreenModel: LoginScreenModel) {

    val state by loginScreenModel.state.collectAsState()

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

        LoginButton(
            onIntent = loginScreenModel::acceptIntent,
            username = state.username,
            password = state.password
        )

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
            value = "",
            onValueChange = {},
            placeholder = { Text(text = AuthStrings.LOGIN_USERNAME_HINT.localize()) }
        )
        OutlinedTextField(
            modifier = modifier.fillMaxWidth(),
            value = AuthStrings.LOGIN_PASSWORD_HINT.localize(),
            onValueChange = {},
            placeholder = { Text(text = AuthStrings.LOGIN_PASSWORD_HINT.localize()) },
            isError = false,
            supportingText = { Text(text = AuthStrings.LOGIN_PASSWORD_HINT.localize()) },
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
fun LoginButton(
    modifier: Modifier = Modifier,
    username: String,
    password: String,
    onIntent: (LoginIntent) -> Unit
) {
    Button(
        modifier = modifier.fillMaxWidth()
            .height(RoTraficTheme.dimensions.size09),
        onClick = { onIntent(LoginIntent.Login(username = username, password = password)) },
        shape = RoTraficTheme.shapes.roundedCornerShape04,
    ) {
        Text(
            text = AuthStrings.LOGIN_BUTTON_SIGN_IN.localize(),
            style = RoTraficTheme.typography.button2,
        )
    }
}
