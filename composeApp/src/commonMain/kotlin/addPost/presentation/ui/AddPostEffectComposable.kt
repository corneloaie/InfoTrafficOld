package addPost.presentation.ui

import addPost.presentation.AddPostEffect
import addPost.presentation.AddPostViewModel
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import app.presentation.AppIntent
import app.presentation.model.SnackbarUiModel

/**
 * This is a Composable function named 'AddPostEffectComposable'. It launches an effect with 'addPostViewModel', which it collects
 * from and then checks if it is an 'AddPostEffect.Error'. If it is, it executes an 'onAcceptIntent' taking as input an
 * 'AppIntent.ShowSnackbar' with a 'SnackbarUiModel', which contains 'it.message' as a message.
 *
 * @param [addPostViewModel] An object of 'AddPostViewModel' class.
 * @param [onAcceptIntent] A function that takes in a type of 'AppIntent' and does not return anything.
 */
@Composable
fun AddPostEffectComposable(
    addPostViewModel: AddPostViewModel,
    onAcceptIntent: (AppIntent) -> Unit,
) {
    LaunchedEffect(addPostViewModel) {
        addPostViewModel.effect.collect {
            when (it) {
                is AddPostEffect.Error -> {
                    onAcceptIntent(
                        AppIntent.ShowSnackbar(
                            SnackbarUiModel(
                                message = it.message,
                            )
                        )
                    )
                }

                AddPostEffect.Success -> {
                    //TODO extract string
                    onAcceptIntent(
                        AppIntent.ShowSnackbar(
                            SnackbarUiModel(
                                message = "Added post successfully",
                            )
                        )
                    )

                    onAcceptIntent(
                        AppIntent.ShowAddEventBottomSheet(value = false)
                    )
                }
            }
        }
    }
}
