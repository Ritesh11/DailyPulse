package com.example.dailypulse.data

import example.dailypulse.db.DailyPulseDatabase

class ArticlesDataSource(private val database: DailyPulseDatabase) {

    fun getAllArticles(): List<Articles> =
        database.dailyPulseDatabaseQueries.selectAllArticles(::mapToArticles).executeAsList()

    fun insertArticles(articles: List<Articles>){
        database.dailyPulseDatabaseQueries.transaction{
            articles.forEach { article ->
                insertArticles(article)
            }
        }
    }

    fun clearArticles() = database.dailyPulseDatabaseQueries.removeAllArticle()

    private fun insertArticles(article: Articles){
        database.dailyPulseDatabaseQueries.insertArticle(
            title = article.title,
            desc = article.description,
            date = article.publishedAt,
            imageUrl = article.urlToImage
        )
    }

    private fun mapToArticles(
        title: String,
        desc: String?,
        date: String,
        imageUrl: String?,
    ): Articles = Articles(
        title = title,
        description = desc,
        publishedAt = date,
        urlToImage = imageUrl
    )
}