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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.getNavigatorScreenModel
import cafe.adriel.voyager.koin.getScreenModel
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.wheelmonkeys.rotrafic.app.presentation.AppIntent
import com.wheelmonkeys.rotrafic.app.presentation.AppScreenModel
import com.wheelmonkeys.rotrafic.app.presentation.model.SnackbarUiModel
import com.wheelmonkeys.rotrafic.auth.data.AuthStrings
import com.wheelmonkeys.rotrafic.auth.presentation.LoginEffect
import com.wheelmonkeys.rotrafic.auth.presentation.LoginIntent
import com.wheelmonkeys.rotrafic.auth.presentation.LoginScreenModel
import com.wheelmonkeys.rotrafic.core.presentation.theme.RoTraficTheme
import com.wheelmonkeys.rotrafic.core.presentation.util.FillSpaceWithMinSize
import com.wheelmonkeys.rotrafic.feed.FeedScreen

object LoginScreen : Screen {
    @Composable
    override fun Content() {

        val loginScreenModel = getScreenModel<LoginScreenModel>()
        val navigator = LocalNavigator.currentOrThrow
        val appScreenModel = navigator.getNavigatorScreenModel<AppScreenModel>()


        LaunchedEffect(loginScreenModel) {
            loginScreenModel.init()
        }

        LaunchedEffect(loginScreenModel) {
            loginScreenModel.effect.collect {
                when (it) {
                    is LoginEffect.LoginSuccess -> {
                        appScreenModel.acceptIntent(AppIntent.NavigateToScreen(FeedScreen))
                    }

                    is LoginEffect.LoginError -> {
                        appScreenModel.acceptIntent(
                            AppIntent.ShowSnackbar(
                                SnackbarUiModel(
                                    message = it.message,
                                )
                            )
                        )
                    }
                }
            }
        }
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

        Credentials(
            username = state.username,
            password = state.password,
            onIntent = loginScreenModel::acceptIntent
        )

        Spacer(modifier = Modifier.height(RoTraficTheme.dimensions.size04))

        AccountControls(onIntent = loginScreenModel::acceptIntent)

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
fun Credentials(
    modifier: Modifier = Modifier,
    username: String,
    password: String,
    onIntent: (LoginIntent) -> Unit
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(RoTraficTheme.dimensions.size05)
    ) {
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = username,
            onValueChange = { onIntent(LoginIntent.UsernameChanged(it)) },
            placeholder = { Text(text = AuthStrings.LOGIN_USERNAME_HINT.localize()) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            label = { Text(text = AuthStrings.LOGIN_USERNAME_HINT.localize()) }

        )
        var passwordVisible by rememberSaveable { mutableStateOf(false) }

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = password,
            onValueChange = { onIntent(LoginIntent.PasswordChanged(it)) },
            label = { Text(text = AuthStrings.LOGIN_PASSWORD_HINT.localize()) },
            isError = false,
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                val image = if (passwordVisible)
                    Icons.Filled.Visibility
                else Icons.Filled.VisibilityOff

                val description =
                    if (passwordVisible) AuthStrings.LOGIN_HIDE_PASSWORD.localize() else AuthStrings.LOGIN_SHOW_PASSWORD.localize()

                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(imageVector = image, description)
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
        )
    }

}

@Composable
fun AccountControls(modifier: Modifier = Modifier, onIntent: (LoginIntent) -> Unit) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        TextButton(
            onClick = { onIntent(LoginIntent.ForgotPassword) },
        ) {
            Text(
                text = AuthStrings.LOGIN_NO_ACCOUNT.localize(),
            )
        }
        TextButton(
            onClick = { onIntent(LoginIntent.Register) },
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
