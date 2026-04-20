package com.cascade.dancestudio.data.remote.dto;

import com.google.gson.annotations.SerializedName;


public class AuthModels {
    
    public static class SignUpRequest {
        private String email;
        private String password;
        private UserData data;
        
        public SignUpRequest(String email, String password) {
            this.email = email;
            this.password = password;
        }
        
        public SignUpRequest(String email, String password, UserData data) {
            this.email = email;
            this.password = password;
            this.data = data;
        }
        
        public String getEmail() {
            return email;
        }
        
        public void setEmail(String email) {
            this.email = email;
        }
        
        public String getPassword() {
            return password;
        }
        
        public void setPassword(String password) {
            this.password = password;
        }
        
        public UserData getData() {
            return data;
        }
        
        public void setData(UserData data) {
            this.data = data;
        }
    }
    
    public static class SignInRequest {
        private String email;
        private String password;
        
        public SignInRequest(String email, String password) {
            this.email = email;
            this.password = password;
        }
        
        public String getEmail() {
            return email;
        }
        
        public void setEmail(String email) {
            this.email = email;
        }
        
        public String getPassword() {
            return password;
        }
        
        public void setPassword(String password) {
            this.password = password;
        }
    }
    
    public static class RefreshTokenRequest {
        @SerializedName("refresh_token")
        private String refreshToken;
        
        public RefreshTokenRequest(String refreshToken) {
            this.refreshToken = refreshToken;
        }
        
        public String getRefreshToken() {
            return refreshToken;
        }
        
        public void setRefreshToken(String refreshToken) {
            this.refreshToken = refreshToken;
        }
    }
    
    public static class ResetPasswordRequest {
        private String email;
        
        public ResetPasswordRequest(String email) {
            this.email = email;
        }
        
        public String getEmail() {
            return email;
        }
        
        public void setEmail(String email) {
            this.email = email;
        }
    }
    
    public static class UpdateUserRequest {
        private UserData data;
        
        public UpdateUserRequest(UserData data) {
            this.data = data;
        }
        
        public UserData getData() {
            return data;
        }
        
        public void setData(UserData data) {
            this.data = data;
        }
    }
    
    public static class UserData {
        @SerializedName("studio_id")
        private String studioId;
        @SerializedName("first_name")
        private String firstName;
        @SerializedName("last_name")
        private String lastName;
        private String role;
        private String phone;
        @SerializedName("avatar_url")
        private String avatarUrl;
        @SerializedName("date_of_birth")
        private String dateOfBirth;
        @SerializedName("parent_id")
        private String parentId;
        
        public UserData(String studioId, String firstName, String lastName, String role) {
            this.studioId = studioId;
            this.firstName = firstName;
            this.lastName = lastName;
            this.role = role;
        }
        
        public UserData(String studioId, String firstName, String lastName, String role, 
                      String phone, String avatarUrl, String dateOfBirth, String parentId) {
            this.studioId = studioId;
            this.firstName = firstName;
            this.lastName = lastName;
            this.role = role;
            this.phone = phone;
            this.avatarUrl = avatarUrl;
            this.dateOfBirth = dateOfBirth;
            this.parentId = parentId;
        }
        
        public String getStudioId() {
            return studioId;
        }
        
        public void setStudioId(String studioId) {
            this.studioId = studioId;
        }
        
        public String getFirstName() {
            return firstName;
        }
        
        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }
        
        public String getLastName() {
            return lastName;
        }
        
        public void setLastName(String lastName) {
            this.lastName = lastName;
        }
        
        public String getRole() {
            return role;
        }
        
        public void setRole(String role) {
            this.role = role;
        }
        
        public String getPhone() {
            return phone;
        }
        
        public void setPhone(String phone) {
            this.phone = phone;
        }
        
        public String getAvatarUrl() {
            return avatarUrl;
        }
        
        public void setAvatarUrl(String avatarUrl) {
            this.avatarUrl = avatarUrl;
        }
        
        public String getDateOfBirth() {
            return dateOfBirth;
        }
        
        public void setDateOfBirth(String dateOfBirth) {
            this.dateOfBirth = dateOfBirth;
        }
        
        public String getParentId() {
            return parentId;
        }
        
