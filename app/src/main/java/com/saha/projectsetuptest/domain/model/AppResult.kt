package com.saha.projectsetuptest.domain.model

sealed interface AppResult<out T> {

    data class Success<T>(val data: T) : AppResult<T>

    data class Error(
        val code: Int? = null,
        val message: String,
        val errorBody: String? = null
    ) : AppResult<Nothing>
}
