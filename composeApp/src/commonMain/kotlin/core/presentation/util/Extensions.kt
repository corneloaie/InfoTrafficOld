package core.presentation.util

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp

/**
 * This `FillSpaceWithMinSize` is a composable function designed for `ColumnScope` instances. It helps to fill any remaining space in the column
 * with a minimum specified height (size).
 *
 * @param size A `Dp` unit that specifies the minimum height of the space.
 *
 * The function places two `Spacers` in the column:
 * - The first `Spacer` is added with a `weight(1.0f)` Modifier to ensure it fills up the remaining available space in the column.
 * - The second `Spacer` is added with a specified minimum height `size`.
 *
 * Please note: This function should be called within a parent scope that is decorated with the @Composable annotation.
 */
@Composable
fun ColumnScope.FillSpaceWithMinSize(size: Dp) {
    Spacer(Modifier.weight(1.0f))
    Spacer(Modifier.height(size))
}

/**
 * A composable function `FillSpaceWithMinSize` designed for `RowScope` instances. Helps to fill the remaining space in the row
 * with a minimum specified size for the width.
 *
 * @param size A `Dp` unit which specifies the minimum width of the space.
 *
 * This function essentially places two `Spacers` in the row:
 * The first `Spacer` is added with `weight(1.0f)` to ensure it fills up the remaining available space.
 * The second `Spacer` is added with a specified minimum width `size`.
 *
 * Note: This function must be called within @Composable annotated or suspending functions.
 */
@Composable
fun RowScope.FillSpaceWithMinSize(size: Dp) {
    Spacer(Modifier.weight(1.0f))
    Spacer(Modifier.width(size))
}
