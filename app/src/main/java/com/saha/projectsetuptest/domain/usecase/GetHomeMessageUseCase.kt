package com.saha.projectsetuptest.domain.usecase

import com.saha.projectsetuptest.domain.model.AppResult
import com.saha.projectsetuptest.domain.repository.Repo

class GetHomeMessageUseCase(
    private val repo: Repo
) {
    suspend operator fun invoke(): AppResult<String> = repo.test()
}