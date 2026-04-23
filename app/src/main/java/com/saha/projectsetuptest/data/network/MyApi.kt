package com.saha.projectsetuptest.data.network

import com.saha.projectsetuptest.data.model.MessageTextDto
import com.saha.projectsetuptest.data.model.UserDto
import retrofit2.Response
import retrofit2.http.GET

interface MyApi {

    @GET("test")
    suspend fun test(): Response<MessageTextDto>

    @GET("user")
    suspend fun getUserData(): Response<UserDto>
}
