package com.example.dailypulse.data

import com.example.dailypulse.data.ArticlesService

class ArticleRepository(
    private val dataSource: ArticlesDataSource,
    private val articlesService: ArticlesService
) {

    suspend fun getArticles(forceFetch: Boolean): List<Articles> {
        if(forceFetch){
            dataSource.clearArticles()
            return fetchArticles()
        }
        val articlesDb = dataSource.getAllArticles()
        println("Got ${articlesDb.size} of our list")

        if (articlesDb.isEmpty()) {
            fetchArticles()
        }

        return articlesDb
    }

    private suspend fun fetchArticles(): List<Articles>{
        val fetchArticles = articlesService.fetchArticles()
        dataSource.insertArticles(fetchArticles)
        return fetchArticles
    }


}