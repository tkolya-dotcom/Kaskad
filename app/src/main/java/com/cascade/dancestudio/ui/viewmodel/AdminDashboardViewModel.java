package com.cascade.dancestudio.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.cascade.dancestudio.data.model.NewsItem;

import java.util.ArrayList;
import java.util.List;

public class AdminDashboardViewModel extends ViewModel {

    private final MutableLiveData<StudioStats> _studioStats = new MutableLiveData<>();
    public final LiveData<StudioStats> studioStats = _studioStats;

    private final MutableLiveData<SystemHealth> _systemHealth = new MutableLiveData<>();
    public final LiveData<SystemHealth> systemHealth = _systemHealth;

    private final MutableLiveData<List<RecentActivity>> _recentActivity = new MutableLiveData<>();
    public final LiveData<List<RecentActivity>> recentActivity = _recentActivity;

    private final MutableLiveData<List<NewsItem>> _newsItems = new MutableLiveData<>();
    public final LiveData<List<NewsItem>> newsItems = _newsItems;

    private final MutableLiveData<Boolean> _isLoading = new MutableLiveData<>();
    public final LiveData<Boolean> isLoading = _isLoading;

    public AdminDashboardViewModel() {
        loadDashboardData();
    }

    private void loadDashboardData() {
        _isLoading.setValue(true);

        // Mock data for demonstration
        StudioStats stats = new StudioStats(
            150, // totalUsers
            120, // activeUsers
            25,  // totalClasses
            5000.0f, // totalRevenue
            80,  // childrenCount
            45,  // parentsCount
            25,  // teachersCount
            "Premium", // subscriptionPlan
            true // isActive
        );
        _studioStats.setValue(stats);

        SystemHealth health = new SystemHealth(
            true, // healthy
            "Connected", // databaseStatus
            "Online", // apiStatus
            "Available" // storageStatus
        );
        _systemHealth.setValue(health);

        List<RecentActivity> activities = new ArrayList<>();
        activities.add(new RecentActivity("1", "User registration", "New user registered", System.currentTimeMillis()));
        activities.add(new RecentActivity("2", "Class scheduled", "New class scheduled", System.currentTimeMillis() - 3600000));
        activities.add(new RecentActivity("3", "Payment processed", "Monthly subscription payment", System.currentTimeMillis() - 7200000));
        activities.add(new RecentActivity("4", "Profile updated", "User profile updated", System.currentTimeMillis() - 10800000));
        activities.add(new RecentActivity("5", "Attendance marked", "Class attendance recorded", System.currentTimeMillis() - 14400000));
        _recentActivity.setValue(activities);

        List<NewsItem> news = new ArrayList<>();
        news.add(new NewsItem("1", "New Feature Released", "We have released a new feature for better user experience.", "2023-10-01"));
        news.add(new NewsItem("2", "System Maintenance", "Scheduled maintenance will occur this weekend.", "2023-10-02"));
        news.add(new NewsItem("3", "Holiday Schedule", "Updated schedule for upcoming holidays.", "2023-10-03"));
        _newsItems.setValue(news);

        _isLoading.setValue(false);
    }

    public static class StudioStats {
        private int totalUsers;
        private int activeUsers;
        private int totalClasses;
        private float totalRevenue;
        private int childrenCount;
        private int parentsCount;
        private int teachersCount;
        private String subscriptionPlan;
        private boolean isActive;

        public StudioStats() {
        }

        public StudioStats(int totalUsers, int activeUsers, int totalClasses, float totalRevenue,
                          int childrenCount, int parentsCount, int teachersCount,
                          String subscriptionPlan, boolean isActive) {
            this.totalUsers = totalUsers;
            this.activeUsers = activeUsers;
            this.totalClasses = totalClasses;
            this.totalRevenue = totalRevenue;
            this.childrenCount = childrenCount;
            this.parentsCount = parentsCount;
            this.teachersCount = teachersCount;
            this.subscriptionPlan = subscriptionPlan;
            this.isActive = isActive;
        }

        // Getters and setters
        public int getTotalUsers() { return totalUsers; }
        public void setTotalUsers(int totalUsers) { this.totalUsers = totalUsers; }

        public int getActiveUsers() { return activeUsers; }
        public void setActiveUsers(int activeUsers) { this.activeUsers = activeUsers; }

        public int getTotalClasses() { return totalClasses; }
        public void setTotalClasses(int totalClasses) { this.totalClasses = totalClasses; }

        public float getTotalRevenue() { return totalRevenue; }
        public void setTotalRevenue(float totalRevenue) { this.totalRevenue = totalRevenue; }

        public int getChildrenCount() { return childrenCount; }
        public void setChildrenCount(int childrenCount) { this.childrenCount = childrenCount; }

        public int getParentsCount() { return parentsCount; }
        public void setParentsCount(int parentsCount) { this.parentsCount = parentsCount; }

        public int getTeachersCount() { return teachersCount; }
        public void setTeachersCount(int teachersCount) { this.teachersCount = teachersCount; }

        public String getSubscriptionPlan() { return subscriptionPlan; }
        public void setSubscriptionPlan(String subscriptionPlan) { this.subscriptionPlan = subscriptionPlan; }

        public boolean isIsActive() { return isActive; }
        public void setIsActive(boolean isActive) { this.isActive = isActive; }
    }

    public static class SystemHealth {
        private boolean healthy;
        private String databaseStatus;
        private String apiStatus;
        private String storageStatus;

        public SystemHealth() {
        }

        public SystemHealth(boolean healthy, String databaseStatus, String apiStatus, String storageStatus) {
            this.healthy = healthy;
            this.databaseStatus = databaseStatus;
            this.apiStatus = apiStatus;
            this.storageStatus = storageStatus;
        }

        // Getters and setters
        public boolean isHealthy() { return healthy; }
        public void setHealthy(boolean healthy) { this.healthy = healthy; }

        public String getDatabaseStatus() { return databaseStatus; }
        public void setDatabaseStatus(String databaseStatus) { this.databaseStatus = databaseStatus; }

        public String getApiStatus() { return apiStatus; }
        public void setApiStatus(String apiStatus) { this.apiStatus = apiStatus; }

        public String getStorageStatus() { return storageStatus; }
        public void setStorageStatus(String storageStatus) { this.storageStatus = storageStatus; }
    }

    public static class RecentActivity {
        private final String id;
        private final String type;
        private final String description;
        private final long timestamp;

        public RecentActivity(String id, String type, String description, long timestamp) {
            this.id = id;
            this.type = type;
            this.description = description;
            this.timestamp = timestamp;
        }

        public String getId() { return id; }
        public String getType() { return type; }
        public String getDescription() { return description; }
        public long getTimestamp() { return timestamp; }
    }

    public static class User {
        private String name;
        private String email;
        private String role;

        public User() {
        }

        public User(String name, String email, String role) {
            this.name = name;
            this.email = email;
            this.role = role;
        }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
    }
}
