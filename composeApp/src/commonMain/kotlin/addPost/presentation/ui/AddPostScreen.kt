package addPost.presentation.ui

import addPost.presentation.AddPostViewModel
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import app.presentation.AppIntent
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
            Text("Add Event")
        }
    }
}

