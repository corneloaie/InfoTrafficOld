package addPost.presentation.ui

import addPost.presentation.AddPostIntent
import addPost.presentation.AddPostViewModel
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import app.presentation.AppIntent
import kotlinx.coroutines.delay
import moe.tlaster.precompose.flow.collectAsStateWithLifecycle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddPostScreen(
    addPostViewModel: AddPostViewModel,
    onAcceptIntent: (AppIntent) -> Unit
) {

    val state by addPostViewModel.uiState.collectAsStateWithLifecycle()
    val focusRequester = remember { FocusRequester() }

    Column(
        modifier = Modifier.fillMaxSize(),
    ) {
        LazyColumn(
            Modifier.weight(1f)
        ) {
            item {
                TextField(
                    value = state.title,
                    onValueChange = { addPostViewModel.acceptIntent(AddPostIntent.TitleChanged(it)) },
                    modifier = Modifier.focusRequester(focusRequester),
                    textStyle = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    placeholder = {
                        Text(text = "Title", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                    )
                )
                TextField(
                    value = state.body,
                    onValueChange = { addPostViewModel.acceptIntent(AddPostIntent.BodyChanged(it)) },
                    placeholder = { Text(text = "body text(optional)") },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                    )
                )
            }
        }
        Button(
            onClick = {
                onAcceptIntent(AppIntent.ShowAddEventBottomSheet(false))
            },
            modifier = Modifier.imePadding()
        ) {
            Text(text = "123")
        }

        LaunchedEffect(Unit) {
            delay(100)
//            focusRequester.requestFocus()
        }
    }
}
