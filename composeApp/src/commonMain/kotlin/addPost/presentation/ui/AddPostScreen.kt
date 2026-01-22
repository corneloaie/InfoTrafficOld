package addPost.presentation.ui

import addPost.presentation.AddPostViewModel
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.platform.LocalFocusManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.presentation.AppIntent
import core.presentation.composables.InfoTrafficProgressIndicator
import core.presentation.theme.InfoTrafficTheme
import kotlinx.coroutines.delay

@Composable
fun AddPostScreen(
    addPostViewModel: AddPostViewModel,
    onAcceptIntent: (AppIntent) -> Unit
) {

    val state by addPostViewModel.uiState.collectAsStateWithLifecycle()
    val titleFocusRequester = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current


    AddPostEffectComposable(addPostViewModel = addPostViewModel, onAcceptIntent = onAcceptIntent)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            AddPostActionBar(
                modifier = Modifier.imePadding(),
                onAcceptIntent = addPostViewModel::acceptIntent,
                focusManager = focusManager,
            )
        }
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().imePadding()
                .padding(bottom = InfoTrafficTheme.dimensions.size07),
            verticalArrangement = Arrangement.Top,
            reverseLayout = true,
        ) {
            item(key = "body") {
                AddPostBody(
                    state = state,
                    onAcceptIntent = addPostViewModel::acceptIntent,
                    modifier = Modifier.padding(end = InfoTrafficTheme.dimensions.size03),
                )
            }

            item(key = "picture") {
                AddPostPicture(state = state, modifier = Modifier.fillMaxWidth())
            }

            item(key = "title") {
                AddPostTitle(
                    state = state,
                    focusRequester = titleFocusRequester,
                    onAcceptIntent = addPostViewModel::acceptIntent,
                    modifier = Modifier.padding(end = InfoTrafficTheme.dimensions.size03)
                )
            }

            item(key = "topbar") {
                AddPostTopBar(
                    state = state,
                    onAcceptIntent = addPostViewModel::acceptIntent,
                    onAcceptAppIntent = onAcceptIntent,
                    modifier = Modifier.padding(
                        start = InfoTrafficTheme.dimensions.size01,
                        top = InfoTrafficTheme.dimensions.size04,
                        end = InfoTrafficTheme.dimensions.size03
                    )
                )
            }
        }
    }

    LaunchedEffect(Unit) {
        delay(250)
        titleFocusRequester.requestFocus()
    }

    if (state.isLoading) {
        InfoTrafficProgressIndicator()
    }
}
