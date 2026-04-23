package com.saha.projectsetuptest.repo

import com.saha.projectsetuptest.data.network.MyApi
import com.saha.projectsetuptest.data.ext.safeApiCall
import com.saha.projectsetuptest.data.mapper.toDomain
import com.saha.projectsetuptest.domain.model.AppResult
import com.saha.projectsetuptest.domain.model.User
import com.saha.projectsetuptest.domain.repository.Repo

class RepoImpl(
    private val myApi: MyApi
) : Repo {
    override suspend fun test(): AppResult<String> {
        return when (val result = safeApiCall { myApi.test() }) {
            is AppResult.Success -> AppResult.Success(result.data.text)
            is AppResult.Error -> result
        }
    }

    override suspend fun getUserData(): AppResult<User> {
        return when (val result = safeApiCall { myApi.getUserData() }) {
            is AppResult.Success -> AppResult.Success(result.data.toDomain())
            is AppResult.Error -> result
        }
    }
}