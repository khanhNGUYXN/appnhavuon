package com.smartgarden.app.data.local.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

@Singleton
class PreferencesManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        val DARK_MODE_KEY = booleanPreferencesKey("dark_mode")
        val FOLLOW_SYSTEM_KEY = booleanPreferencesKey("follow_system")
        val THINGSBOARD_URL_KEY = stringPreferencesKey("thingsboard_url")
        val THINGSBOARD_TOKEN_KEY = stringPreferencesKey("thingsboard_token")
        val THINGSBOARD_USERNAME_KEY = stringPreferencesKey("thingsboard_username")
        val THINGSBOARD_PASSWORD_KEY = stringPreferencesKey("thingsboard_password")
        val THINGSBOARD_JWT_TOKEN_KEY = stringPreferencesKey("thingsboard_jwt_token")
    }

    val darkModeFlow: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[DARK_MODE_KEY] ?: false
    }

    val followSystemFlow: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[FOLLOW_SYSTEM_KEY] ?: true
    }

    suspend fun setDarkMode(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[DARK_MODE_KEY] = enabled
            preferences[FOLLOW_SYSTEM_KEY] = false
        }
    }

    suspend fun setFollowSystemTheme(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[FOLLOW_SYSTEM_KEY] = enabled
            if (enabled) {
                preferences[DARK_MODE_KEY] = false
            }
        }
    }

    // ThingsBoard Settings
    val thingsBoardUrlFlow: Flow<String?> = context.dataStore.data.map { preferences ->
        preferences[THINGSBOARD_URL_KEY]
    }

    val thingsBoardTokenFlow: Flow<String?> = context.dataStore.data.map { preferences ->
        preferences[THINGSBOARD_TOKEN_KEY]
    }

    suspend fun setThingsBoardUrl(url: String) {
        context.dataStore.edit { preferences ->
            preferences[THINGSBOARD_URL_KEY] = url
        }
    }

    suspend fun setThingsBoardToken(token: String) {
        context.dataStore.edit { preferences ->
            preferences[THINGSBOARD_TOKEN_KEY] = token
        }
    }

    val thingsBoardUsernameFlow: Flow<String?> = context.dataStore.data.map { preferences ->
        preferences[THINGSBOARD_USERNAME_KEY]
    }

    val thingsBoardPasswordFlow: Flow<String?> = context.dataStore.data.map { preferences ->
        preferences[THINGSBOARD_PASSWORD_KEY]
    }

    val thingsBoardJwtTokenFlow: Flow<String?> = context.dataStore.data.map { preferences ->
        preferences[THINGSBOARD_JWT_TOKEN_KEY]
    }

    suspend fun setThingsBoardUsername(username: String) {
        context.dataStore.edit { preferences ->
            preferences[THINGSBOARD_USERNAME_KEY] = username
        }
    }

    suspend fun setThingsBoardPassword(password: String) {
        context.dataStore.edit { preferences ->
            preferences[THINGSBOARD_PASSWORD_KEY] = password
        }
    }

    suspend fun setThingsBoardJwtToken(token: String) {
        context.dataStore.edit { preferences ->
            preferences[THINGSBOARD_JWT_TOKEN_KEY] = token
        }
    }
}
