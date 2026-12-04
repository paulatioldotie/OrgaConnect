package com.pauloleary.orgaconnect.database

import android.content.Context
import androidx.room3.ColumnTypeConverters
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.pauloleary.asessors.room.User
import com.pauloleary.orgaconnect.room.dao.UserDao

import kotlinx.coroutines.flow.Flow

// [START android_room3_index_database]
@Database(entities = [User::class], version = 1)
@ColumnTypeConverters(DateConverters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}
// [END android_room3_index_database]

class Database {
    fun createDb(applicationContext: Context): AppDatabase {
        // [START android_room3_index_create]
        val db = Room.databaseBuilder<AppDatabase>(applicationContext, "db_room")
                .setDriver(AndroidSQLiteDriver())
                .build()
        useDb(db)
        // [END android_room3_index_create]
        return db
    }

    fun useDb(db: AppDatabase) {
        // [START android_room3_index_usage]
        val userDao = db.userDao()
        val users: Flow<List<User>> = userDao.getAll()
        // [END android_room3_index_usage]
    }
}