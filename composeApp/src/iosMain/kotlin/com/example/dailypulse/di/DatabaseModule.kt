package com.example.dailypulse.di

import app.cash.sqldelight.db.SqlDriver
import com.example.dailypulse.db.DatabaseDriverFactory
import example.dailypulse.db.DailyPulseDatabase
import example.dailypulse.db.DailyPulseDatabase.Companion.invoke
import org.koin.dsl.module

val databaseModule = module {
    single<SqlDriver> { DatabaseDriverFactory().createDrive() }
    single<DailyPulseDatabase> { DailyPulseDatabase(get()) }
}