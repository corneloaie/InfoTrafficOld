package feed.presentation.ui

import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import core.presentation.theme.InfoTrafficTheme
import feed.domain.model.Post

@Composable
internal fun PostItemHeader(post: Post, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.Top,
    ) {
        post.name?.let {
            Text(
                modifier = Modifier.weight(1f),
                text = it,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Medium,
            )
        }

        Spacer(modifier = Modifier.width(InfoTrafficTheme.dimensions.size03))

        post.createAtDisplay?.let {
            Text(
                modifier = Modifier.padding(top = InfoTrafficTheme.dimensions.size02),
                text = it,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 1,
            )
        }
    }
}
