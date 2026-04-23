package com.saha.projectsetuptest.domain.repository

import com.saha.projectsetuptest.domain.model.AppResult
import com.saha.projectsetuptest.domain.model.User

interface Repo {
    suspend fun test(): AppResult<String>
    suspend fun getUserData(): AppResult<User>
}
