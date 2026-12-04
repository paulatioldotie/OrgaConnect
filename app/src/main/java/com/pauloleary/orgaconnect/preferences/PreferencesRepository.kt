package com.pauloleary.asessors.preferences

import kotlinx.coroutines.flow.Flow

interface PreferencesRepository {

    val languageFlow: Flow<String>
    val emailFlow: Flow<String>

    suspend fun saveUserDetails(email: String)
    suspend fun saveLanguage(language: String)

    suspend fun getEmail(): String?

}