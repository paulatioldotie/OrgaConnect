package com.pauloleary.asessors.repository

import com.pauloleary.asessors.room.User
import com.pauloleary.orgaconnect.room.dao.UserDao
import kotlinx.coroutines.flow.Flow

class UserRepositoryImpl(
    private val dao: UserDao
) : UserRepository {
    val users: Flow<List<User>> = dao.getAll()

    override suspend fun findUser(username: String): User? {
        return dao.findByUsername(username)
    }

    override suspend fun addUser(user: User){
        dao.insert(user)
    }

    override suspend fun deleteUser(user: User){
        dao.delete(user)
    }

    override suspend fun updateUser(user: User){
        dao.update(user)
    }

}