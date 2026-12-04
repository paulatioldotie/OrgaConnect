    package com.pauloleary.asessors.preferences

    import androidx.datastore.core.DataStore
    import androidx.datastore.preferences.core.Preferences
    import androidx.datastore.preferences.core.edit
    import androidx.datastore.preferences.core.stringPreferencesKey
    import kotlinx.coroutines.flow.Flow
    import kotlinx.coroutines.flow.first
    import kotlinx.coroutines.flow.map


    class PreferencesRepositoryImpl(private val dataStore: DataStore<Preferences>) : PreferencesRepository {

        val EMAIL = stringPreferencesKey("email")
        val LANGUAGE = stringPreferencesKey("language")

        override val languageFlow: Flow<String> =
            dataStore.data
                .map { preferences ->
                    val value = preferences[LANGUAGE]

                    value ?: ""
                }

        override val emailFlow: Flow<String> =
            dataStore.data
                .map { preferences ->
                    val value = preferences[EMAIL]

                    value ?: ""
                }


        override suspend fun saveUserDetails(email: String) {
            dataStore.edit {
                it[EMAIL] = email
            }
        }

        override suspend fun saveLanguage(language: String) {
            dataStore.edit { preferences ->
                preferences[LANGUAGE] = language
            }
        }

        override suspend fun getEmail(): String? {
            return emailFlow.first()
        }

    }