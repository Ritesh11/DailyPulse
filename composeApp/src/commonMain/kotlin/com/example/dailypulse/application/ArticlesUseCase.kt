package com.example.dailypulse.application

import com.example.dailypulse.data.ArticleRepository
import com.example.dailypulse.data.Articles
import kotlinx.datetime.TimeZone
import kotlinx.datetime.daysUntil
import kotlinx.datetime.toLocalDateTime
import kotlinx.datetime.todayIn
import kotlin.math.abs
import kotlin.time.Clock
import kotlin.time.Instant

class ArticlesUseCase(private val repository: ArticleRepository) {


    suspend fun getArticles(forceFetch: Boolean): List<Article> {
        val articles = repository.getArticles(forceFetch)
        return mapArticles(articles)
    }

    private fun mapArticles(articles: List<Articles>): List<Article> {
        return articles.map {
            Article(
                title = it.title ?: "Not Available",
                desc = it.description ?: "Not Available",
                date = getDaysAgo(it.publishedAt),
                imageUrl = it.urlToImage ?: "https://picsum.photos/id/101/400/300"
            )
        }
    }

    private fun getDaysAgo(date: String?): String {
        return if (date != null) {
            val today = Clock.System.todayIn(TimeZone.Companion.currentSystemDefault())
            val days = today.daysUntil(
                Instant.Companion.parse(date).toLocalDateTime(TimeZone.Companion.currentSystemDefault()).date
            )

            when {
                abs(days) > 1 -> "${abs(days)} days ago"
                abs(days) == 1 -> "Yesterday"
                else -> "Today"
            }
        } else {
            ""
        }
    }
}