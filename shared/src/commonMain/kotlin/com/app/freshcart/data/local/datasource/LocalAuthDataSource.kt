package com.app.freshcart.data.local.datasource

import com.app.freshcart.data.local.dao.SessionDao
import com.app.freshcart.data.local.dao.UserDao
import com.app.freshcart.data.local.entity.SessionEntity
import com.app.freshcart.data.local.entity.UserEntity

class LocalAuthDataSource(
    private val userDao: UserDao,
    private val sessionDao: SessionDao
) {
    suspend fun saveUser(user: UserEntity) = userDao.insertUser(user)
    suspend fun getUserById(id: String) = userDao.getUserById(id)
    suspend fun getUserByEmail(email: String) = userDao.getUserByEmail(email)

    suspend fun saveSession(session: SessionEntity) = sessionDao.insertSession(session)
    suspend fun getSession() = sessionDao.getSession()
    suspend fun clearSession() = sessionDao.clearSession()
}
