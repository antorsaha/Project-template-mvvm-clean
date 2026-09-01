package com.saha.projectsetuptest.di

import androidx.room.Room
import com.saha.projectsetuptest.data.local.AppDatabase
import com.saha.projectsetuptest.domain.repository.Repo
import com.saha.projectsetuptest.repo.RepoImpl
import org.koin.dsl.module

val dataModule = module {

    single {
        Room.databaseBuilder(
            get(),
            AppDatabase::class.java,
            "project_setup_test.db"
        ).build()
    }
    single { get<AppDatabase>().userDao() }
    single<Repo> { RepoImpl(get(), get()) }

}