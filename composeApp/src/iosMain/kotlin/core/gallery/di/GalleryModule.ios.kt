package core.gallery.di

import core.gallery.GalleryService
import core.gallery.GalleryServiceImpl
import org.koin.core.module.Module
import org.koin.dsl.module

internal actual val galleryPlatformModule: Module = module {
    single<GalleryService>(createdAtStart = true) { GalleryServiceImpl() }
}
