package com.cascade.dancestudio.data.remote.dto.messenger;

import com.google.gson.annotations.SerializedName;
import java.util.UUID;

/**
 * Data Transfer Object for UserRole entity
 * Represents user roles in chats or globally
 */
public class UserRoleDto {
    @SerializedName("id")
    private UUID id;

    @SerializedName("user_id")
    private UUID userId;

    @SerializedName("chat_id")
    private UUID chatId; // NULL for global roles

    @SerializedName("role")
    private String role; // studio_owner, group_moderator, participant, guest

    @SerializedName("granted_by")
    private UUID grantedBy;

    @SerializedName("granted_at")
    private String grantedAt;

    public UserRoleDto() {}

    public UserRoleDto(UUID id, UUID userId, UUID chatId, String role, UUID grantedBy, String grantedAt) {
        this.id = id;
        this.userId = userId;
        this.chatId = chatId;
        this.role = role;
        this.grantedBy = grantedBy;
        this.grantedAt = grantedAt;
    }

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }

    public UUID getChatId() { return chatId; }
    public void setChatId(UUID chatId) { this.chatId = chatId; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public UUID getGrantedBy() { return grantedBy; }
    public void setGrantedBy(UUID grantedBy) { this.grantedBy = grantedBy; }

    public String getGrantedAt() { return grantedAt; }
    public void setGrantedAt(String grantedAt) { this.grantedAt = grantedAt; }
}
