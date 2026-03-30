package com.example.dailypulse.presentation

import com.example.dailypulse.BaseViewModel
import com.example.dailypulse.application.ArticlesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ArticleViewModel(
    private val articlesUseCase: ArticlesUseCase
) : BaseViewModel() {
    private val _articleState: MutableStateFlow<ArticleState> = MutableStateFlow<ArticleState>(
        ArticleState.isLoading
    )
    val articleSate: StateFlow<ArticleState> get() = _articleState

    init {
        getArticle(false)
        println("ArticleViewModel is Initialized")
    }

    fun getArticle(forceFetch: Boolean) {
        scope.launch {
            _articleState.value = ArticleState.isLoading

            val articles = articlesUseCase.getArticles(forceFetch)

            _articleState.value = ArticleState.Success(articles)
        }
    }
}