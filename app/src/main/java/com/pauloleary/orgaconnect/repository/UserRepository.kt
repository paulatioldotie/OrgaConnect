package com.pauloleary.asessors.repository

import com.pauloleary.asessors.room.User

interface UserRepository {

    suspend fun findUser(username: String): User?

    suspend fun addUser(user: User)

    suspend fun deleteUser(user: User)

    suspend fun updateUser(user: User)
}