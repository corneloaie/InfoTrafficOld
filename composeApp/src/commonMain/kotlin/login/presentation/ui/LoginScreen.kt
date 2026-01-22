package login.presentation.ui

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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.presentation.AppIntent
import core.presentation.composables.InfoTrafficProgressIndicator
import core.presentation.theme.InfoTrafficTheme
import core.presentation.theme.montserratFontFamily
import core.presentation.util.FillSpaceWithMinSize
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.login_button_sign_in
import infotraffic.composeapp.generated.resources.login_hide_password
import infotraffic.composeapp.generated.resources.login_no_account
import infotraffic.composeapp.generated.resources.login_password_hint
import infotraffic.composeapp.generated.resources.login_register
import infotraffic.composeapp.generated.resources.login_show_password
import infotraffic.composeapp.generated.resources.login_subtitle
import infotraffic.composeapp.generated.resources.login_title
import infotraffic.composeapp.generated.resources.login_username_hint
import login.presentation.LoginIntent
import login.presentation.LoginState
import login.presentation.LoginViewModel
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun LoginScreenSetup(loginViewModel: LoginViewModel, onAcceptIntent: (AppIntent) -> Unit) {

    LoginEffectComposable(loginViewModel, onAcceptIntent)

    val state by loginViewModel.uiState.collectAsStateWithLifecycle()

    LoginScreen(state, loginViewModel::acceptIntent)
}

@Composable
private fun LoginScreen(
    state: LoginState,
    onIntent: (LoginIntent) -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(InfoTrafficTheme.dimensions.size05)
    ) {
        Header()

        Spacer(modifier = Modifier.height(InfoTrafficTheme.dimensions.size10))

        Credentials(
            username = state.username,
            password = state.password,
            isError = state.isError,
            onIntent = onIntent
        )

        Spacer(modifier = Modifier.height(InfoTrafficTheme.dimensions.size04))

        AccountControls(onIntent = onIntent)

        FillSpaceWithMinSize(InfoTrafficTheme.dimensions.size10)

        LoginButton(
            onIntent = onIntent,
            username = state.username,
            password = state.password,
        )

        Spacer(modifier = Modifier.height(InfoTrafficTheme.dimensions.size04))
    }

    if (state.isLoading) {
        InfoTrafficProgressIndicator()
    }
}

@Composable
private fun Header(modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(
            text = stringResource(Res.string.login_title),
            style = MaterialTheme.typography.headlineMedium,
            fontFamily = montserratFontFamily,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(InfoTrafficTheme.dimensions.size05))

        Text(
            text = stringResource(Res.string.login_subtitle),
            style = MaterialTheme.typography.headlineSmall,
            fontFamily = montserratFontFamily,
            fontWeight = FontWeight.Medium
        )
    }
}


@Composable
private fun Credentials(
    modifier: Modifier = Modifier,
    username: String,
    password: String,
    isError: Boolean,
    onIntent: (LoginIntent) -> Unit,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(InfoTrafficTheme.dimensions.size05)
    ) {
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = username,
            onValueChange = { onIntent(LoginIntent.UsernameChanged(it)) },
            placeholder = { Text(text = stringResource(Res.string.login_username_hint)) },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
            label = { Text(text = stringResource(Res.string.login_username_hint)) },
            singleLine = true,
            isError = isError

        )
        var passwordVisible by rememberSaveable { mutableStateOf(false) }

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = password,
            onValueChange = { onIntent(LoginIntent.PasswordChanged(it)) },
            label = { Text(text = stringResource(Res.string.login_password_hint)) },
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                val image = if (passwordVisible)
                    Icons.Filled.Visibility
                else Icons.Filled.VisibilityOff

                val description =
                    stringResource(if (passwordVisible) Res.string.login_hide_password else Res.string.login_show_password)

                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(imageVector = image, description)
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            singleLine = true,
            isError = isError,

        )
    }

}

@Composable
private fun AccountControls(modifier: Modifier = Modifier, onIntent: (LoginIntent) -> Unit) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        TextButton(
            onClick = { onIntent(LoginIntent.ForgotPassword) },
        ) {
            Text(
                text = stringResource(Res.string.login_no_account),
            )
        }
        TextButton(
            onClick = { onIntent(LoginIntent.Register) },
        ) {
            Text(
                text = stringResource(Res.string.login_register),
            )
        }
    }
}

@Composable
private fun LoginButton(
    modifier: Modifier = Modifier,
    username: String,
    password: String,
    onIntent: (LoginIntent) -> Unit
) {
    Button(
        modifier = modifier.fillMaxWidth()
            .height(InfoTrafficTheme.dimensions.size09),
        onClick = { onIntent(LoginIntent.Login(username = username, password = password)) },
        shape = MaterialTheme.shapes.large,
    ) {
        Text(
            text = stringResource(Res.string.login_button_sign_in),
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    InfoTrafficTheme {
        LoginScreen(
            state = LoginState(
                username = "",
                password = "",
                isLoading = false,
                isError = false
            ),
            onIntent = { }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenWithDataPreview() {
    InfoTrafficTheme {
        LoginScreen(
            state = LoginState(
                username = "user@example.com",
                password = "password123",
                isLoading = false,
                isError = false
            ),
            onIntent = { }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenErrorPreview() {
    InfoTrafficTheme {
        LoginScreen(
            state = LoginState(
                username = "user@example.com",
                password = "wrongpassword",
                isLoading = false,
                isError = true
            ),
            onIntent = { }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenLoadingPreview() {
    InfoTrafficTheme {
        LoginScreen(
            state = LoginState(
                username = "user@example.com",
                password = "password123",
                isLoading = true,
                isError = false
            ),
            onIntent = { }
        )
    }
}

