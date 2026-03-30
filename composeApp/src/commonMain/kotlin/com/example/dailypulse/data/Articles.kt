package com.example.dailypulse.data

import com.example.dailypulse.data.Source
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Articles(
    @SerialName("author")
    val author: String? = "",
    @SerialName("source")
    val source: Source?= null,
    @SerialName("title")
    val title: String = "",
    @SerialName("description")
    val description: String? = "",
    @SerialName("urlToImage")
    val urlToImage: String? = "",
    @SerialName("content")
    val content: String? = "",
    @SerialName("publishedAt")
    val publishedAt: String = ""
)