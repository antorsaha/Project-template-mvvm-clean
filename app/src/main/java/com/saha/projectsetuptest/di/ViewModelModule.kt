package com.saha.projectsetuptest.di

import com.saha.projectsetuptest.ui.screens.homeScreen.HomeScreenViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::HomeScreenViewModel)
}