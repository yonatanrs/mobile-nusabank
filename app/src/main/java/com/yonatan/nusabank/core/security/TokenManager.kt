package com.yonatan.nusabank.core.security

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TokenManager @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {
    private val accessTokenKey = stringPreferencesKey("access_token")
    private val refreshTokenKey = stringPreferencesKey("refresh_token")
    private val customerNameKey = stringPreferencesKey("customer_name")
    private val loginTimestampKey = longPreferencesKey("login_timestamp")

    val isLoggedIn: Flow<Boolean> = dataStore.data.map { prefs ->
        !prefs[accessTokenKey].isNullOrBlank()
    }

    suspend fun saveSession(accessToken: String, refreshToken: String, customerName: String) {
        dataStore.edit { prefs ->
            prefs[accessTokenKey] = accessToken
            prefs[refreshTokenKey] = refreshToken
            prefs[customerNameKey] = customerName
            prefs[loginTimestampKey] = System.currentTimeMillis()
        }
    }

    suspend fun getAccessToken(): String? = dataStore.data.first()[accessTokenKey]
    suspend fun getRefreshToken(): String? = dataStore.data.first()[refreshTokenKey]
    suspend fun getCustomerName(): String = dataStore.data.first()[customerNameKey] ?: "Yonatan"

    suspend fun clearSession() {
        dataStore.edit { prefs -> prefs.clear() }
    }
}
