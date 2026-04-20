package com.cascade.dancestudio.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.cascade.dancestudio.data.remote.dto.ChatMessage;
import com.cascade.dancestudio.data.remote.dto.ChatRoom;
import com.cascade.dancestudio.data.repository.ChatRepository;
import com.cascade.dancestudio.utils.PreferencesManager;

import java.util.List;
import java.util.ArrayList;

import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;

@HiltViewModel
public class ChatViewModel extends ViewModel {

    private MutableLiveData<List<ChatRoom>> chatRooms;
    private MutableLiveData<String> selectedRoomId;
    private MutableLiveData<ChatRoom> selectedRoom;
    public MutableLiveData<List<ChatMessage>> messages;
    public MutableLiveData<String> currentUserId;
    public MutableLiveData<List<String>> isTyping;
    private MutableLiveData<Boolean> isLoading;
    private MutableLiveData<Boolean> messageSent;

    private ChatRepository repository;
    private PreferencesManager preferencesManager;

    @Inject
    public ChatViewModel(ChatRepository repository, PreferencesManager preferencesManager) {
        this.repository = repository;
        this.preferencesManager = preferencesManager;

        this.chatRooms = new MutableLiveData<>();
        this.chatRooms.setValue(new ArrayList<>());

        this.selectedRoomId = new MutableLiveData<>();
        this.selectedRoomId.setValue(null);

        this.selectedRoom = new MutableLiveData<>();
        this.selectedRoom.setValue(null);

        this.messages = new MutableLiveData<>();
        this.messages.setValue(new ArrayList<>());

        this.currentUserId = new MutableLiveData<>();
        this.currentUserId.setValue(preferencesManager.getUserId());

        this.isTyping = new MutableLiveData<>();
        this.isTyping.setValue(new ArrayList<>());

        this.isLoading = new MutableLiveData<>();
        this.isLoading.setValue(true);

        this.messageSent = new MutableLiveData<>();
        this.messageSent.setValue(false);

        loadChatRooms();
    }

    public void selectChatRoom(String roomId) {
        selectedRoomId.setValue(roomId);
        
        
        List<ChatRoom> rooms = chatRooms.getValue();
        if (rooms != null) {
            for (ChatRoom room : rooms) {
                if (room.getId().equals(roomId)) {
                    selectedRoom.setValue(room);
                    loadMessages(roomId);
                    break;
                }
            }
        }
    }

    private void loadChatRooms() {
        isLoading.setValue(true);

        repository.getChatRooms(new ChatRepository.ChatCallback<List<ChatRoom>>() {
            @Override
            public void onSuccess(List<ChatRoom> result) {
                chatRooms.setValue(result);
                List<ChatRoom> rooms = result;
                String currentSelectedRoomId = selectedRoomId.getValue();
                if (currentSelectedRoomId == null && rooms != null && !rooms.isEmpty()) {
                    selectChatRoom(rooms.get(0).getId());
                }
                isLoading.setValue(false);
            }

            @Override
            public void onError(Exception error) {
                // Handle error - for now just set empty list
                chatRooms.setValue(new ArrayList<>());
                isLoading.setValue(false);
            }
        });
    }

    private void loadMessages(String roomId) {
        isLoading.setValue(true);

        repository.getMessages(roomId, new ChatRepository.ChatCallback<List<ChatMessage>>() {
            @Override
            public void onSuccess(List<ChatMessage> result) {
                messages.setValue(result);
                isLoading.setValue(false);
            }

            @Override
            public void onError(Exception error) {
                // Handle error - for now just set empty list
                messages.setValue(new ArrayList<>());
                isLoading.setValue(false);
            }
        });
    }

    public void sendMessage(String message) {
        String currentRoomId = selectedRoomId.getValue();
        if (currentRoomId == null) return;

        String senderId = currentUserId.getValue();

        repository.sendMessage(currentRoomId, message, senderId, new ChatRepository.ChatCallback<ChatMessage>() {
            @Override
            public void onSuccess(ChatMessage result) {
                messageSent.setValue(true);
                loadMessages(currentRoomId);
            }

            @Override
            public void onError(Exception error) {
                messageSent.setValue(false);
                // Handle error - could show toast or log
            }
        });
    }

    public void attachFile() {
        
    }

    public void createChatRoom() {
        
    }

    public void searchMessages(String query) {

    }

    public void sendVoiceMessage(String filePath) {
        // TODO: Implement voice message sending
    }

    public void addReaction(String messageId, String reactionType) {
        // TODO: Implement reaction adding
    }

    public LiveData<List<ChatRoom>> getChatRooms() {
        return chatRooms;
    }

    public LiveData<String> getSelectedRoomId() {
        return selectedRoomId;
    }

    public LiveData<ChatRoom> getSelectedRoom() {
        return selectedRoom;
    }

    public LiveData<List<ChatMessage>> getMessages() {
        return messages;
    }

    public LiveData<String> getCurrentUserId() {
        return currentUserId;
    }

    public LiveData<List<String>> getIsTyping() {
        return isTyping;
    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    public LiveData<Boolean> getMessageSent() {
        return messageSent;
    }

    public static class ChatRoomWithUnread {
        private ChatRoom room;
        private int unreadCount;

        public ChatRoomWithUnread(ChatRoom room, int unreadCount) {
            this.room = room;
            this.unreadCount = unreadCount;
        }

        public ChatRoom getRoom() { return room; }
        public int getUnreadCount() { return unreadCount; }
    }
}

