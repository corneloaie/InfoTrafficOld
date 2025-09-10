package register.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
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
import infotraffic.composeapp.generated.resources.register_button
import infotraffic.composeapp.generated.resources.register_hide_password
import infotraffic.composeapp.generated.resources.register_password_hint
import infotraffic.composeapp.generated.resources.register_repeat_password_hint
import infotraffic.composeapp.generated.resources.register_subtitle
import infotraffic.composeapp.generated.resources.register_title
import infotraffic.composeapp.generated.resources.register_username_hint
import infotraffic.composeapp.generated.resources.register_validate_button
import infotraffic.composeapp.generated.resources.register_validation_subtitle
import infotraffic.composeapp.generated.resources.register_validation_title
import org.jetbrains.compose.resources.stringResource
import register.presentation.RegisterIntent
import register.presentation.RegisterState
import register.presentation.RegisterViewModel

@Composable
fun RegisterScreenSetup(registerViewModel: RegisterViewModel, onAcceptIntent: (AppIntent) -> Unit) {

    RegisterEffectComposable(registerViewModel, onAcceptIntent)

    val state by registerViewModel.uiState.collectAsStateWithLifecycle()

    RegisterScreen(state, registerViewModel::acceptIntent)
}

@Composable
fun RegisterScreen(
    state: RegisterState,
    onIntent: (RegisterIntent) -> Unit = {}
) {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(color = MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(InfoTrafficTheme.dimensions.size05)
    ) {
        if (state.isRegisterSuccess) {
            ValidateRegistrationScreen(state, onIntent)
        } else {
            InitialRegistrationScreen(state, onIntent)
        }
    }

    if (state.isLoading) {
        InfoTrafficProgressIndicator()
    }
}

@Composable
fun ColumnScope.ValidateRegistrationScreen(
    state: RegisterState,
    onIntent: (RegisterIntent) -> Unit = {}
) {
    Header(
        title = stringResource(Res.string.register_validation_title),
        subtitle = stringResource(Res.string.register_validation_subtitle)
    )

    Spacer(modifier = Modifier.height(InfoTrafficTheme.dimensions.size10))

    Column(
        modifier = Modifier,
        verticalArrangement = Arrangement.spacedBy(InfoTrafficTheme.dimensions.size05)
    ) {
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = state.code,
            onValueChange = { onIntent(RegisterIntent.CodeChanged(it)) },
            placeholder = { Text(text = stringResource(Res.string.register_username_hint)) },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Done
            ),
            label = { Text(text = stringResource(Res.string.register_username_hint)) },
            singleLine = true,
        )
    }

    FillSpaceWithMinSize(InfoTrafficTheme.dimensions.size10)

    ValidateRegistrationButton(
        onIntent = onIntent,
        code = state.code
    )

    Spacer(modifier = Modifier.height(InfoTrafficTheme.dimensions.size04))
}

@Composable
fun ColumnScope.InitialRegistrationScreen(
    state: RegisterState,
    oIntent: (RegisterIntent) -> Unit = {}
) {
    Header(
        title = stringResource(Res.string.register_title),
        subtitle = stringResource(Res.string.register_subtitle)
    )

    Spacer(modifier = Modifier.height(InfoTrafficTheme.dimensions.size10))

    Credentials(
        email = state.email,
        password = state.password,
        repeatedPassword = state.repeatedPassword,
        isEmailError = state.isEmailError,
        isPasswordError = state.isPasswordError,
        isRepeatedPasswordError = state.isRepeatedPasswordError,
        emailErrorMessage = state.emailSupportingText,
        passwordErrorMessage = state.passwordSupportingText,
        repeatedPasswordErrorMessage = state.repeatedPasswordSupportingText,
        onIntent = oIntent
    )

    FillSpaceWithMinSize(InfoTrafficTheme.dimensions.size10)

    RegisterButton(
        onIntent = oIntent,
        email = state.email,
        password = state.password,
        repeatedPassword = state.repeatedPassword,
    )

    Spacer(modifier = Modifier.height(InfoTrafficTheme.dimensions.size04))
}

