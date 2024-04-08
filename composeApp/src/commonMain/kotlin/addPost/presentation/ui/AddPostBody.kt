package addPost.presentation.ui

import addPost.presentation.AddPostIntent
import addPost.presentation.AddPostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.add_post_body_hint
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalResourceApi::class)
@Composable
fun AddPostBody(
    state: AddPostState,
    onAcceptIntent: (AddPostIntent) -> Unit,
    modifier: Modifier = Modifier,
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
