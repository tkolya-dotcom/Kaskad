package com.cascade.dancestudio.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cascade.dancestudio.data.remote.dto.ChatMessage
import com.cascade.dancestudio.data.remote.dto.ChatRoom
import com.cascade.dancestudio.data.repository.ChatRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ChatRoomWithUnread(
    val room: ChatRoom,
    val unreadCount: Int
)

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val repository: ChatRepository
) : ViewModel() {
    
    private val _chatRooms = MutableStateFlow<List<ChatRoom>>(emptyList())
    val chatRooms: StateFlow<List<ChatRoom>> = _chatRooms
    
    private val _selectedRoomId = MutableStateFlow<String?>(null)
    val selectedRoomId: StateFlow<String?> = _selectedRoomId
    
    private val _selectedRoom = MutableStateFlow<ChatRoom?>(null)
    val selectedRoom: StateFlow<ChatRoom?> = _selectedRoom
    
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages
    
    private val _currentUserId = MutableStateFlow("user_123")
    val currentUserId: StateFlow<String> = _currentUserId
    
    private val _isTyping = MutableStateFlow<List<String>>(emptyList())
    val isTyping: StateFlow<List<String>> = _isTyping
    
    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading
    
    private val _messageSent = MutableStateFlow(false)
    val messageSent: StateFlow<Boolean> = _messageSent
    
    init {
        loadChatRooms()
    }
    
    fun selectChatRoom(roomId: String) {
        _selectedRoomId.value = roomId
        
        _chatRooms.value.find { it.id == roomId }?.let { room ->
            _selectedRoom.value = room
            loadMessages(roomId)
        }
    }
    
    private fun loadChatRooms() {
        viewModelScope.launch {
            _isLoading.value = true
            
            repository.getChatRooms().onSuccess { rooms ->
                _chatRooms.value = rooms
                
                // Set first room as selected if none selected
                if (_selectedRoomId.value == null && rooms.isNotEmpty()) {
                    selectChatRoom(rooms.first().id)
                }
            }
            
            _isLoading.value = false
        }
    }
    
    private fun loadMessages(roomId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            
            repository.getMessages(roomId).onSuccess { messages ->
                _messages.value = messages
            }
            
            _isLoading.value = false
        }
    }
    
    fun sendMessage(message: String) {
        val currentRoomId = _selectedRoomId.value ?: return
        val senderId = _currentUserId.value
        
        viewModelScope.launch {
            repository.sendMessage(currentRoomId, message, senderId).onSuccess {
                _messageSent.value = true
                loadMessages(currentRoomId)
            }
        }
    }
    
    fun attachFile() {
        // Handle file attachment
    }
    
    fun createChatRoom() {
        // Navigate to create chat room
    }
    
    fun searchMessages(query: String) {
        // Search messages
    }
}