package core.resources.di

import core.resources.ResourcesService
import core.resources.ResourcesServiceImpl
import org.koin.core.module.Module
import org.koin.dsl.module

internal actual val resourcesPlatformModule: Module = module {
    factory<ResourcesService> { ResourcesServiceImpl(get()) }
}