package com.wheelmonkeys.rotrafic.app.presentation.model

import androidx.compose.material3.SnackbarDuration

data class SnackbarUiModel(
    val message: String,
    val actionLabel: String? = null,
    val withDismissAction: Boolean = false,
    val duration: SnackbarDuration =
        if (actionLabel == null) SnackbarDuration.Short else SnackbarDuration.Indefinite,
    val onDismiss: () -> Unit = {},
    val onAction: () -> Unit = {}
)