        public void setParentId(String parentId) {
            this.parentId = parentId;
        }
    }
    
    public static class AuthResponse {
        @SerializedName("access_token")
        private String accessToken;
        @SerializedName("refresh_token")
        private String refreshToken;
        @SerializedName("expires_in")
        private int expiresIn;
        private User user;
        
        public AuthResponse(String accessToken, String refreshToken, int expiresIn, User user) {
            this.accessToken = accessToken;
            this.refreshToken = refreshToken;
            this.expiresIn = expiresIn;
            this.user = user;
        }
        
        public String getAccessToken() {
            return accessToken;
        }
        
        public void setAccessToken(String accessToken) {
            this.accessToken = accessToken;
        }
        
        public String getRefreshToken() {
            return refreshToken;
        }
        
        public void setRefreshToken(String refreshToken) {
            this.refreshToken = refreshToken;
        }
        
        public int getExpiresIn() {
            return expiresIn;
        }
        
        public void setExpiresIn(int expiresIn) {
            this.expiresIn = expiresIn;
        }
        
        public User getUser() {
            return user;
        }
        
        public void setUser(User user) {
            this.user = user;
        }
    }
    
    public static class User {
        private String id;
        @SerializedName("first_name")
        private String firstName;
        @SerializedName("last_name")
        private String lastName;
        private String email;
        private String phone;
        private String role;
        @SerializedName("studio_id")
        private String studioId;
        @SerializedName("avatar_url")
        private String avatarUrl;
        @SerializedName("date_of_birth")
        private String dateOfBirth;
        @SerializedName("total_points")
        private int totalPoints = 0;
        @SerializedName("skill_level")
        private int skillLevel = 1;
        @SerializedName("current_streak")
        private int currentStreak = 0;
        @SerializedName("longest_streak")
        private int longestStreak = 0;
        @SerializedName("attendance_rate")
        private double attendanceRate = 0.0;
        @SerializedName("parent_id")
        private String parentId;
        @SerializedName("teacher_id")
        private String teacherId;
        @SerializedName("is_active")
        private boolean isActive = true;
        @SerializedName("created_at")
        private String createdAt;
        @SerializedName("updated_at")
        private String updatedAt;
        
        public User(String id, String firstName, String lastName, String email, String role, 
                  String studioId, String createdAt, String updatedAt) {
            this.id = id;
            this.firstName = firstName;
            this.lastName = lastName;
            this.email = email;
            this.role = role;
            this.studioId = studioId;
            this.createdAt = createdAt;
            this.updatedAt = updatedAt;
        }
        
        
        public User(String id, String firstName, String lastName, String email, String phone, String role,
                  String studioId, String avatarUrl, String dateOfBirth, int totalPoints, int skillLevel,
                  int currentStreak, int longestStreak, double attendanceRate, String parentId, String teacherId,
                  boolean isActive, String createdAt, String updatedAt) {
            this.id = id;
            this.firstName = firstName;
            this.lastName = lastName;
            this.email = email;
            this.phone = phone;
            this.role = role;
            this.studioId = studioId;
            this.avatarUrl = avatarUrl;
            this.dateOfBirth = dateOfBirth;
            this.totalPoints = totalPoints;
            this.skillLevel = skillLevel;
            this.currentStreak = currentStreak;
            this.longestStreak = longestStreak;
            this.attendanceRate = attendanceRate;
            this.parentId = parentId;
            this.teacherId = teacherId;
            this.isActive = isActive;
            this.createdAt = createdAt;
            this.updatedAt = updatedAt;
        }
        
        public String getId() {
            return id;
        }
        
        public void setId(String id) {
            this.id = id;
        }
        
        public String getFirstName() {
            return firstName;
        }
        
        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }
        
        public String getLastName() {
            return lastName;
        }
        
        public void setLastName(String lastName) {
            this.lastName = lastName;
        }
        
        public String getEmail() {
            return email;
        }
        
        public void setEmail(String email) {
            this.email = email;
        }
        
        public String getPhone() {
            return phone;
        }
        
        public void setPhone(String phone) {
            this.phone = phone;
        }
        
        public String getRole() {
            return role;
        }
        
        public void setRole(String role) {
            this.role = role;
        }
        
        public String getStudioId() {
            return studioId;
        }
        
        public void setStudioId(String studioId) {
            this.studioId = studioId;
        }
        
        public String getAvatarUrl() {
            return avatarUrl;
        }
        
        public void setAvatarUrl(String avatarUrl) {
            this.avatarUrl = avatarUrl;
        }
        
        public String getDateOfBirth() {
            return dateOfBirth;
        }
        
        public void setDateOfBirth(String dateOfBirth) {
            this.dateOfBirth = dateOfBirth;
        }
        
        public int getTotalPoints() {
            return totalPoints;
        }
        
        public void setTotalPoints(int totalPoints) {
            this.totalPoints = totalPoints;
        }
        
        public int getSkillLevel() {
            return skillLevel;
        }
        
        public void setSkillLevel(int skillLevel) {
            this.skillLevel = skillLevel;
        }
        
        public int getCurrentStreak() {
            return currentStreak;
        }
        
        public void setCurrentStreak(int currentStreak) {
            this.currentStreak = currentStreak;
        }
        
        public int getLongestStreak() {
            return longestStreak;
        }
        
        public void setLongestStreak(int longestStreak) {
            this.longestStreak = longestStreak;
        }
        
        public double getAttendanceRate() {
            return attendanceRate;
        }
        
        public void setAttendanceRate(double attendanceRate) {
            this.attendanceRate = attendanceRate;
        }
        
        public String getParentId() {
            return parentId;
        }
        
        public void setParentId(String parentId) {
            this.parentId = parentId;
        }
        
        public String getTeacherId() {
            return teacherId;
        }
        
        public void setTeacherId(String teacherId) {
            this.teacherId = teacherId;
        }
        
        public boolean isIsActive() {
            return isActive;
        }
        
        public void setIsActive(boolean isActive) {
            this.isActive = isActive;
        }
        
        public String getCreatedAt() {
            return createdAt;
        }
        
        public void setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
        }
        
        public String getUpdatedAt() {
            return updatedAt;
        }
        
        public void setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
        }
    }
}

