package addPost.data.di

import addPost.data.AddPostRepositoryImpl
import addPost.data.AddPostServiceImpl
import addPost.domain.AddPostRepository
import addPost.domain.AddPostService
import addPost.presentation.AddPostState
import addPost.presentation.AddPostViewModel
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

/**
 * This is the Koin module for the AddPost feature. It contains definitions for the dependencies related to "adding a post"
 * within the application, including:
 * - The `AddPostRepository`: Implemented by `AddPostRepositoryImpl`, this is the data access object responsible for handling
 * the database operations associated with adding a post.
 * - The `AddPostService`: Implemented by `AddPostServiceImpl`, it handles the business logic associated with adding a post.
 * - The `AddPostViewModel`, which is responsible for interaction between the above layers and the UI.
 * - The `AddPostState`, which represents a state holder for the AddPost feature, encompassing the different states the UI
 * can be in while adding a post. It's freshly constructed for each new instance.
 */
val addPostModule = module {
    factoryOf(::AddPostRepositoryImpl) { bind<AddPostRepository>() }
    factoryOf(::AddPostServiceImpl) { bind<AddPostService>() }
    viewModelOf(::AddPostViewModel)
    factory { AddPostState() }
}
