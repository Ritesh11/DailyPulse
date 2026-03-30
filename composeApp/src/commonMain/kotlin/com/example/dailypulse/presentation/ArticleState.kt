package com.example.dailypulse.presentation

import com.example.dailypulse.application.Article

sealed class ArticleState {
    data class Success(val articles: List<Article>) : ArticleState()
    object isLoading: ArticleState()
    data class Error(val message: String) : ArticleState()
}
