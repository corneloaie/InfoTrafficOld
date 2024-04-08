package addPost.presentation.ui

import addPost.presentation.AddPostIntent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.PhotoCamera
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.outlined.VideoLibrary
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.focus.FocusRequester

@Composable
fun AddPostActionBar(
    modifier: Modifier = Modifier,
    onAcceptIntent: (AddPostIntent) -> Unit,
    focusManager: FocusManager,
    focusRequester: FocusRequester,
) {
    Row(
        modifier = modifier.background(color = MaterialTheme.colorScheme.surfaceVariant)
            .fillMaxWidth()
    ) {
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
