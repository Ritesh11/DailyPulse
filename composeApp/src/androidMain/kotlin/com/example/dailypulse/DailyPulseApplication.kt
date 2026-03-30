package com.example.dailypulse

import android.app.Application
import com.example.dailypulse.di.databaseModule
import com.example.dailypulse.presentation.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class DailyPulseApplication: Application() {

    override fun onCreate() {
        super.onCreate()

        val modules = appModule + databaseModule

        startKoin {
            androidContext(this@DailyPulseApplication)
            androidLogger()
            modules(modules)
        }
    }
}