package com.cascade.dancestudio.data.repository;

import com.cascade.dancestudio.data.remote.DatabaseApi;
import com.cascade.dancestudio.data.remote.dto.ChatMessage;
import com.cascade.dancestudio.data.remote.dto.ChatRoom;

import java.util.List;
import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import javax.inject.Inject;

public class ChatRepository {

    private final DatabaseApi databaseApi;

    @Inject
    public ChatRepository(DatabaseApi databaseApi) {
        this.databaseApi = databaseApi;
    }

    public void getChatRooms(ChatCallback<List<ChatRoom>> callback) {
        // For single studio mode, always use Kaskad studio ID
        String kaskadStudioId = com.cascade.dancestudio.utils.Constants.KASKAD_STUDIO_ID;
        Call<List<ChatRoom>> call = databaseApi.getChatRooms(kaskadStudioId);
        call.enqueue(new Callback<List<ChatRoom>>() {
            @Override
            public void onResponse(Call<List<ChatRoom>> call, Response<List<ChatRoom>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError(new Exception("Failed to get chat rooms: " + response.message()));
                }
            }

            @Override
            public void onFailure(Call<List<ChatRoom>> call, Throwable t) {
                callback.onError(new Exception(t));
            }
        });
    }

    public void getMessages(String roomId, ChatCallback<List<ChatMessage>> callback) {
        Call<List<ChatMessage>> call = databaseApi.getMessages(roomId, "created_at.desc");
        call.enqueue(new Callback<List<ChatMessage>>() {
            @Override
            public void onResponse(Call<List<ChatMessage>> call, Response<List<ChatMessage>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError(new Exception("Failed to get messages: " + response.message()));
                }
            }

            @Override
            public void onFailure(Call<List<ChatMessage>> call, Throwable t) {
                callback.onError(new Exception(t));
            }
        });
    }

    public void sendMessage(String roomId, String message, String senderId, ChatCallback<ChatMessage> callback) {
        ChatMessage chatMessage = new ChatMessage(
            "", 
            roomId,
            message,
            senderId,
            "User", 
            System.currentTimeMillis()
        );

        Call<ChatMessage> call = databaseApi.sendMessage(chatMessage);
        call.enqueue(new Callback<ChatMessage>() {
            @Override
            public void onResponse(Call<ChatMessage> call, Response<ChatMessage> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError(new Exception("Failed to send message: " + response.message()));
                }
            }

            @Override
            public void onFailure(Call<ChatMessage> call, Throwable t) {
                callback.onError(new Exception(t));
            }
        });
    }

    public interface ChatCallback<T> {
        void onSuccess(T result);
        void onError(Exception error);
    }
}

