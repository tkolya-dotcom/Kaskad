package com.cascade.dancestudio.data.model

data class NewsItem(
    val title: String,
    val content: String,
    val sourceUrl: String? = null,
    val imageUrl: String? = null
)
