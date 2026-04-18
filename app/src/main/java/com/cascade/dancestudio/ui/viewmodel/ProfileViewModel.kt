package com.cascade.dancestudio.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cascade.dancestudio.data.remote.dto.User
import com.cascade.dancestudio.data.repository.ProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ChildProfile(
    val id: String,
    val firstName: String,
    val lastName: String,
    val avatarUrl: String?,
    val skillLevel: Int,
    val currentStreak: Int,
    val longestStreak: Int,
    val totalPoints: Int
)

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val repository: ProfileRepository
) : ViewModel() {
    
    private val _userProfile = MutableStateFlow<User?>(null)
    val userProfile: StateFlow<User?> = _userProfile
    
    private val _childrenProfiles = MutableStateFlow<List<ChildProfile>>(emptyList())
    val childrenProfiles: StateFlow<List<ChildProfile>> = _childrenProfiles
    
    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading
    
    private val _updateSuccess = MutableStateFlow(false)
    val updateSuccess: StateFlow<Boolean> = _updateSuccess
    
    init {
        loadUserProfile()
        loadChildrenProfiles()
    }
    
    private fun loadUserProfile() {
        viewModelScope.launch {
            _isLoading.value = true
            
            repository.getUserProfile().onSuccess { user ->
                _userProfile.value = user
            }
            
            _isLoading.value = false
        }
    }
    
    private fun loadChildrenProfiles() {
        viewModelScope.launch {
            repository.getChildrenProfiles().onSuccess { children ->
                _childrenProfiles.value = children
            }
        }
    }
    
    fun editProfile() {
        // Navigate to edit profile
    }
    
    fun changePassword() {
        // Navigate to change password
    }
    
    fun manageChildren() {
        // Navigate to children management
    }
    
    fun openSettings() {
        // Navigate to settings
    }
    
    fun openNotificationSettings() {
        // Navigate to notification settings
    }
    
    fun openPrivacySettings() {
        // Navigate to privacy settings
    }
    
    fun openHelp() {
        // Navigate to help/support
    }
    
    fun showAbout() {
        // Show about dialog
    }
    
    fun logout() {
        // Logout user
    }
    
    fun changeProfilePicture() {
        // Change profile picture
    }
}