package com.saha.projectsetuptest.di

import com.saha.projectsetuptest.ui.navigation.AppNavigator
import org.koin.dsl.module

val navigationModule = module {
    single { AppNavigator() }
}
