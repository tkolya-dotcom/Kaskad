package com.cascade.dancestudio.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cascade.dancestudio.data.remote.dto.Class
import com.cascade.dancestudio.data.remote.dto.CalendarEvent
import com.cascade.dancestudio.data.repository.CalendarRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CalendarDate(
    val date: String,
    val classes: List<Class> = emptyList(),
    val events: List<CalendarEvent> = emptyList()
)

@HiltViewModel
class CalendarViewModel @Inject constructor(
    private val repository: CalendarRepository
) : ViewModel() {
    
    private val _selectedDate = MutableStateFlow("${getCurrentDate()}")
    val selectedDate: StateFlow<String> = _selectedDate
    
    private val _classesForDate = MutableStateFlow<List<Class>>(emptyList())
    val classesForDate: StateFlow<List<Class>> = _classesForDate
    
    private val _calendarEvents = MutableStateFlow<List<CalendarEvent>>(emptyList())
    val calendarEvents: StateFlow<List<CalendarEvent>> = _calendarEvents
    
    private val _upcomingEvents = MutableStateFlow<List<CalendarEvent>>(emptyList())
    val upcomingEvents: StateFlow<List<CalendarEvent>> = _upcomingEvents
    
    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading
    
    init {
        loadCalendarData()
    }
    
    fun selectDate(date: String) {
        _selectedDate.value = date
        loadClassesForDate(date)
    }
    
    private fun loadCalendarData() {
        viewModelScope.launch {
            _isLoading.value = true
            
            // Load calendar events
            repository.getCalendarEvents().onSuccess { events ->
                _calendarEvents.value = events
                
                // Extract upcoming events (next 7 days)
                val now = System.currentTimeMillis()
                val oneWeekInMillis = 7 * 24 * 60 * 60 * 1000
                val upcoming = events.filter { 
                    it.timestamp > now && it.timestamp < now + oneWeekInMillis 
                }
                _upcomingEvents.value = upcoming
            }
            
            _isLoading.value = false
        }
    }
    
    private fun loadClassesForDate(date: String) {
        viewModelScope.launch {
            _isLoading.value = true
            
            repository.getClassesForDate(date).onSuccess { classes ->
                _classesForDate.value = classes
            }
            
            _isLoading.value = false
        }
    }
    
    fun openClassDetails(classId: String) {
        // Navigate to class details
    }
    
    fun addNewClass() {
        // Navigate to add new class
    }
    
    fun switchToWeekView() {
        // Switch to week view
    }
    
    fun switchToMonthView() {
        // Switch to month view
    }
}

private fun getCurrentDate(): String {
    val calendar = java.util.Calendar.getInstance()
    val year = calendar.get(java.util.Calendar.YEAR)
    val month = calendar.get(java.util.Calendar.MONTH) + 1 // Months are 0-based
    val day = calendar.get(java.util.Calendar.DAY_OF_MONTH)
    return String.format("%04d-%02d-%02d", year, month, day)
}