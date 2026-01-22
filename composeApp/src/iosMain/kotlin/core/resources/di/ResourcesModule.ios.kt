package core.resources.di

import core.resources.ResourcesService
import org.koin.core.module.Module
import org.koin.dsl.module

internal actual val resourcesPlatformModule: Module = module {
    single<ResourcesService>(createdAtStart = true) { ResourcesServicesImpl() }
}