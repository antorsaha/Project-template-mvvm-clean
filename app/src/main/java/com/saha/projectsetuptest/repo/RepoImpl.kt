package com.saha.projectsetuptest.repo

import com.saha.projectsetuptest.data.local.dao.UserDao
import com.saha.projectsetuptest.data.network.MyApi
import com.saha.projectsetuptest.data.ext.safeApiCall
import com.saha.projectsetuptest.data.mapper.toEntity
import com.saha.projectsetuptest.data.mapper.toDomain
import com.saha.projectsetuptest.domain.model.AppResult
import com.saha.projectsetuptest.domain.model.User
import com.saha.projectsetuptest.domain.repository.Repo

class RepoImpl(
    private val myApi: MyApi,
    private val userDao: UserDao
) : Repo {
    override suspend fun test(): AppResult<String> {
        return when (val result = safeApiCall { myApi.test() }) {
            is AppResult.Success -> AppResult.Success(result.data.text)
            is AppResult.Error -> result
        }
    }

    override suspend fun getUserData(): AppResult<User> {
        return when (val result = safeApiCall { myApi.getUserData() }) {
            is AppResult.Success -> {
                val user = result.data.toDomain()
                userDao.upsertUser(user.toEntity())
                AppResult.Success(user)
            }

            is AppResult.Error -> {
                val cachedUser = userDao.getUser()?.toDomain()
                if (cachedUser != null) {
                    AppResult.Success(cachedUser)
                } else {
                    result
                }
            }
        }
    }
}