package com.cascade.dancestudio.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cascade.dancestudio.data.model.ClassificationResult
import com.cascade.dancestudio.data.model.ClassifiedNews
import com.cascade.dancestudio.data.repository.AIContentClassifierRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AIContentClassifierViewModel @Inject constructor(
    private val repository: AIContentClassifierRepository
) : ViewModel() {

    private val _classificationResult = MutableStateFlow<ClassificationResult?>(null)
    val classificationResult: StateFlow<ClassificationResult?> = _classificationResult

    private val _childSummaryResult = MutableStateFlow<String?>(null)
    val childSummaryResult: StateFlow<String?> = _childSummaryResult

    private val _classifiedNews = MutableStateFlow<List<ClassifiedNews>>(emptyList())
    val classifiedNews: StateFlow<List<ClassifiedNews>> = _classifiedNews

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun classifyContent(title: String, content: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val result = repository.classifyContent(title, content)
                _classificationResult.value = result
            } catch (e: Exception) {
                _error.value = e.message ?: "Failed to classify content"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun classifyBatchContent(newsItems: List<Map<String, String>>) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                repository.classifyBatchContent(newsItems)
                loadClassifiedNews() // Refresh the list
            } catch (e: Exception) {
                _error.value = e.message ?: "Failed to classify batch content"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun createChildSummary(content: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val summary = repository.createChildSummary(content)
                _childSummaryResult.value = summary
            } catch (e: Exception) {
                _error.value = e.message ?: "Failed to create child summary"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadClassifiedNews() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val news = repository.getClassifiedNews()
                _classifiedNews.value = news
            } catch (e: Exception) {
                _error.value = e.message ?: "Failed to load classified news"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
