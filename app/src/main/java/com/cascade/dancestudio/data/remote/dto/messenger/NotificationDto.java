package com.cascade.dancestudio.data.remote.dto.messenger;

import com.google.gson.annotations.SerializedName;
import java.util.UUID;

/**
 * Data Transfer Object for Notification entity
 * Represents notifications for messages, mentions, reactions, and other chat events
 */
public class NotificationDto {
    @SerializedName("id")
    private UUID id;

    @SerializedName("user_id")
    private UUID userId;

    @SerializedName("chat_id")
    private UUID chatId;

    @SerializedName("message_id")
    private UUID messageId;

    @SerializedName("notification_type")
    private String notificationType; // message, mention, reaction, system

    @SerializedName("title")
    private String title;

    @SerializedName("content")
    private String content;

    @SerializedName("sender_name")
    private String senderName;

    @SerializedName("chat_name")
    private String chatName;

    @SerializedName("is_read")
    private boolean isRead;

    @SerializedName("is_delivered")
    private boolean isDelivered;

    @SerializedName("priority")
    private String priority; // low, normal, high, urgent

    @SerializedName("action_url")
    private String actionUrl;

    @SerializedName("metadata")
    private String metadata; // JSON string for additional data

    @SerializedName("created_at")
    private String createdAt;

    @SerializedName("updated_at")
    private String updatedAt;

    public NotificationDto() {}

    public NotificationDto(UUID id, UUID userId, UUID chatId, UUID messageId, String notificationType,
                          String title, String content, String senderName, String chatName, boolean isRead,
                          boolean isDelivered, String priority, String actionUrl, String metadata,
                          String createdAt, String updatedAt) {
        this.id = id;
        this.userId = userId;
        this.chatId = chatId;
        this.messageId = messageId;
        this.notificationType = notificationType;
        this.title = title;
        this.content = content;
        this.senderName = senderName;
        this.chatName = chatName;
        this.isRead = isRead;
        this.isDelivered = isDelivered;
        this.priority = priority;
        this.actionUrl = actionUrl;
        this.metadata = metadata;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }

    public UUID getChatId() { return chatId; }
    public void setChatId(UUID chatId) { this.chatId = chatId; }

    public UUID getMessageId() { return messageId; }
    public void setMessageId(UUID messageId) { this.messageId = messageId; }

    public String getNotificationType() { return notificationType; }
    public void setNotificationType(String notificationType) { this.notificationType = notificationType; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }

    public String getChatName() { return chatName; }
    public void setChatName(String chatName) { this.chatName = chatName; }

    public boolean isRead() { return isRead; }
    public void setRead(boolean read) { isRead = read; }

    public boolean isDelivered() { return isDelivered; }
    public void setDelivered(boolean delivered) { isDelivered = delivered; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public String getActionUrl() { return actionUrl; }
    public void setActionUrl(String actionUrl) { this.actionUrl = actionUrl; }

    public String getMetadata() { return metadata; }
    public void setMetadata(String metadata) { this.metadata = metadata; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
}
