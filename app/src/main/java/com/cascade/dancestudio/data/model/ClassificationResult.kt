package com.cascade.dancestudio.data.model

data class ClassificationResult(
    val danceStyle: String,
    val confidence: Double,
    val keywords: List<String>,
    val summary: String
)
