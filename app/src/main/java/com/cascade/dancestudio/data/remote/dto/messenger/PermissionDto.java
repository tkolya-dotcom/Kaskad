package com.cascade.dancestudio.data.remote.dto.messenger;

import com.google.gson.annotations.SerializedName;
import java.util.UUID;

/**
 * Data Transfer Object for Permission entity
 * Represents RBAC permissions for different roles and resources
 */
public class PermissionDto {
    @SerializedName("id")
    private UUID id;

    @SerializedName("role")
    private String role; // studio_owner, group_moderator, participant, guest

    @SerializedName("resource")
    private String resource; // chat, message, member, etc.

    @SerializedName("action")
    private String action; // create, read, update, delete, moderate, invite

    @SerializedName("chat_type")
    private String chatType; // direct, group, supergroup, channel (NULL for global)

    public PermissionDto() {}

    public PermissionDto(UUID id, String role, String resource, String action, String chatType) {
        this.id = id;
        this.role = role;
        this.resource = resource;
        this.action = action;
        this.chatType = chatType;
    }

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getResource() { return resource; }
    public void setResource(String resource) { this.resource = resource; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getChatType() { return chatType; }
    public void setChatType(String chatType) { this.chatType = chatType; }
}
