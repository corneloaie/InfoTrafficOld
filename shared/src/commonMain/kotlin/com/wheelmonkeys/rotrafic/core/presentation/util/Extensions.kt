package com.wheelmonkeys.rotrafic.core.presentation.util

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp

@Composable
fun ColumnScope.FillSpaceWithMinSize(size: Dp) {
    Spacer(Modifier.weight(1.0f))
    Spacer(Modifier.height(size))
}

@Composable
fun RowScope.FillSpaceWithMinSize(size: Dp) {
    Spacer(Modifier.weight(1.0f))
    Spacer(Modifier.width(size))
}
