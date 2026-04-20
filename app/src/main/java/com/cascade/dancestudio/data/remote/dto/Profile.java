package com.cascade.dancestudio.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class Profile {
    private String id;
    @SerializedName("studio_id")
    private String studioId;
    private String email;
    @SerializedName("full_name")
    private String fullName;
    @SerializedName("avatar_url")
    private String avatarUrl;
    private String phone;
    private String role;
    @SerializedName("is_super_admin")
    private boolean isSuperAdmin;
    private Object metadata;
    @SerializedName("created_at")
    private String createdAt;
    @SerializedName("updated_at")
    private String updatedAt;

    public Profile() {}

    public Profile(String id, String studioId, String email, String fullName, String avatarUrl,
                   String phone, String role, boolean isSuperAdmin, Object metadata, String createdAt, String updatedAt) {
        this.id = id;
        this.studioId = studioId;
        this.email = email;
        this.fullName = fullName;
        this.avatarUrl = avatarUrl;
        this.phone = phone;
        this.role = role;
        this.isSuperAdmin = isSuperAdmin;
        this.metadata = metadata;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getStudioId() { return studioId; }
    public void setStudioId(String studioId) { this.studioId = studioId; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public boolean isSuperAdmin() { return isSuperAdmin; }
    public void setSuperAdmin(boolean superAdmin) { isSuperAdmin = superAdmin; }

    public Object getMetadata() { return metadata; }
    public void setMetadata(Object metadata) { this.metadata = metadata; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
}
