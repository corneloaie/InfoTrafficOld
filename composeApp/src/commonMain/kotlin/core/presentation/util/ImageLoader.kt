package core.presentation.util

import coil3.ImageLoader
import coil3.PlatformContext
import coil3.memory.MemoryCache
import coil3.request.crossfade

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
        .memoryCache {
            MemoryCache.Builder()
                .maxSizePercent(context)
                .build()
        }
        // Enable crossfade, which will make the image fade in after it's loaded.
        .crossfade(true)
        .build()
