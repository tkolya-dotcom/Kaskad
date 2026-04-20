package com.cascade.dancestudio.data.remote.dto;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import java.util.List;


public class BusinessModels {
    
    public static class Studio {
        private String id;
        private String name;
        private String description;
        private String address;
        private String phone;
        private String email;
        @SerializedName("subscription_plan")
        private String subscriptionPlan;
        @SerializedName("created_at")
        private String createdAt;
        @SerializedName("updated_at")
        private String updatedAt;
        @SerializedName("is_active")
        private boolean isActive;
        
        public Studio(String id, String name, String subscriptionPlan, String createdAt, String updatedAt, boolean isActive) {
            this.id = id;
            this.name = name;
            this.subscriptionPlan = subscriptionPlan;
            this.createdAt = createdAt;
            this.updatedAt = updatedAt;
            this.isActive = isActive;
        }
        
        
        public Studio(String id, String name, String description, String address, String phone, String email, 
                     String subscriptionPlan, String createdAt, String updatedAt, boolean isActive) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.address = address;
            this.phone = phone;
            this.email = email;
            this.subscriptionPlan = subscriptionPlan;
            this.createdAt = createdAt;
            this.updatedAt = updatedAt;
            this.isActive = isActive;
        }
        
        
        public String getId() { return id; }
        public String getName() { return name; }
        public String getDescription() { return description; }
        public String getAddress() { return address; }
        public String getPhone() { return phone; }
        public String getEmail() { return email; }
        public String getSubscriptionPlan() { return subscriptionPlan; }
        public String getCreatedAt() { return createdAt; }
        public String getUpdatedAt() { return updatedAt; }
        public boolean isIsActive() { return isActive; }
        
        
        public void setId(String id) { this.id = id; }
        public void setName(String name) { this.name = name; }
        public void setDescription(String description) { this.description = description; }
        public void setAddress(String address) { this.address = address; }
        public void setPhone(String phone) { this.phone = phone; }
        public void setEmail(String email) { this.email = email; }
        public void setSubscriptionPlan(String subscriptionPlan) { this.subscriptionPlan = subscriptionPlan; }
        public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
        public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
        public void setIsActive(boolean isActive) { this.isActive = isActive; }
    }
    

    
    public static class Attendance {
        private String id;
        @SerializedName("class_id")
        private String classId;
        @SerializedName("student_id")
        private String studentId;
        private String date;
        private String status;
        private String notes;
        @SerializedName("points_earned")
        private int pointsEarned;
        @SerializedName("created_at")
        private String createdAt;
        @SerializedName("updated_at")
        private String updatedAt;
        
        public Attendance(String id, String classId, String studentId, String date, String status, 
                         int pointsEarned, String createdAt, String updatedAt) {
            this.id = id;
            this.classId = classId;
            this.studentId = studentId;
            this.date = date;
            this.status = status;
            this.pointsEarned = pointsEarned;
            this.createdAt = createdAt;
            this.updatedAt = updatedAt;
        }
        
        
        public String getId() { return id; }
        public String getClassId() { return classId; }
        public String getStudentId() { return studentId; }
        public String getDate() { return date; }
        public String getStatus() { return status; }
        public String getNotes() { return notes; }
        public int getPointsEarned() { return pointsEarned; }
        public String getCreatedAt() { return createdAt; }
        public String getUpdatedAt() { return updatedAt; }
        
        
        public void setId(String id) { this.id = id; }
        public void setClassId(String classId) { this.classId = classId; }
        public void setStudentId(String studentId) { this.studentId = studentId; }
        public void setDate(String date) { this.date = date; }
        public void setStatus(String status) { this.status = status; }
        public void setNotes(String notes) { this.notes = notes; }
        public void setPointsEarned(int pointsEarned) { this.pointsEarned = pointsEarned; }
        public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
        public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
    }
    
    public static class ChatRoom {
        private String id;
        @SerializedName("studio_id")
        private String studioId;
        private String name;
        private String type;
        @SerializedName("class_id")
        private String classId;
        @SerializedName("is_active")
        private boolean isActive;
        @SerializedName("created_at")
        private String createdAt;
        private ChatMessage lastMessage;
        private int unreadCount;

        public ChatRoom(String id, String studioId, String name, String type, boolean isActive, String createdAt) {
            this.id = id;
            this.studioId = studioId;
            this.name = name;
            this.type = type;
            this.isActive = isActive;
            this.createdAt = createdAt;
        }

        
        public String getId() { return id; }
        public String getStudioId() { return studioId; }
        public String getName() { return name; }
        public String getType() { return type; }
        public String getClassId() { return classId; }
        public boolean isIsActive() { return isActive; }
        public String getCreatedAt() { return createdAt; }
        public ChatMessage getLastMessage() { return lastMessage; }
        public int getUnreadCount() { return unreadCount; }

        
        public void setId(String id) { this.id = id; }
        public void setStudioId(String studioId) { this.studioId = studioId; }
        public void setName(String name) { this.name = name; }
        public void setType(String type) { this.type = type; }
        public void setClassId(String classId) { this.classId = classId; }
        public void setIsActive(boolean isActive) { this.isActive = isActive; }
        public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
        public void setLastMessage(ChatMessage lastMessage) { this.lastMessage = lastMessage; }
        public void setUnreadCount(int unreadCount) { this.unreadCount = unreadCount; }
    }
    

    
    public static class Post {
        private String id;
        @SerializedName("studio_id")
        private String studioId;
        @SerializedName("author_id")
        private String authorId;
        private String title;
        private String content;
        private String type;
        @SerializedName("dance_style")
        private String danceStyle;
        private List<String> images;
        @SerializedName("votes_count")
        private int votesCount;
        @SerializedName("is_pinned")
        private boolean isPinned;
        @SerializedName("is_approved")
        private boolean isApproved;
        @SerializedName("created_at")
        private String createdAt;
        @SerializedName("updated_at")
        private String updatedAt;
        
        public Post(String id, String studioId, String authorId, String content, String type, 
                   int votesCount, boolean isPinned, boolean isApproved, String createdAt, String updatedAt) {
            this.id = id;
            this.studioId = studioId;
            this.authorId = authorId;
            this.content = content;
            this.type = type;
            this.votesCount = votesCount;
            this.isPinned = isPinned;
            this.isApproved = isApproved;
            this.createdAt = createdAt;
            this.updatedAt = updatedAt;
        }
        
        
        public String getId() { return id; }
        public String getStudioId() { return studioId; }
        public String getAuthorId() { return authorId; }
        public String getTitle() { return title; }
        public String getContent() { return content; }
        public String getType() { return type; }
        public String getDanceStyle() { return danceStyle; }
        public List<String> getImages() { return images; }
        public int getVotesCount() { return votesCount; }
        public boolean isIsPinned() { return isPinned; }
        public boolean isIsApproved() { return isApproved; }
        public String getCreatedAt() { return createdAt; }
        public String getUpdatedAt() { return updatedAt; }
        
        
        public void setId(String id) { this.id = id; }
        public void setStudioId(String studioId) { this.studioId = studioId; }
        public void setAuthorId(String authorId) { this.authorId = authorId; }
        public void setTitle(String title) { this.title = title; }
        public void setContent(String content) { this.content = content; }
        public void setType(String type) { this.type = type; }
        public void setDanceStyle(String danceStyle) { this.danceStyle = danceStyle; }
        public void setImages(List<String> images) { this.images = images; }
        public void setVotesCount(int votesCount) { this.votesCount = votesCount; }
        public void setIsPinned(boolean isPinned) { this.isPinned = isPinned; }
        public void setIsApproved(boolean isApproved) { this.isApproved = isApproved; }
        public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
        public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
    }
    
    public static class Badge {
        private String id;
        @SerializedName("studio_id")
        private String studioId;
        private String name;
        private String description;
        @SerializedName("icon_url")
        private String iconUrl;
        @SerializedName("points_value")
        private int pointsValue;
        @SerializedName("requirement_type")
        private String requirementType;
        @SerializedName("requirement_value")
        private int requirementValue;
        @SerializedName("is_active")
        private boolean isActive;
        @SerializedName("created_at")
        private String createdAt;
        
        public Badge(String id, String studioId, String name, String description, int pointsValue, 
                    boolean isActive, String createdAt) {
            this.id = id;
            this.studioId = studioId;
            this.name = name;
            this.description = description;
            this.pointsValue = pointsValue;
            this.isActive = isActive;
            this.createdAt = createdAt;
        }
        
        
        public String getId() { return id; }
        public String getStudioId() { return studioId; }
        public String getName() { return name; }
        public String getDescription() { return description; }
        public String getIconUrl() { return iconUrl; }
        public int getPointsValue() { return pointsValue; }
        public String getRequirementType() { return requirementType; }
        public int getRequirementValue() { return requirementValue; }
        public boolean isIsActive() { return isActive; }
        public String getCreatedAt() { return createdAt; }
        
        
        public void setId(String id) { this.id = id; }
        public void setStudioId(String studioId) { this.studioId = studioId; }
        public void setName(String name) { this.name = name; }
        public void setDescription(String description) { this.description = description; }
        public void setIconUrl(String iconUrl) { this.iconUrl = iconUrl; }
        public void setPointsValue(int pointsValue) { this.pointsValue = pointsValue; }
        public void setRequirementType(String requirementType) { this.requirementType = requirementType; }
        public void setRequirementValue(int requirementValue) { this.requirementValue = requirementValue; }
        public void setIsActive(boolean isActive) { this.isActive = isActive; }
        public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
    }
    
    public static class UserBadge {
        private String id;
        @SerializedName("user_id")
        private String userId;
        @SerializedName("badge_id")
        private String badgeId;
        @SerializedName("earned_at")
        private String earnedAt;
        
        public UserBadge(String id, String userId, String badgeId, String earnedAt) {
            this.id = id;
            this.userId = userId;
            this.badgeId = badgeId;
            this.earnedAt = earnedAt;
        }
        
        
        public String getId() { return id; }
        public String getUserId() { return userId; }
        public String getBadgeId() { return badgeId; }
        public String getEarnedAt() { return earnedAt; }
        
        
        public void setId(String id) { this.id = id; }
        public void setUserId(String userId) { this.userId = userId; }
        public void setBadgeId(String badgeId) { this.badgeId = badgeId; }
        public void setEarnedAt(String earnedAt) { this.earnedAt = earnedAt; }
    }
    
    public static class Skill {
        private String id;
        @SerializedName("studio_id")
        private String studioId;
        private String name;
        private String description;
        @SerializedName("dance_style")
        private String danceStyle;
        private int level;
        @SerializedName("parent_skill_id")
        private String parentSkillId;
        @SerializedName("icon_url")
        private String iconUrl;
        @SerializedName("is_active")
        private boolean isActive;
        @SerializedName("created_at")
        private String createdAt;
        
        public Skill(String id, String studioId, String name, String danceStyle, int level, 
                    boolean isActive, String createdAt) {
            this.id = id;
            this.studioId = studioId;
            this.name = name;
            this.danceStyle = danceStyle;
            this.level = level;
            this.isActive = isActive;
            this.createdAt = createdAt;
        }
        
        
        public String getId() { return id; }
        public String getStudioId() { return studioId; }
        public String getName() { return name; }
        public String getDescription() { return description; }
        public String getDanceStyle() { return danceStyle; }
        public int getLevel() { return level; }
        public String getParentSkillId() { return parentSkillId; }
        public String getIconUrl() { return iconUrl; }
        public boolean isIsActive() { return isActive; }
        public String getCreatedAt() { return createdAt; }
        
        
        public void setId(String id) { this.id = id; }
        public void setStudioId(String studioId) { this.studioId = studioId; }
        public void setName(String name) { this.name = name; }
        public void setDescription(String description) { this.description = description; }
        public void setDanceStyle(String danceStyle) { this.danceStyle = danceStyle; }
        public void setLevel(int level) { this.level = level; }
        public void setParentSkillId(String parentSkillId) { this.parentSkillId = parentSkillId; }
        public void setIconUrl(String iconUrl) { this.iconUrl = iconUrl; }
        public void setIsActive(boolean isActive) { this.isActive = isActive; }
        public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
    }
    
    public static class UserSkill {
        private String id;
        @SerializedName("user_id")
        private String userId;
        @SerializedName("skill_id")
        private String skillId;
        private int progress;
        @SerializedName("mastered_at")
        private String masteredAt;
        
        public UserSkill(String id, String userId, String skillId, int progress) {
            this.id = id;
            this.userId = userId;
            this.skillId = skillId;
            this.progress = progress;
        }
        
        
        public String getId() { return id; }
        public String getUserId() { return userId; }
        public String getSkillId() { return skillId; }
        public int getProgress() { return progress; }
        public String getMasteredAt() { return masteredAt; }
        
        
        public void setId(String id) { this.id = id; }
        public void setUserId(String userId) { this.userId = userId; }
        public void setSkillId(String skillId) { this.skillId = skillId; }
        public void setProgress(int progress) { this.progress = progress; }
        public void setMasteredAt(String masteredAt) { this.masteredAt = masteredAt; }
    }
    
    public static class GalleryItem {
        private String id;
        @SerializedName("studio_id")
        private String studioId;
        private String title;
        private String description;
        @SerializedName("media_type")
        private String mediaType;
        @SerializedName("file_url")
        private String fileUrl;
        @SerializedName("thumbnail_url")
        private String thumbnailUrl;
        private List<String> tags;
        @SerializedName("uploaded_by")
        private String uploadedBy;
        @SerializedName("is_public")
        private boolean isPublic;
        @SerializedName("created_at")
        private String createdAt;
        
        public GalleryItem(String id, String studioId, String mediaType, String fileUrl, 
                          String uploadedBy, boolean isPublic, String createdAt) {
            this.id = id;
            this.studioId = studioId;
            this.mediaType = mediaType;
            this.fileUrl = fileUrl;
            this.uploadedBy = uploadedBy;
            this.isPublic = isPublic;
            this.createdAt = createdAt;
        }
        
        
        public String getId() { return id; }
        public String getStudioId() { return studioId; }
        public String getTitle() { return title; }
        public String getDescription() { return description; }
        public String getMediaType() { return mediaType; }
        public String getFileUrl() { return fileUrl; }
        public String getThumbnailUrl() { return thumbnailUrl; }
        public List<String> getTags() { return tags; }
        public String getUploadedBy() { return uploadedBy; }
        public boolean isIsPublic() { return isPublic; }
        public String getCreatedAt() { return createdAt; }
        
        
        public void setId(String id) { this.id = id; }
        public void setStudioId(String studioId) { this.studioId = studioId; }
        public void setTitle(String title) { this.title = title; }
        public void setDescription(String description) { this.description = description; }
        public void setMediaType(String mediaType) { this.mediaType = mediaType; }
        public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }
        public void setThumbnailUrl(String thumbnailUrl) { this.thumbnailUrl = thumbnailUrl; }
        public void setTags(List<String> tags) { this.tags = tags; }
        public void setUploadedBy(String uploadedBy) { this.uploadedBy = uploadedBy; }
        public void setIsPublic(boolean isPublic) { this.isPublic = isPublic; }
        public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
    }
    
    public static class Notification {
        private String id;
        @SerializedName("user_id")
        private String userId;
        private String title;
        private String content;
        private String type;
        private Map<String, Object> data;
        @SerializedName("is_read")
        private boolean isRead;
        @SerializedName("created_at")
        private String createdAt;
        
        public Notification(String id, String userId, String title, String content, String type, 
                          boolean isRead, String createdAt) {
            this.id = id;
            this.userId = userId;
            this.title = title;
            this.content = content;
            this.type = type;
            this.isRead = isRead;
            this.createdAt = createdAt;
        }
        
        
        public String getId() { return id; }
        public String getUserId() { return userId; }
        public String getTitle() { return title; }
        public String getContent() { return content; }
        public String getType() { return type; }
        public Map<String, Object> getData() { return data; }
        public boolean isIsRead() { return isRead; }
        public String getCreatedAt() { return createdAt; }
        
        
        public void setId(String id) { this.id = id; }
        public void setUserId(String userId) { this.userId = userId; }
        public void setTitle(String title) { this.title = title; }
        public void setContent(String content) { this.content = content; }
        public void setType(String type) { this.type = type; }
        public void setData(Map<String, Object> data) { this.data = data; }
        public void setIsRead(boolean isRead) { this.isRead = isRead; }
        public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
    }
    
    public static class Game {
        private String id;
        @SerializedName("studio_id")
        private String studioId;
        private String name;
        private String description;
        @SerializedName("game_type")
        private String gameType;
        private Map<String, Object> config;
        @SerializedName("is_active")
        private boolean isActive;
        @SerializedName("created_at")
        private String createdAt;
        
        public Game(String id, String studioId, String name, String gameType, boolean isActive, String createdAt) {
            this.id = id;
            this.studioId = studioId;
            this.name = name;
            this.gameType = gameType;
            this.isActive = isActive;
            this.createdAt = createdAt;
        }
        
        
        public String getId() { return id; }
        public String getStudioId() { return studioId; }
        public String getName() { return name; }
        public String getDescription() { return description; }
        public String getGameType() { return gameType; }
        public Map<String, Object> getConfig() { return config; }
        public boolean isIsActive() { return isActive; }
        public String getCreatedAt() { return createdAt; }
        
        
        public void setId(String id) { this.id = id; }
        public void setStudioId(String studioId) { this.studioId = studioId; }
        public void setName(String name) { this.name = name; }
        public void setDescription(String description) { this.description = description; }
        public void setGameType(String gameType) { this.gameType = gameType; }
        public void setConfig(Map<String, Object> config) { this.config = config; }
        public void setIsActive(boolean isActive) { this.isActive = isActive; }
        public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
    }
    
    public static class GameScore {
        private String id;
        @SerializedName("user_id")
        private String userId;
        @SerializedName("game_id")
        private String gameId;
        private int score;
        @SerializedName("time_played")
        private Integer timePlayed;
        @SerializedName("completed_at")
        private String completedAt;
        
        public GameScore(String id, String userId, String gameId, int score, String completedAt) {
            this.id = id;
            this.userId = userId;
            this.gameId = gameId;
            this.score = score;
            this.completedAt = completedAt;
        }
        
        
        public String getId() { return id; }
        public String getUserId() { return userId; }
        public String getGameId() { return gameId; }
        public int getScore() { return score; }
        public Integer getTimePlayed() { return timePlayed; }
        public String getCompletedAt() { return completedAt; }
        
        
        public void setId(String id) { this.id = id; }
        public void setUserId(String userId) { this.userId = userId; }
        public void setGameId(String gameId) { this.gameId = gameId; }
        public void setScore(int score) { this.score = score; }
        public void setTimePlayed(Integer timePlayed) { this.timePlayed = timePlayed; }
        public void setCompletedAt(String completedAt) { this.completedAt = completedAt; }
    }
    
    public static class Payment {
        private String id;
        @SerializedName("studio_id")
        private String studioId;
        @SerializedName("student_id")
        private String studentId;
        private double amount;
        private String description;
        @SerializedName("payment_type")
        private String paymentType;
        private String status;
        @SerializedName("payment_method")
        private String paymentMethod;
        @SerializedName("transaction_id")
        private String transactionId;
        @SerializedName("due_date")
        private String dueDate;
        @SerializedName("paid_at")
        private String paidAt;
        @SerializedName("created_at")
        private String createdAt;
        
        public Payment(String id, String studioId, String studentId, double amount, String description, 
                      String paymentType, String status, String createdAt) {
            this.id = id;
            this.studioId = studioId;
            this.studentId = studentId;
            this.amount = amount;
            this.description = description;
            this.paymentType = paymentType;
            this.status = status;
            this.createdAt = createdAt;
        }
        
        
        public String getId() { return id; }
        public String getStudioId() { return studioId; }
        public String getStudentId() { return studentId; }
        public double getAmount() { return amount; }
        public String getDescription() { return description; }
        public String getPaymentType() { return paymentType; }
        public String getStatus() { return status; }
        public String getPaymentMethod() { return paymentMethod; }
        public String getTransactionId() { return transactionId; }
        public String getDueDate() { return dueDate; }
        public String getPaidAt() { return paidAt; }
        public String getCreatedAt() { return createdAt; }
        
        
        public void setId(String id) { this.id = id; }
        public void setStudioId(String studioId) { this.studioId = studioId; }
        public void setStudentId(String studentId) { this.studentId = studentId; }
        public void setAmount(double amount) { this.amount = amount; }
        public void setDescription(String description) { this.description = description; }
        public void setPaymentType(String paymentType) { this.paymentType = paymentType; }
        public void setStatus(String status) { this.status = status; }
        public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
        public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
        public void setDueDate(String dueDate) { this.dueDate = dueDate; }
        public void setPaidAt(String paidAt) { this.paidAt = paidAt; }
        public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
    }
    
    public static class ChildrenProfile {
        private String id;
        @SerializedName("profile_id")
        private String profileId;
        @SerializedName("parent_id")
        private String parentId;
        @SerializedName("first_name")
        private String firstName;
        @SerializedName("last_name")
        private String lastName;
        @SerializedName("avatar_url")
        private String avatarUrl;
        @SerializedName("skill_level")
        private int skillLevel;
        @SerializedName("total_points")
        private int totalPoints;
        @SerializedName("current_streak")
        private int currentStreak;
        @SerializedName("longest_streak")
        private int longestStreak;
        @SerializedName("created_at")
        private String createdAt;
        @SerializedName("updated_at")
        private String updatedAt;
        
        public ChildrenProfile(String id, String profileId, String parentId, String firstName, String lastName,
                              String avatarUrl, int skillLevel, int totalPoints,
                              int currentStreak, int longestStreak, String createdAt, String updatedAt) {
            this.id = id;
            this.profileId = profileId;
            this.parentId = parentId;
            this.firstName = firstName;
            this.lastName = lastName;
            this.avatarUrl = avatarUrl;
            this.skillLevel = skillLevel;
            this.totalPoints = totalPoints;
            this.currentStreak = currentStreak;
            this.longestStreak = longestStreak;
            this.createdAt = createdAt;
            this.updatedAt = updatedAt;
        }
        
        
        public String getId() { return id; }
        public String getProfileId() { return profileId; }
        public String getParentId() { return parentId; }
        public String getFirstName() { return firstName; }
        public String getLastName() { return lastName; }
        public String getAvatarUrl() { return avatarUrl; }
        public int getSkillLevel() { return skillLevel; }
        public int getTotalPoints() { return totalPoints; }
        public int getCurrentStreak() { return currentStreak; }
        public int getLongestStreak() { return longestStreak; }
        public String getCreatedAt() { return createdAt; }
        public String getUpdatedAt() { return updatedAt; }


        public void setId(String id) { this.id = id; }
        public void setProfileId(String profileId) { this.profileId = profileId; }
        public void setParentId(String parentId) { this.parentId = parentId; }
        public void setFirstName(String firstName) { this.firstName = firstName; }
        public void setLastName(String lastName) { this.lastName = lastName; }
        public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }
        public void setSkillLevel(int skillLevel) { this.skillLevel = skillLevel; }
        public void setTotalPoints(int totalPoints) { this.totalPoints = totalPoints; }
        public void setCurrentStreak(int currentStreak) { this.currentStreak = currentStreak; }
        public void setLongestStreak(int longestStreak) { this.longestStreak = longestStreak; }
        public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
        public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
    }
}

