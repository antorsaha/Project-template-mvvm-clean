package com.saha.projectsetuptest.data.network

import com.saha.projectsetuptest.data.model.MessageTextDto
import com.saha.projectsetuptest.data.model.RequestUserData
import com.saha.projectsetuptest.data.model.UserDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface MyApi {

    @GET("test")
    suspend fun test(): Response<MessageTextDto>

    @POST("users")
    suspend fun getUserData(@Body data: RequestUserData = RequestUserData()): Response<UserDto>
}
