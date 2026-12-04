package com.pauloleary.orgaconnect

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStoreFile
import androidx.room3.Room
import com.pauloleary.asessors.preferences.PreferencesRepository
import com.pauloleary.asessors.preferences.PreferencesRepositoryImpl
import com.pauloleary.asessors.repository.UserRepositoryImpl
import com.pauloleary.orgaconnect.room.dao.UserDao
import com.pauloleary.orgaconnect.database.AppDatabase
import org.koin.android.ext.koin.androidContext

import org.koin.dsl.module

val dataModule = module {
    // DataStore & Preferences
    // Repositories
    single<DataStore<Preferences>> {
        PreferenceDataStoreFactory.create {
            get<Context>().preferencesDataStoreFile("prefs.preferences_pb")
        }
    }

    single<PreferencesRepository> {
        PreferencesRepositoryImpl(get())
    }

    single<AppDatabase> {
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "app_database"
        ).build()
    }

    single<UserDao> {
        get<AppDatabase>().userDao()
    }

    // Repositories
    single<UserRepositoryImpl> {
        UserRepositoryImpl(
            get()
        )
    }


}
