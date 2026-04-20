package com.cascade.dancestudio.data.remote.dto.messenger;

import com.google.gson.annotations.SerializedName;
import java.util.UUID;

/**
 * Data Transfer Object for Chat Member entity
 * Represents membership in chats with roles and permissions
 */
public class ChatMemberDto {
    @SerializedName("id")
    private UUID id;

    @SerializedName("chat_id")
    private UUID chatId;

    @SerializedName("user_id")
    private UUID userId;

    @SerializedName("role")
    private String role; // studio_owner, group_moderator, participant, guest

    @SerializedName("joined_at")
    private String joinedAt;

    @SerializedName("is_muted")
    private boolean isMuted;

    @SerializedName("is_admin")
    private boolean isAdmin;

    @SerializedName("user_name")
    private String userName;

    @SerializedName("user_avatar")
    private String userAvatar;

    public ChatMemberDto() {}

    public ChatMemberDto(UUID id, UUID chatId, UUID userId, String role, String joinedAt,
                        boolean isMuted, boolean isAdmin, String userName, String userAvatar) {
        this.id = id;
        this.chatId = chatId;
        this.userId = userId;
        this.role = role;
        this.joinedAt = joinedAt;
        this.isMuted = isMuted;
        this.isAdmin = isAdmin;
        this.userName = userName;
        this.userAvatar = userAvatar;
    }

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getChatId() { return chatId; }
    public void setChatId(UUID chatId) { this.chatId = chatId; }

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getJoinedAt() { return joinedAt; }
    public void setJoinedAt(String joinedAt) { this.joinedAt = joinedAt; }

    public boolean isMuted() { return isMuted; }
    public void setMuted(boolean muted) { isMuted = muted; }

    public boolean isAdmin() { return isAdmin; }
    public void setAdmin(boolean admin) { isAdmin = admin; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getUserAvatar() { return userAvatar; }
    public void setUserAvatar(String userAvatar) { this.userAvatar = userAvatar; }
}
