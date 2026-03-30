package com.example.dailypulse

import com.example.dailypulse.di.databaseModule
import com.example.dailypulse.presentation.di.appModule
import org.koin.core.context.startKoin

fun initKoin() {
    startKoin {
        modules(appModule + databaseModule)
    }
}