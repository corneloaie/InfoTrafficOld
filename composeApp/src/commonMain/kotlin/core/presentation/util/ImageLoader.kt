package core.presentation.util

import coil3.ImageLoader
import coil3.PlatformContext
import coil3.disk.DiskCache
import coil3.memory.MemoryCache
import coil3.request.CachePolicy
import coil3.request.crossfade
import okio.FileSystem

/**
 * This function creates and returns an instance of ImageLoader.
 * ImageLoader is a component of the Coil library, which is used for image loading in Android.
 *
 * @param context The context of the platform where the images will be loaded.
 * @return An instance of ImageLoader with a custom memory cache and crossfade enabled.
 */
fun imageLoader(context: PlatformContext) =
    ImageLoader.Builder(context)
        // Set up a memory cache with a maximum size based on a percentage of the available memory.
        .memoryCachePolicy(CachePolicy.ENABLED)
        .memoryCache {
            MemoryCache.Builder()
                .maxSizePercent(context)
                .strongReferencesEnabled(true)
                .build()
        }
        .diskCache {
            DiskCache.Builder().directory(FileSystem.SYSTEM_TEMPORARY_DIRECTORY / "image_cache")
                .maxSizeBytes(512L * 1024 * 1024)
                .build()
        }
        // Enable crossfade, which will make the image fade in after it's loaded.
        .crossfade(true)
        .build()
