package app.presentation.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import app.presentation.AppIntent
import app.presentation.AppViewModel
import app.presentation.model.actionItems
import core.presentation.theme.InfoTrafficTheme
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBottomActionSheet(appViewModel: AppViewModel) {
    val sheetState = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope()

    ModalBottomSheet(
        onDismissRequest = {
            appViewModel.acceptIntent(AppIntent.ShowBottomActionSheet(false))
        },
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier.padding(
                horizontal = InfoTrafficTheme.dimensions.size04,
            )
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "What do you see?",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,

                    )
                Spacer(Modifier.weight(1.0f))
                IconButton(onClick = {
                    scope.launch {
                        sheetState.hide()
                    }.invokeOnCompletion {
                        appViewModel.acceptIntent(AppIntent.ShowBottomActionSheet(false))
                    }
                }) {
                    Icon(
                        imageVector = Icons.Rounded.Clear,
                        contentDescription = "Add content description",
                        modifier = Modifier.size(InfoTrafficTheme.dimensions.size06)
                    )
                }
            }

            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                contentPadding = PaddingValues(InfoTrafficTheme.dimensions.size04),
                verticalArrangement = Arrangement.spacedBy(InfoTrafficTheme.dimensions.size06)

            ) {
                items(actionItems) { actionItem ->
                    Column(
                        modifier = Modifier.clickable {
                            appViewModel.acceptIntent(
                                AppIntent.NavigationFromActionSheet(
                                    actionItem.action
                                )
                            )
                        },
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier.clip(CircleShape)
                                .background(color = MaterialTheme.colorScheme.surfaceVariant)
                                .padding(InfoTrafficTheme.dimensions.size04)
                        ) {
                            Image(
                                modifier = Modifier.size(InfoTrafficTheme.dimensions.size08),
                                painter = painterResource(actionItem.icon),
                                contentDescription = stringResource(actionItem.title)
                            )
                        }
                        Text(text = stringResource(actionItem.title), textAlign = TextAlign.Center)
                    }
                }
            }
        }
    }
}
