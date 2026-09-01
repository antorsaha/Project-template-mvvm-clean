package com.saha.projectsetuptest.di

import com.saha.projectsetuptest.domain.usecase.GetHomeMessageUseCase
import com.saha.projectsetuptest.domain.usecase.GetUserDataUseCase
import org.koin.dsl.module

val domainModule = module {
    factory { GetHomeMessageUseCase(get()) }
    factory { GetUserDataUseCase(get()) }
}