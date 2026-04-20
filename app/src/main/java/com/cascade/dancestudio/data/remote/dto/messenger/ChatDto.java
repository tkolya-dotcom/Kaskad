package com.cascade.dancestudio.data.remote.dto.messenger;

import com.google.gson.annotations.SerializedName;
import java.util.UUID;

/**
 * Data Transfer Object for Chat entity
 * Represents different types of chats: direct, group, supergroup, channel
 */
public class ChatDto {
    @SerializedName("id")
    private UUID id;

    @SerializedName("studio_id")
    private UUID studioId;

    @SerializedName("type")
    private String type; // direct, group, supergroup, channel

    @SerializedName("title")
    private String title;

    @SerializedName("description")
    private String description;

    @SerializedName("avatar_url")
    private String avatarUrl;

    @SerializedName("visibility")
    private String visibility; // public, private

    @SerializedName("max_members")
    private Integer maxMembers;

    @SerializedName("is_for_children")
    private boolean isForChildren;

    @SerializedName("requires_moderation")
    private boolean requiresModeration;

    @SerializedName("created_by")
    private UUID createdBy;

    @SerializedName("created_at")
    private String createdAt;

    @SerializedName("updated_at")
    private String updatedAt;

    public ChatDto() {}

    public ChatDto(UUID id, UUID studioId, String type, String title, String description,
                  String avatarUrl, String visibility, Integer maxMembers, boolean isForChildren,
                  boolean requiresModeration, UUID createdBy, String createdAt, String updatedAt) {
        this.id = id;
        this.studioId = studioId;
        this.type = type;
        this.title = title;
        this.description = description;
        this.avatarUrl = avatarUrl;
        this.visibility = visibility;
        this.maxMembers = maxMembers;
        this.isForChildren = isForChildren;
        this.requiresModeration = requiresModeration;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getStudioId() { return studioId; }
    public void setStudioId(UUID studioId) { this.studioId = studioId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

    public String getVisibility() { return visibility; }
    public void setVisibility(String visibility) { this.visibility = visibility; }

    public Integer getMaxMembers() { return maxMembers; }
    public void setMaxMembers(Integer maxMembers) { this.maxMembers = maxMembers; }

    public boolean isForChildren() { return isForChildren; }
    public void setForChildren(boolean forChildren) { isForChildren = forChildren; }

    public boolean isRequiresModeration() { return requiresModeration; }
    public void setRequiresModeration(boolean requiresModeration) { this.requiresModeration = requiresModeration; }

    public UUID getCreatedBy() { return createdBy; }
    public void setCreatedBy(UUID createdBy) { this.createdBy = createdBy; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
}
