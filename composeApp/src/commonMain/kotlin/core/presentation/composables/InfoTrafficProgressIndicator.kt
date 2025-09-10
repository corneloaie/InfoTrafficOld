package core.presentation.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/**
 * A Composable function that displays a circular progress indicator at the top center of the screen.
 * This is typically used to indicate that a task is in progress.
 */
@Composable
fun InfoTrafficProgressIndicator() {
    // A Box is a layout composable that stacks its children on top of each other.
    Box(
        modifier = Modifier.fillMaxSize().background(color = MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        // CircularProgressIndicator is a material design circular progress indicator.
        CircularProgressIndicator()
    }
}
