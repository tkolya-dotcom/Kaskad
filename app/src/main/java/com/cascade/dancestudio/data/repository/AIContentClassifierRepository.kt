package com.cascade.dancestudio.data.repository

import com.cascade.dancestudio.data.model.ClassificationResult
import com.cascade.dancestudio.data.model.ClassifiedNews
import com.cascade.dancestudio.data.model.NewsItem
import io.supabase.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AIContentClassifierRepository @Inject constructor(
    private val retrofitClient: RetrofitClient
) {

    suspend fun classifyContent(title: String, content: String): ClassificationResult = withContext(Dispatchers.IO) {
        val newsItem = NewsItem(title = title, content = content)
        val response = retrofitClient.classifyContent(newsItem)
        response.classification
    }

    suspend fun classifyBatchContent(newsItems: List<Map<String, String>>): Unit = withContext(Dispatchers.IO) {
        val items = newsItems.map { map ->
            NewsItem(
                title = map["title"] ?: "",
                content = map["content"] ?: "",
                sourceUrl = map["sourceUrl"],
                imageUrl = map["imageUrl"]
            )
        }
        retrofitClient.classifyBatchContent(items)
    }

    suspend fun createChildSummary(content: String, targetAge: Int = 8): String = withContext(Dispatchers.IO) {
        retrofitClient.createChildSummary(content, targetAge).summary
    }

    suspend fun getClassifiedNews(): List<ClassifiedNews> = withContext(Dispatchers.IO) {
        retrofitClient.getClassifiedNews()
    }
}
