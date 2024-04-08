package core.presentation.composables

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import core.presentation.theme.InfoTrafficTheme

/**
 * A Composable function that displays a circular progress indicator at the top center of the screen.
 * This is typically used to indicate that a task is in progress.
 */
@Composable
fun InfoTrafficProgressIndicator() {
    // A Box is a layout composable that stacks its children on top of each other.
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        // CircularProgressIndicator is a material design circular progress indicator.
        CircularProgressIndicator(
            // The modifier is used to adjust the layout and appearance of this composable.
            modifier = Modifier
                // Add padding to the top of the CircularProgressIndicator.
                .padding(top = InfoTrafficTheme.dimensions.size06)
                // Set the width of the CircularProgressIndicator.
                .width(InfoTrafficTheme.dimensions.size06)
        )
    }
}
