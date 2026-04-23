package com.saha.projectsetuptest.data.ext

import com.saha.projectsetuptest.domain.model.AppResult
import kotlinx.coroutines.CancellationException
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

private fun <T> Response<T>.safeExecute(): AppResult<T> {
    return if (isSuccessful) {
        val body = body()

        if (body != null) AppResult.Success(body)
        else AppResult.Error(code(), "Empty response body")

    } else {
        AppResult.Error(
            code = code(),
            message = message().ifBlank { "Http error" },
            errorBody = errorBody()?.string()
        )
    }
}

suspend fun <T> safeApiCall(apiCall: suspend () -> Response<T>): AppResult<T> {
    return try {
        apiCall().safeExecute()
    } catch (e: CancellationException) {
        throw e
    } catch (e: HttpException) {
        AppResult.Error(
            code = e.code(),
            message = e.message ?: "Http error",
            errorBody = e.response()?.errorBody()?.string()
        )
    } catch (e: IOException) {
        AppResult.Error(message = "Network error. Please check your connection.")
    } catch (e: Exception) {
        AppResult.Error(message = e.message ?: "Unexpected error")
    }
}