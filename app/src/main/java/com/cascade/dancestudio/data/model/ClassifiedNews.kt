package com.cascade.dancestudio.data.model

data class ClassifiedNews(
    val id: String,
    val title: String,
    val content: String,
    val sourceUrl: String?,
    val imageUrl: String?,
    val danceStyle: String,
    val aiClassified: Boolean,
    val aiConfidence: Double,
    val publishedAt: String,
    val createdAt: String
)
