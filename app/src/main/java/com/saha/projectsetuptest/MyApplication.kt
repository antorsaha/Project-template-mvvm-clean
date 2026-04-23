package com.saha.projectsetuptest

import android.app.Application
import com.saha.projectsetuptest.di.dataModule
import com.saha.projectsetuptest.di.domainModule
import com.saha.projectsetuptest.di.networkModule
import com.saha.projectsetuptest.di.viewModelModule
import org.koin.core.context.startKoin

class MyApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            modules(
                networkModule,
                dataModule,
                domainModule,
                viewModelModule
            )
        }
    }
}