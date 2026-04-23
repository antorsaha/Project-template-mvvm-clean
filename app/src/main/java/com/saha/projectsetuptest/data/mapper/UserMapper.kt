package com.saha.projectsetuptest.data.mapper

import com.saha.projectsetuptest.data.model.UserDto
import com.saha.projectsetuptest.domain.model.User

fun UserDto.toDomain(): User {
    return User(
        id = id,
        name = name,
        phoneNumber = phoneNumber,
        email = email,
        address = address
    )
}
