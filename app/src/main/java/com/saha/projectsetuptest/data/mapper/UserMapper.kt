package com.saha.projectsetuptest.data.mapper

import com.saha.projectsetuptest.data.local.entity.UserEntity
import com.saha.projectsetuptest.data.model.UserDto
import com.saha.projectsetuptest.domain.model.User

fun UserDto.toDomain(): User {
    return User(
        id = this.user.id,
        name = this.user.name,
    )
}

fun UserEntity.toDomain(): User {
    return User(
        id = id,
        name = name,
    )
}

fun User.toEntity(): UserEntity {
    return UserEntity(
        id = id,
        name = name,
    )
}
