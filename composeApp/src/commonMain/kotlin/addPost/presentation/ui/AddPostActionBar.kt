package addPost.presentation.ui

import addPost.presentation.AddPostIntent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.InsertPhoto
import androidx.compose.material.icons.outlined.PhotoCamera
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.outlined.VideoLibrary
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.focus.FocusRequester
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun AddPostActionBar(
    modifier: Modifier = Modifier,
    onAcceptIntent: (AddPostIntent) -> Unit,
    focusManager: FocusManager,
    focusRequester: FocusRequester,
) {
    val scope = rememberCoroutineScope()

    Row(
        modifier = modifier.background(color = MaterialTheme.colorScheme.surfaceVariant)
            .fillMaxWidth()
    ) {
        IconButton(
            onClick = {
                focusManager.clearFocus()
                focusRequester.freeFocus()
                scope.launch {
                    delay(250)
                    onAcceptIntent(AddPostIntent.AccessGallery)
                }
            }
        ) {
            //TODO add content description
            Icon(imageVector = Icons.Outlined.InsertPhoto, contentDescription = null)
        }

        IconButton(
            onClick = {
                focusManager.clearFocus()
                focusRequester.freeFocus()
                scope.launch {
                    delay(250)
                    onAcceptIntent(AddPostIntent.AccessCamera)
                }
            }
        ) {
            //TODO add content description
            Icon(imageVector = Icons.Outlined.PhotoCamera, contentDescription = null)
        }
    }
}
