package com.saha.projectsetuptest.domain.usecase

import com.saha.projectsetuptest.domain.model.AppResult
import com.saha.projectsetuptest.domain.model.User
import com.saha.projectsetuptest.domain.repository.Repo

class GetUserDataUseCase(
    private val repo: Repo
) {
    suspend operator fun invoke(): AppResult<User> = repo.getUserData()
}
