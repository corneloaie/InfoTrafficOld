package addPost.presentation.ui

import addPost.presentation.AddPostIntent
import addPost.presentation.AddPostState
import addPost.presentation.AddPostViewModel
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.outlined.PhotoCamera
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.outlined.VideoLibrary
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import app.presentation.AppIntent
import core.presentation.theme.InfoTrafficTheme
import core.presentation.util.FillSpaceWithMinSize
import infotraffic.composeapp.generated.resources.*
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.add_post_body_hint
import infotraffic.composeapp.generated.resources.add_post_button
import infotraffic.composeapp.generated.resources.add_post_exit_screen_icon
import kotlinx.coroutines.delay
import moe.tlaster.precompose.flow.collectAsStateWithLifecycle
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.stringResource

@Composable
fun AddPostScreen(
    addPostViewModel: AddPostViewModel,
    onAcceptIntent: (AppIntent) -> Unit
) {

    val state by addPostViewModel.uiState.collectAsStateWithLifecycle()
    val focusRequester = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current

    AddPostEffectComposable(addPostViewModel = addPostViewModel, onAcceptIntent = onAcceptIntent)

    Column(
        modifier = Modifier.fillMaxSize(),
    ) {
        TopBar(
            state = state,
            onAcceptIntent = addPostViewModel::acceptIntent,
            onAcceptAppIntent = onAcceptIntent,
            modifier = Modifier.padding(
                start = InfoTrafficTheme.dimensions.size01,
                top = InfoTrafficTheme.dimensions.size04,
                end = InfoTrafficTheme.dimensions.size03
            )
        )
        Title(
            state = state,
            focusRequester = focusRequester,
            onAcceptIntent = addPostViewModel::acceptIntent,
            modifier = Modifier.padding(end = InfoTrafficTheme.dimensions.size03)
        )
        Body(
            state = state,
            onAcceptIntent = addPostViewModel::acceptIntent,
            modifier = Modifier.weight(1f).padding(end = InfoTrafficTheme.dimensions.size03)
        )
        ActionsBar(
            modifier = Modifier.imePadding(),
            onAcceptIntent = addPostViewModel::acceptIntent,
            focusManager = focusManager,
            focusRequester = focusRequester
        )
    }

    LaunchedEffect(Unit) {
        delay(100)
        focusRequester.requestFocus()
    }

    if (state.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            CircularProgressIndicator(
                modifier = Modifier
                    .padding(top = InfoTrafficTheme.dimensions.size06)
                    .width(InfoTrafficTheme.dimensions.size06)
            )
        }
    }
}

@Composable
private fun ActionsBar(
    modifier: Modifier = Modifier,
    onAcceptIntent: (AddPostIntent) -> Unit,
    focusManager: FocusManager,
    focusRequester: FocusRequester,
) {
    Row(modifier = modifier.background(color = MaterialTheme.colorScheme.surfaceVariant).fillMaxWidth()) {
        IconButton(
            onClick = {}
        ) {
            Icon(imageVector = Icons.Outlined.PhotoLibrary, contentDescription = null)
        }

        Spacer(modifier = Modifier)

        IconButton(
            onClick = {}
        ) {
            Icon(imageVector = Icons.Outlined.VideoLibrary, contentDescription = null)
        }

        IconButton(
            onClick = {
                focusManager.clearFocus()
                focusRequester.freeFocus()
                onAcceptIntent(AddPostIntent.AccessCamera)
            }
        ) {
            Icon(imageVector = Icons.Outlined.PhotoCamera, contentDescription = null)
        }
    }
}

@OptIn(ExperimentalResourceApi::class)
@Composable
private fun TopBar(
    state: AddPostState,
    onAcceptIntent: (AddPostIntent) -> Unit,
    onAcceptAppIntent: (AppIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = {
                onAcceptAppIntent(AppIntent.ShowAddEventBottomSheet(false))
            },
        ) {
            Icon(
                imageVector = Icons.Filled.Clear,
                contentDescription = stringResource(Res.string.add_post_exit_screen_icon),
                modifier = Modifier.size(InfoTrafficTheme.dimensions.size07)
            )
        }

        FillSpaceWithMinSize(InfoTrafficTheme.dimensions.size05)
        Button(
            onClick = {
                onAcceptIntent(AddPostIntent.SendPost(title = state.title, body = state.body))
            },
            enabled = state.isPostButtonEnabled
        ) {
            Text(
                text = stringResource(Res.string.add_post_button),
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@OptIn(ExperimentalResourceApi::class)
@Composable
private fun Body(
    state: AddPostState,
    onAcceptIntent: (AddPostIntent) -> Unit,
    modifier: Modifier = Modifier
) {
    TextField(
        modifier = modifier,
        value = state.body,
        onValueChange = { onAcceptIntent(AddPostIntent.BodyChanged(it)) },
        placeholder = { Text(text = stringResource(Res.string.add_post_body_hint)) },
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
        )
    )
}

@OptIn(ExperimentalResourceApi::class)
@Composable
private fun Title(
    state: AddPostState,
    focusRequester: FocusRequester,
    onAcceptIntent: (AddPostIntent) -> Unit,
    modifier: Modifier = Modifier
) {
    TextField(
        value = state.title,
        onValueChange = { onAcceptIntent(AddPostIntent.TitleChanged(it)) },
        modifier = modifier.focusRequester(focusRequester),
        textStyle = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
        placeholder = {
            Text(
                text = stringResource(Res.string.add_post_title_hint),
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleLarge
            )
        },
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
        )
    )
}
