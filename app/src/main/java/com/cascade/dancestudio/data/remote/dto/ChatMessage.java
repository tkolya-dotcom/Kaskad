package com.cascade.dancestudio.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class ChatMessage {
    @SerializedName("id")
    private String id;

    @SerializedName("room_id")
    private String roomId;

    @SerializedName("message")
    private String message;

    @SerializedName("sender_id")
    private String senderId;

    @SerializedName("sender_name")
    private String senderName;

    @SerializedName("timestamp")
    private long timestamp;

    @SerializedName("is_sent")
    private boolean isSent;

    @SerializedName("message_type")
    private String messageType;

    @SerializedName("attachment_url")
    private String attachmentUrl;

    @SerializedName("reply_to_id")
    private String replyToId;

    @SerializedName("is_edited")
    private boolean isEdited;

    @SerializedName("created_at")
    private String createdAt;

    @SerializedName("updated_at")
    private String updatedAt;

    public ChatMessage() {}

    public ChatMessage(String id, String roomId, String message, String senderId, String senderName, long timestamp) {
        this.id = id;
        this.roomId = roomId;
        this.message = message;
        this.senderId = senderId;
        this.senderName = senderName;
        this.timestamp = timestamp;
    }

    public ChatMessage(String id, String roomId, String message, String senderId, String senderName, long timestamp,
                      boolean isSent, String messageType, String attachmentUrl, String replyToId, boolean isEdited,
                      String createdAt, String updatedAt) {
        this.id = id;
        this.roomId = roomId;
        this.message = message;
        this.senderId = senderId;
        this.senderName = senderName;
        this.timestamp = timestamp;
        this.isSent = isSent;
        this.messageType = messageType;
        this.attachmentUrl = attachmentUrl;
        this.replyToId = replyToId;
        this.isEdited = isEdited;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getRoomId() { return roomId; }
    public void setRoomId(String roomId) { this.roomId = roomId; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getSenderId() { return senderId; }
    public void setSenderId(String senderId) { this.senderId = senderId; }

    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    public boolean isSent() { return isSent; }
    public void setSent(boolean sent) { isSent = sent; }

    public String getMessageType() { return messageType; }
    public void setMessageType(String messageType) { this.messageType = messageType; }

    public String getAttachmentUrl() { return attachmentUrl; }
    public void setAttachmentUrl(String attachmentUrl) { this.attachmentUrl = attachmentUrl; }

    public String getReplyToId() { return replyToId; }
    public void setReplyToId(String replyToId) { this.replyToId = replyToId; }

    public boolean isEdited() { return isEdited; }
    public void setEdited(boolean edited) { isEdited = edited; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }

    public String getText() { return message; }
}


