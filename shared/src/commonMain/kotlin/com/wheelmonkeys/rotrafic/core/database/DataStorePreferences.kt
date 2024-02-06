package com.wheelmonkeys.rotrafic.core.database

import androidx.datastore.core.DataMigration
import androidx.datastore.core.DataStore
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import okio.Path.Companion.toPath
import org.koin.core.module.Module


expect val dataStorePathModule: Module


internal const val RO_TRAFFIC_PREFERENCES = "ro_traffic_preferences.preferences_pb"

interface DataStorePreferencesProvider {
    fun provideDataStore(): DataStore<Preferences>
}

class DataStorePreferencesProviderImpl(
    private val corruptionHandler: ReplaceFileCorruptionHandler<Preferences>? = null,
    private val migrations: List<DataMigration<Preferences>> = emptyList(),
    private val path: String
) : DataStorePreferencesProvider {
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