@Composable
private fun Header(modifier: Modifier = Modifier, title: String, subtitle: String) {
    Column(modifier = modifier) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            fontFamily = montserratFontFamily,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(InfoTrafficTheme.dimensions.size05))

        Text(
            text = subtitle,
            style = MaterialTheme.typography.headlineSmall,
            fontFamily = montserratFontFamily,
            fontWeight = FontWeight.Medium
        )
    }
}


@Composable
private fun Credentials(
    modifier: Modifier = Modifier,
    email: String,
    password: String,
    repeatedPassword: String,
    emailErrorMessage: String,
    passwordErrorMessage: String,
    repeatedPasswordErrorMessage: String,
    isRepeatedPasswordError: Boolean,
    isEmailError: Boolean,
    isPasswordError: Boolean,
    onIntent: (RegisterIntent) -> Unit,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(InfoTrafficTheme.dimensions.size05)
    ) {
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = email,
            onValueChange = { onIntent(RegisterIntent.EmailChanged(it)) },
            placeholder = { Text(text = stringResource(Res.string.register_username_hint)) },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
            label = { Text(text = stringResource(Res.string.register_username_hint)) },
            singleLine = true,
            isError = isEmailError,
            supportingText = if (isEmailError) {
                { Text(text = emailErrorMessage) }
            } else null


        )
        var passwordVisible by rememberSaveable { mutableStateOf(false) }

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = password,
            onValueChange = { onIntent(RegisterIntent.PasswordChanged(it)) },
            label = { Text(text = stringResource(Res.string.register_password_hint)) },
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                val image = if (passwordVisible)
                    Icons.Filled.Visibility
                else Icons.Filled.VisibilityOff

                val description =
                    stringResource(if (passwordVisible) Res.string.register_hide_password else Res.string.register_password_hint)

                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(imageVector = image, description)
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            singleLine = true,
            isError = isPasswordError,
            supportingText = if (isPasswordError) {
                { Text(text = passwordErrorMessage) }
            } else null
        )

        var repeatPasswordVisible by rememberSaveable { mutableStateOf(false) }

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = repeatedPassword,
            onValueChange = {
                onIntent(
                    RegisterIntent.RepeatedPasswordChanged(
                        repeatedPassword = it
                    )
                )
            },
            label = { Text(text = stringResource(Res.string.register_repeat_password_hint)) },
            visualTransformation = if (repeatPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                val image = if (repeatPasswordVisible)
                    Icons.Filled.Visibility
                else Icons.Filled.VisibilityOff

                val description =
                    stringResource(if (repeatPasswordVisible) Res.string.register_hide_password else Res.string.register_password_hint)

                IconButton(onClick = { repeatPasswordVisible = !repeatPasswordVisible }) {
                    Icon(imageVector = image, description)
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            singleLine = true,
            isError = isRepeatedPasswordError,
            supportingText = if (isRepeatedPasswordError) {
                { Text(text = repeatedPasswordErrorMessage) }
            } else null
        )
    }
}

@Composable
private fun ValidateRegistrationButton(
    modifier: Modifier = Modifier,
    code: String,
    onIntent: (RegisterIntent) -> Unit
) {
    Button(
        modifier = modifier.fillMaxWidth()
            .height(InfoTrafficTheme.dimensions.size09),
        onClick = {
            onIntent(
                RegisterIntent.ValidateRegistration(
                    code = code,
                )
            )
        },
        shape = MaterialTheme.shapes.large,
    ) {
        Text(
            text = stringResource(Res.string.register_validate_button),
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun RegisterButton(
    modifier: Modifier = Modifier,
    email: String,
    password: String,
    repeatedPassword: String,
    onIntent: (RegisterIntent) -> Unit
) {
    Button(
        modifier = modifier.fillMaxWidth()
            .height(InfoTrafficTheme.dimensions.size09),
        onClick = {
            onIntent(
                RegisterIntent.Register(
                    email = email,
                    password = password,
                    repeatedPassword = repeatedPassword
                )
            )
        },
        shape = MaterialTheme.shapes.large,
    ) {
        Text(
            text = stringResource(Res.string.register_button),
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold
        )
    }
}

