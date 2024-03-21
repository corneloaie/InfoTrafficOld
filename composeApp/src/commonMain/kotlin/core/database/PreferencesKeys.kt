package core.database

import androidx.datastore.preferences.core.stringPreferencesKey

// USER_TOKEN: This is a key used to store and retrieve a user's authentication token with string type in Preferences DataStore.
val USER_TOKEN = stringPreferencesKey("user_token")
