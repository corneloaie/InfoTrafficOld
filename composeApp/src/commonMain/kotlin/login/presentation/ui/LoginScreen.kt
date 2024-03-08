package login.presentation.ui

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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import app.domain.AppRoutes
import app.presentation.AppIntent
import app.presentation.model.SnackbarUiModel
import core.presentation.theme.InfoTrafficTheme
import core.presentation.theme.montserratFontFamily
import core.presentation.util.FillSpaceWithMinSize
import login.presentation.LoginEffect
import login.presentation.LoginIntent
import login.presentation.LoginViewModel
import moe.tlaster.precompose.flow.collectAsStateWithLifecycle
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.stringResource
import infotraffic.composeapp.generated.resources.*
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.login_subtitle
import infotraffic.composeapp.generated.resources.login_title
import infotraffic.composeapp.generated.resources.login_username_hint

@Composable
fun LoginScreen(loginViewModel: LoginViewModel, onAcceptIntent: (AppIntent) -> Unit) {

    LaunchedEffect(loginViewModel) {
        loginViewModel.effect.collect {
            when (it) {
                is LoginEffect.LoginSuccess -> {
                    onAcceptIntent(AppIntent.NavigateToScreen(AppRoutes.Feed))
                }

                is LoginEffect.LoginError -> {
                    onAcceptIntent(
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

    val state by loginViewModel.uiState.collectAsStateWithLifecycle()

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
            onIntent = loginViewModel::acceptIntent
        )

        Spacer(modifier = Modifier.height(InfoTrafficTheme.dimensions.size04))

        AccountControls(onIntent = loginViewModel::acceptIntent)

        FillSpaceWithMinSize(InfoTrafficTheme.dimensions.size10)

        LoginButton(
            onIntent = loginViewModel::acceptIntent,
            username = state.username,
            password = state.password,
        )

        Spacer(modifier = Modifier.height(InfoTrafficTheme.dimensions.size04))
    }

    if (state.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            CircularProgressIndicator(
                modifier = Modifier
                    .padding(top = InfoTrafficTheme.dimensions.size06)
                    .width(InfoTrafficTheme.dimensions.size08)
            )
        }
    }
}

@OptIn(ExperimentalResourceApi::class)
@Composable
fun Header(modifier: Modifier = Modifier) {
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


@OptIn(ExperimentalResourceApi::class)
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
        verticalArrangement = Arrangement.spacedBy(InfoTrafficTheme.dimensions.size05)
    ) {
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = username,
            onValueChange = { onIntent(LoginIntent.UsernameChanged(it)) },
            placeholder = { Text(text = stringResource(Res.string.login_username_hint)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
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
            isError = isError
        )
    }

}

@OptIn(ExperimentalResourceApi::class)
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

@OptIn(ExperimentalResourceApi::class)
@Composable
fun LoginButton(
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
