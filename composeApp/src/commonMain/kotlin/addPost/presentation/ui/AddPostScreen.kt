package addPost.presentation.ui

import addPost.presentation.AddPostIntent
import addPost.presentation.AddPostViewModel
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import app.presentation.AppIntent
import core.presentation.theme.InfoTrafficTheme
import core.presentation.util.FillSpaceWithMinSize
import moe.tlaster.precompose.flow.collectAsStateWithLifecycle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddPostScreen(addPostViewModel: AddPostViewModel, onAcceptIntent: (AppIntent) -> Unit) {

    val state by addPostViewModel.uiState.collectAsStateWithLifecycle()

    ModalBottomSheet(
        onDismissRequest = {
            onAcceptIntent(AppIntent.ShowAddEventBottomSheet(false))
        }
    ) {
        Column {
            TextField(
                value = state.title,
                onValueChange = { addPostViewModel.acceptIntent(AddPostIntent.TitleChanged(it)) },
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

            FillSpaceWithMinSize(size = InfoTrafficTheme.dimensions.size12)

        }
    }
}

