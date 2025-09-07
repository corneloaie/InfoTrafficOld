package addPost.presentation.ui

import addPost.presentation.AddPostIntent
import addPost.presentation.AddPostState
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.add_post_body_hint
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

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

@Preview(showBackground = true)
@Composable
private fun AddPostBodyEmptyPreview() {
    MaterialTheme {
        AddPostBody(
            state = AddPostState(
                body = ""
            ),
            onAcceptIntent = {},
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AddPostBodyWithTextPreview() {
    MaterialTheme {
        AddPostBody(
            state = AddPostState(
                body = "This is a sample body text for the post. It can be multiple lines and show how the text field behaves with longer content."
            ),
            onAcceptIntent = {},
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
    }
}