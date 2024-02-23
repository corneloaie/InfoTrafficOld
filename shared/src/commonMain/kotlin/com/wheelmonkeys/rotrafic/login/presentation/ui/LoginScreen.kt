package com.wheelmonkeys.rotrafic.login.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.getNavigatorScreenModel
import cafe.adriel.voyager.koin.getScreenModel
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.wheelmonkeys.rotrafic.app.presentation.AppIntent.NavigateToScreen
import com.wheelmonkeys.rotrafic.app.presentation.AppIntent.ShowSnackbar
import com.wheelmonkeys.rotrafic.app.presentation.AppScreenModel
import com.wheelmonkeys.rotrafic.app.presentation.model.SnackbarUiModel
import com.wheelmonkeys.rotrafic.core.presentation.theme.RoTraficTheme
import com.wheelmonkeys.rotrafic.core.presentation.util.FillSpaceWithMinSize
import com.wheelmonkeys.rotrafic.login.data.LoginStrings
import com.wheelmonkeys.rotrafic.login.presentation.LoginEffect
import com.wheelmonkeys.rotrafic.login.presentation.LoginIntent
import com.wheelmonkeys.rotrafic.login.presentation.LoginScreenModel
import com.wheelmonkeys.rotrafic.main.presentation.MainScreen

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
                        appScreenModel.acceptIntent(NavigateToScreen(MainScreen))
                    }

                    is LoginEffect.LoginError -> {
                        appScreenModel.acceptIntent(
                            ShowSnackbar(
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
            isError = state.isError,
            onIntent = loginScreenModel::acceptIntent
        )

        Spacer(modifier = Modifier.height(RoTraficTheme.dimensions.size04))

        AccountControls(onIntent = loginScreenModel::acceptIntent)

        FillSpaceWithMinSize(RoTraficTheme.dimensions.size10)

        LoginButton(
            onIntent = loginScreenModel::acceptIntent,
            username = state.username,
            password = state.password,
        )

        Spacer(modifier = Modifier.height(RoTraficTheme.dimensions.size04))
    }

    if (state.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            CircularProgressIndicator(
                modifier = Modifier
                    .padding(top = RoTraficTheme.dimensions.size06)
                    .width(RoTraficTheme.dimensions.size08)
            )
        }
    }
}

@Composable
fun Header(modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(
            text = LoginStrings.LOGIN_TITLE.localize(),
            style = RoTraficTheme.typography.header1,
        )

        Spacer(modifier = Modifier.height(RoTraficTheme.dimensions.size05))

        Text(
            text = LoginStrings.LOGIN_SUBTITLE.localize(),
            style = RoTraficTheme.typography.header2,

            )
    }
}


@Composable
fun Credentials(
    modifier: Modifier = Modifier,
    username: String,
    password: String,
    isError: Boolean,
    onIntent: (LoginIntent) -> Unit,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(RoTraficTheme.dimensions.size05)
    ) {
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = username,
            onValueChange = { onIntent(LoginIntent.UsernameChanged(it)) },
            placeholder = { Text(text = LoginStrings.LOGIN_USERNAME_HINT.localize()) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            label = { Text(text = LoginStrings.LOGIN_USERNAME_HINT.localize()) },
            singleLine = true,
            isError = isError

        )
        var passwordVisible by rememberSaveable { mutableStateOf(false) }

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = password,
            onValueChange = { onIntent(LoginIntent.PasswordChanged(it)) },
            label = { Text(text = LoginStrings.LOGIN_PASSWORD_HINT.localize()) },
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                val image = if (passwordVisible)
                    Icons.Filled.Visibility
                else Icons.Filled.VisibilityOff

                val description =
                    if (passwordVisible) LoginStrings.LOGIN_HIDE_PASSWORD.localize() else LoginStrings.LOGIN_SHOW_PASSWORD.localize()

                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(imageVector = image, description)
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            singleLine = true,
            isError = isError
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
                text = LoginStrings.LOGIN_NO_ACCOUNT.localize(),
            )
        }
        TextButton(
            onClick = { onIntent(LoginIntent.Register) },
        ) {
            Text(
                text = LoginStrings.LOGIN_REGISTER.localize(),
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
            text = LoginStrings.LOGIN_BUTTON_SIGN_IN.localize(),
            style = RoTraficTheme.typography.button2,
        )
    }
}
