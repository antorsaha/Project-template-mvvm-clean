package com.saha.projectsetuptest.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.saha.projectsetuptest.data.local.dao.UserDao
import com.saha.projectsetuptest.data.local.entity.UserEntity

@Database(
    entities = [UserEntity::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}
