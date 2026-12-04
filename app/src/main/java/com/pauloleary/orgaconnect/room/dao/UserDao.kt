package com.pauloleary.orgaconnect.room.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import com.pauloleary.asessors.room.User
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM user")
    fun getAll(): Flow<List<User>>

    @Query("SELECT * FROM user WHERE uid IN (:userIds)")
    suspend fun loadAllByIds(userIds: IntArray): List<User>

    @Query(
        """
        SELECT * FROM user
        WHERE username LIKE :username LIMIT 1
        """
    )
    suspend fun findByUsername(username: String): User?

    @Insert
    suspend fun insert(vararg users: User)

    @Delete
    suspend fun delete(user: User)

    @Update
    suspend fun update(user: User)
}