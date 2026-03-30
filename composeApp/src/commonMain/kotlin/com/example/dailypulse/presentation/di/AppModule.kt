package com.example.dailypulse.presentation.di

import com.example.dailypulse.data.ArticleRepository
import com.example.dailypulse.presentation.ArticleViewModel
import com.example.dailypulse.data.ArticlesDataSource
import com.example.dailypulse.data.ArticlesService
import com.example.dailypulse.application.ArticlesUseCase
import com.example.dailypulse.presentation.screens.AboutViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val appModule = module {

    single { ArticlesService() }
    single { ArticleRepository(get(), get()) }
    single { ArticlesDataSource(get()) }
    factoryOf(::AboutViewModel)
    factoryOf(::ArticleViewModel)
    factoryOf(::ArticlesUseCase)
}
