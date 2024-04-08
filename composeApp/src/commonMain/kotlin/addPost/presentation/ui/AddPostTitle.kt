package addPost.presentation.ui

import addPost.presentation.AddPostIntent
import addPost.presentation.AddPostState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.add_post_title_hint
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalResourceApi::class)
@Composable
fun AddPostTitle(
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
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
        singleLine = true,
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
