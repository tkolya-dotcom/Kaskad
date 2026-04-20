package com.cascade.dancestudio.data.local;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

/**
 * Room entity for local message caching
 */
@Entity(tableName = "messages")
public class MessageEntity {
    @PrimaryKey
    @NonNull
    private String id;
    private String roomId;
    private String senderId;
    private String content;
    private String reactionsJson;
    private long timestamp;

    public MessageEntity() {}

    @androidx.room.Ignore
    public MessageEntity(String id, String roomId, String senderId, String content, String reactionsJson, long timestamp) {
        this.id = id;
        this.roomId = roomId;
        this.senderId = senderId;
        this.content = content;
        this.reactionsJson = reactionsJson;
        this.timestamp = timestamp;
    }

    // Getters and Setters
    @NonNull
    public String getId() { return id; }
    public void setId(@NonNull String id) { this.id = id; }

    public String getRoomId() { return roomId; }
    public void setRoomId(String roomId) { this.roomId = roomId; }

    public String getSenderId() { return senderId; }
    public void setSenderId(String senderId) { this.senderId = senderId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getReactionsJson() { return reactionsJson; }
    public void setReactionsJson(String reactionsJson) { this.reactionsJson = reactionsJson; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}
