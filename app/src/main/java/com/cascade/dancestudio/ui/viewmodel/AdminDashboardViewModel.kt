package com.cascade.dancestudio.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cascade.dancestudio.data.repository.DashboardRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class StudioStats(
    val totalUsers: Int = 0,
    val activeUsers: Int = 0,
    val totalClasses: Int = 0,
    val totalRevenue: Double = 0.0,
    val childrenCount: Int = 0,
    val parentsCount: Int = 0,
    val teachersCount: Int = 0
)

data class SystemHealth(
    val isHealthy: Boolean = true,
    val databaseStatus: String = "Connected",
    val apiStatus: String = "Online",
    val storageStatus: String = "12.5 GB / 50 GB"
)

data class RecentActivity(
    val id: String,
    val type: String,
    val description: String,
    val timestamp: Long
)

@HiltViewModel
class AdminDashboardViewModel @Inject constructor(
    private val repository: DashboardRepository
) : ViewModel() {
    
    private val _studioStats = MutableStateFlow(StudioStats())
    val studioStats: StateFlow<StudioStats> = _studioStats
    
    private val _recentActivity = MutableStateFlow<List<RecentActivity>>(emptyList())
    val recentActivity: StateFlow<List<RecentActivity>> = _recentActivity
    
    private val _systemHealth = MutableStateFlow(SystemHealth())
    val systemHealth: StateFlow<SystemHealth> = _systemHealth
    
    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading
    
    init {
        loadDashboardData()
    }
    
    private fun loadDashboardData() {
        viewModelScope.launch {
            _isLoading.value = true
            
            // Load studio stats
            repository.getUserStats("admin_user_id").onSuccess { stats ->
                _studioStats.value = StudioStats(
                    totalUsers = stats.totalUsers,
                    activeUsers = stats.activeUsers,
                    totalClasses = stats.totalClasses,
                    totalRevenue = stats.totalRevenue,
                    childrenCount = stats.childrenCount,
                    parentsCount = stats.parentsCount,
                    teachersCount = stats.teachersCount
                )
            }
            
            // Load recent activity
            // This would be replaced with actual API call
            _recentActivity.value = listOf(
                RecentActivity("1", "User Registration", "New user registered", System.currentTimeMillis()),
                RecentActivity("2", "Class Scheduled", "New class scheduled", System.currentTimeMillis() - 3600000),
                RecentActivity("3", "Payment Received", "Monthly subscription payment", System.currentTimeMillis() - 7200000)
            )
            
            // Load system health
            _systemHealth.value = SystemHealth()
            
            _isLoading.value = false
        }
    }
}