package postDetails.data.di

import postDetails.presentation.PostDetailsState
import org.koin.core.module.Module
import org.koin.dsl.module
import postDetails.presentation.PostDetailsViewModel
import org.koin.core.module.dsl.viewModelOf

val postDetailsModule: Module = module {
    viewModelOf(::PostDetailsViewModel)
    factory { PostDetailsState() }
}
