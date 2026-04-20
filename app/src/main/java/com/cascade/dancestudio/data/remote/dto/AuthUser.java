package com.cascade.dancestudio.data.remote.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

public class AuthUser {
    @SerializedName("id")
    private String id;

    @SerializedName("aud")
    private String aud;

    @SerializedName("role")
    private String role;

    @SerializedName("email")
    private String email;

    @SerializedName("phone")
    private String phone;

    @SerializedName("confirmation_sent_at")
    private String confirmationSentAt;

    @SerializedName("app_metadata")
    private Map<String, Object> appMetadata;

    @SerializedName("user_metadata")
    private Map<String, Object> userMetadata;

    @SerializedName("identities")
    private List<Identity> identities;

    @SerializedName("created_at")
    private String createdAt;

    @SerializedName("updated_at")
    private String updatedAt;

    @SerializedName("is_anonymous")
    private boolean isAnonymous;

    public static class Identity {
        @SerializedName("identity_id")
        private String identityId;

        @SerializedName("id")
        private String id;

        @SerializedName("user_id")
        private String userId;

        @SerializedName("identity_data")
        private Map<String, Object> identityData;

        @SerializedName("provider")
        private String provider;

        @SerializedName("last_sign_in_at")
        private String lastSignInAt;

        @SerializedName("created_at")
        private String createdAt;

        @SerializedName("updated_at")
        private String updatedAt;

        @SerializedName("email")
        private String email;

        // Getters and setters
        public String getIdentityId() { return identityId; }
        public void setIdentityId(String identityId) { this.identityId = identityId; }

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }

        public String getUserId() { return userId; }
        public void setUserId(String userId) { this.userId = userId; }

        public Map<String, Object> getIdentityData() { return identityData; }
        public void setIdentityData(Map<String, Object> identityData) { this.identityData = identityData; }

        public String getProvider() { return provider; }
        public void setProvider(String provider) { this.provider = provider; }

        public String getLastSignInAt() { return lastSignInAt; }
        public void setLastSignInAt(String lastSignInAt) { this.lastSignInAt = lastSignInAt; }

        public String getCreatedAt() { return createdAt; }
        public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

        public String getUpdatedAt() { return updatedAt; }
        public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getAud() { return aud; }
    public void setAud(String aud) { this.aud = aud; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    // Add missing methods needed by AuthViewModel
    public String getFirstName() { 
        // Extract first name from user_metadata if available
        if (userMetadata != null && userMetadata.containsKey("first_name")) {
            Object firstName = userMetadata.get("first_name");
            return firstName != null ? firstName.toString() : "User";
        }
        return "User";
    }
    
    public String getLastName() { 
        // Extract last name from user_metadata if available
        if (userMetadata != null && userMetadata.containsKey("last_name")) {
            Object lastName = userMetadata.get("last_name");
            return lastName != null ? lastName.toString() : "User";
        }
        return "User";
    }
    
    public String getAvatarUrl() { 
        // Extract avatar URL from user_metadata if available
        if (userMetadata != null && userMetadata.containsKey("avatar_url")) {
            Object avatarUrl = userMetadata.get("avatar_url");
            return avatarUrl != null ? avatarUrl.toString() : null;
        }
        return null;
    }

    public String getConfirmationSentAt() { return confirmationSentAt; }
    public void setConfirmationSentAt(String confirmationSentAt) { this.confirmationSentAt = confirmationSentAt; }

    public Map<String, Object> getAppMetadata() { return appMetadata; }
    public void setAppMetadata(Map<String, Object> appMetadata) { this.appMetadata = appMetadata; }

    public Map<String, Object> getUserMetadata() { return userMetadata; }
    public void setUserMetadata(Map<String, Object> userMetadata) { this.userMetadata = userMetadata; }

    public List<Identity> getIdentities() { return identities; }
    public void setIdentities(List<Identity> identities) { this.identities = identities; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }

    public boolean isAnonymous() { return isAnonymous; }
    public void setAnonymous(boolean anonymous) { isAnonymous = anonymous; }
}
