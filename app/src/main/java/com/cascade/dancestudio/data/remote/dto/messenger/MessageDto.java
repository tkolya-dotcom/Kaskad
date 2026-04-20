package com.cascade.dancestudio.data.remote.dto.messenger;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.UUID;

/**
 * Data Transfer Object for Message entity
 * Represents messages in chats with support for text, media, and reactions
 */
public class MessageDto {
    @SerializedName("id")
    private UUID id;

    @SerializedName("room_id")
    private UUID roomId;

    @SerializedName("sender_id")
    private UUID senderId;

    @SerializedName("content_type")
    private String contentType; // text, image, video, file, voice

    @SerializedName("content")
    private String content;

    @SerializedName("media_url")
    private String mediaUrl;

    @SerializedName("file_name")
    private String fileName;

    @SerializedName("file_size")
    private Long fileSize;

    @SerializedName("reply_to_message_id")
    private UUID replyToMessageId;

    @SerializedName("reactions")
    private List<ReactionDto> reactions;

    @SerializedName("is_edited")
    private boolean isEdited;

    @SerializedName("is_deleted")
    private boolean isDeleted;

    @SerializedName("edited_at")
    private String editedAt;

    @SerializedName("created_at")
    private String createdAt;

    @SerializedName("updated_at")
    private String updatedAt;

    public MessageDto() {}

    public MessageDto(UUID id, UUID roomId, UUID senderId, String contentType, String content,
                     String mediaUrl, String fileName, Long fileSize, UUID replyToMessageId,
                     boolean isEdited, boolean isDeleted, String editedAt, String createdAt, String updatedAt) {
        this.id = id;
        this.roomId = roomId;
        this.senderId = senderId;
        this.contentType = contentType;
        this.content = content;
        this.mediaUrl = mediaUrl;
        this.fileName = fileName;
        this.fileSize = fileSize;
        this.replyToMessageId = replyToMessageId;
        this.isEdited = isEdited;
        this.isDeleted = isDeleted;
        this.editedAt = editedAt;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getRoomId() { return roomId; }
    public void setRoomId(UUID roomId) { this.roomId = roomId; }

    public UUID getSenderId() { return senderId; }
    public void setSenderId(UUID senderId) { this.senderId = senderId; }

    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getMediaUrl() { return mediaUrl; }
    public void setMediaUrl(String mediaUrl) { this.mediaUrl = mediaUrl; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public Long getFileSize() { return fileSize; }
    public void setFileSize(Long fileSize) { this.fileSize = fileSize; }

    public UUID getReplyToMessageId() { return replyToMessageId; }
    public void setReplyToMessageId(UUID replyToMessageId) { this.replyToMessageId = replyToMessageId; }

    public List<ReactionDto> getReactions() { return reactions; }
    public void setReactions(List<ReactionDto> reactions) { this.reactions = reactions; }

    public boolean isEdited() { return isEdited; }
    public void setEdited(boolean edited) { isEdited = edited; }

    public boolean isDeleted() { return isDeleted; }
    public void setDeleted(boolean deleted) { isDeleted = deleted; }

    public String getEditedAt() { return editedAt; }
    public void setEditedAt(String editedAt) { this.editedAt = editedAt; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
}
