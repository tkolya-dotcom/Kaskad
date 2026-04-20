package com.cascade.dancestudio.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.cascade.dancestudio.data.repository.DashboardRepository;

import java.util.List;

import javax.inject.Inject;


public class ParentsDashboardViewModel extends ViewModel {

    private final DashboardRepository dashboardRepository;

    private final MutableLiveData<List<ChildProfile>> childrenProfiles = new MutableLiveData<>();
    private final MutableLiveData<List<Notification>> notifications = new MutableLiveData<>();
    public final MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);
    private final MutableLiveData<String> error = new MutableLiveData<>();
    private final MutableLiveData<ChildProfile> selectedChild = new MutableLiveData<>();
    private final MutableLiveData<List<ClassItem>> upcomingClasses = new MutableLiveData<>();
    private final MutableLiveData<List<Payment>> pendingPayments = new MutableLiveData<>();

    @Inject
    public ParentsDashboardViewModel(DashboardRepository dashboardRepository) {
        this.dashboardRepository = dashboardRepository;
    }

    public void loadChildrenProfiles() {
        isLoading.setValue(true);
        error.setValue(null);

        
        
        
        
        
        
        
        

        
        childrenProfiles.setValue(new java.util.ArrayList<>());
        isLoading.setValue(false);
    }

    public void loadNotifications() {
        isLoading.setValue(true);
        error.setValue(null);

        
        
        
        
        
        
        
        

        
        notifications.setValue(new java.util.ArrayList<>());
        isLoading.setValue(false);
    }

    public void markNotificationRead(String notificationId) {


    }

    public void selectChild(String childId) {
        // TODO: Implement child selection logic
    }

    public LiveData<ChildProfile> getSelectedChild() {
        return selectedChild;
    }

    public LiveData<List<ClassItem>> getUpcomingClasses() {
        return upcomingClasses;
    }

    public LiveData<List<Payment>> getPendingPayments() {
        return pendingPayments;
    }

    public LiveData<List<ChildProfile>> getChildrenProfiles() {
        return childrenProfiles;
    }

    public LiveData<List<Notification>> getNotifications() {
        return notifications;
    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    public LiveData<String> getError() {
        return error;
    }

    public static class ChildProfile {
        private final String id;
        private final String firstName;
        private final String lastName;
        private final String avatarUrl;
        private final int skillLevel;
        private final int currentStreak;
        private final int longestStreak;
        private final double attendanceRate;
        private final int points;

        public ChildProfile(String id, String firstName, String lastName, String avatarUrl,
                           int skillLevel, int currentStreak, int longestStreak,
                           double attendanceRate, int points) {
            this.id = id;
            this.firstName = firstName;
            this.lastName = lastName;
            this.avatarUrl = avatarUrl;
            this.skillLevel = skillLevel;
            this.currentStreak = currentStreak;
            this.longestStreak = longestStreak;
            this.attendanceRate = attendanceRate;
            this.points = points;
        }

        public String getId() { return id; }
        public String getFirstName() { return firstName; }
        public String getLastName() { return lastName; }
        public String getAvatarUrl() { return avatarUrl; }
        public int getSkillLevel() { return skillLevel; }
        public int getCurrentStreak() { return currentStreak; }
        public int getLongestStreak() { return longestStreak; }
        public double getAttendanceRate() { return attendanceRate; }
        public int getPoints() { return points; }
    }

    public static class Notification {
        private final String id;
        private final String title;
        private final String message;
        private final String type;
        private final long timestamp;
        private final boolean isRead;

        public Notification(String id, String title, String message, String type,
                           long timestamp, boolean isRead) {
            this.id = id;
            this.title = title;
            this.message = message;
            this.type = type;
            this.timestamp = timestamp;
            this.isRead = isRead;
        }

        public String getId() { return id; }
        public String getTitle() { return title; }
        public String getMessage() { return message; }
        public String getType() { return type; }
        public long getTimestamp() { return timestamp; }
        public boolean isRead() { return isRead; }
    }

    public static class ClassItem {
        private final String id;
        private final String name;
        private final String date;
        private final String time;

        public ClassItem(String id, String name, String date, String time) {
            this.id = id;
            this.name = name;
            this.date = date;
            this.time = time;
        }

        public String getId() { return id; }
        public String getName() { return name; }
        public String getDate() { return date; }
        public String getTime() { return time; }
    }

    public static class Payment {
        private final String id;
        private final String description;
        private final double amount;
        private final String dueDate;

        public Payment(String id, String description, double amount, String dueDate) {
            this.id = id;
            this.description = description;
            this.amount = amount;
            this.dueDate = dueDate;
        }

        public String getId() { return id; }
        public String getDescription() { return description; }
        public double getAmount() { return amount; }
        public String getDueDate() { return dueDate; }
    }
}


