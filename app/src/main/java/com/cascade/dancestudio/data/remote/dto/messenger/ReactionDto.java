package com.cascade.dancestudio.data.remote.dto.messenger;

import com.google.gson.annotations.SerializedName;
import java.util.UUID;

/**
 * Data Transfer Object for Reaction entity
 * Represents reactions to messages (likes, emojis, etc.)
 */
public class ReactionDto {
    @SerializedName("id")
    private UUID id;

    @SerializedName("message_id")
    private UUID messageId;

    @SerializedName("user_id")
    private UUID userId;

    @SerializedName("reaction_type")
    private String reactionType; // like, love, laugh, angry, sad, etc.

    @SerializedName("emoji")
    private String emoji;

    @SerializedName("created_at")
    private String createdAt;

    @SerializedName("updated_at")
    private String updatedAt;

    public ReactionDto() {}

    public ReactionDto(UUID id, UUID messageId, UUID userId, String reactionType, String emoji,
                      String createdAt, String updatedAt) {
        this.id = id;
        this.messageId = messageId;
        this.userId = userId;
        this.reactionType = reactionType;
        this.emoji = emoji;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getMessageId() { return messageId; }
    public void setMessageId(UUID messageId) { this.messageId = messageId; }

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }

    public String getReactionType() { return reactionType; }
    public void setReactionType(String reactionType) { this.reactionType = reactionType; }

    public String getEmoji() { return emoji; }
    public void setEmoji(String emoji) { this.emoji = emoji; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
}
