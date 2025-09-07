package addPost.presentation.ui

import addPost.presentation.AddPostIntent
import addPost.presentation.AddPostState
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import app.presentation.AppIntent
import core.presentation.theme.InfoTrafficTheme
import core.presentation.util.FillSpaceWithMinSize
import infotraffic.composeapp.generated.resources.Res
import infotraffic.composeapp.generated.resources.add_post_button
import infotraffic.composeapp.generated.resources.add_post_exit_screen_icon
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalResourceApi::class)
@Composable
fun AddPostTopBar(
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
                onAcceptIntent(AddPostIntent.SendPost(title = state.title, body = state.body, pictureUri = state.pictureUri))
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
