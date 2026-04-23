package com.saha.projectsetuptest.data.model

data class UserDto(
    val success: Boolean,
    val user: User
)

data class User(
    val id: Int,
    val name: String
)
