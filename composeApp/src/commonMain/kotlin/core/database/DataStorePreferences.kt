package core.database

import androidx.datastore.core.DataMigration
import androidx.datastore.core.DataStore
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import okio.Path.Companion.toPath
import org.koin.core.module.Module


/**
 * This is an expected declaration of a Koin module named `dataStorePathModule`.
 * An expected declaration represents an API contract of Kotlin multiplatform projects, which is common for all platforms.
 * Actual implementation of this declaration needs to be provided in platform-dependent code.
 * `dataStorePathModule` should be a module that provides necessary dependencies for the operation of a DataStore database.
 * This module can contain singletons, factory-produced instances, or any other types of Koin-managed dependencies that support the functioning of a DataStore.
 */
expect val dataStorePathModule: Module


/**
 * Constant `INFO_TRAFFIC_PREFERENCES` represents the raw preferences file name of the traffic controller in DataStore.
 * It carries the performance preferences to control the traffic load.
 */
internal const val INFO_TRAFFIC_PREFERENCES = "info_traffic_preferences.preferences_pb"

/**
 * This is an interface for DataStorePreferences.
 * It declares one function `provideDataStore`.
 *
 * The `provideDataStore` function is responsible for creating an instance of `DataStore` using `PreferenceDataStoreFactory` and provided parameters.
 * The return type of the `provideDataStore` function is `DataStore`.
 */
interface DataStorePreferences {
    fun provideDataStore(): DataStore<Preferences>
}

/**
 * `DataStorePreferencesImpl` is a class that implements the `DataStorePreferences` interface.
 * This class is responsible for providing an instance of `DataStore` which is specific for handling `Preferences`.
 * It takes three arguments in the constructor.
 * - `corruptionHandler`: A `ReplaceFileCorruptionHandler` optional object, which identifies and handles data corruption in the data store file.
 * - `migrations`: A list of `DataMigration` objects which are used to migrate data from older versions of the data store to its current version.
 * - `path`: A string representing path where the DataStore should be persisted. This path is converted to okio path before use.
 *
 * The chief function provided by this class is `provideDataStore()`, which creates a `DataStore` instance using the `PreferenceDataStoreFactory` and provided parameters.
 */

class DataStorePreferencesImpl(
    private val corruptionHandler: ReplaceFileCorruptionHandler<Preferences>? = null,
    private val migrations: List<DataMigration<Preferences>> = emptyList(),
    private val path: String
) : DataStorePreferences {
    override fun provideDataStore(): DataStore<Preferences> =
        PreferenceDataStoreFactory
            .createWithPath(
                corruptionHandler = corruptionHandler,
                migrations = migrations,
                produceFile = {
                    path.toPath()
                }
            )
}
