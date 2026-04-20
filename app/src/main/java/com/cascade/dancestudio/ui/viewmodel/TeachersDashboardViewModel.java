package com.cascade.dancestudio.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.cascade.dancestudio.data.remote.dto.User;
import com.cascade.dancestudio.data.remote.dto.DanceClass;
import com.cascade.dancestudio.data.remote.dto.ChatMessage;
import com.cascade.dancestudio.data.remote.dto.CalendarEvent;
import com.cascade.dancestudio.data.repository.DashboardRepository;

import java.util.List;
import java.util.ArrayList;

import javax.inject.Inject;

public class TeachersDashboardViewModel extends ViewModel {

    private MutableLiveData<User> teacherProfile;
    private MutableLiveData<List<DanceClass>> todayClasses;
    private MutableLiveData<List<ChatMessage>> recentMessages;
    private MutableLiveData<List<ChatMessage>> pendingPosts;
    private MutableLiveData<List<CalendarEvent>> upcomingEvents;
    private MutableLiveData<Boolean> isLoading;

    private DashboardRepository repository;

    @Inject
    public TeachersDashboardViewModel(DashboardRepository repository) {
        this.repository = repository;
        
        this.teacherProfile = new MutableLiveData<>();
        this.teacherProfile.setValue(null);
        
        this.todayClasses = new MutableLiveData<>();
        this.todayClasses.setValue(new ArrayList<>());
        
        this.recentMessages = new MutableLiveData<>();
        this.recentMessages.setValue(new ArrayList<>());
        
        this.pendingPosts = new MutableLiveData<>();
        this.pendingPosts.setValue(new ArrayList<>());
        
        this.upcomingEvents = new MutableLiveData<>();
        this.upcomingEvents.setValue(new ArrayList<>());
        
        this.isLoading = new MutableLiveData<>();
        this.isLoading.setValue(true);
        
        loadDashboardData();
    }

    private void loadDashboardData() {
        isLoading.setValue(true);
        
        
        
        
        teacherProfile.setValue(null);
        
        
        
        
        todayClasses.setValue(new ArrayList<>());
        
        
        
        
        recentMessages.setValue(new ArrayList<>());
        
        
        
        
        pendingPosts.setValue(new ArrayList<>());
        
        
        
        
        upcomingEvents.setValue(new ArrayList<>());
        
        isLoading.setValue(false);
    }

    public void selectClass(String classId) {
        
    }

    public void openChat(String roomId) {
        
    }

    public LiveData<User> getTeacherProfile() {
        return teacherProfile;
    }

    public LiveData<List<DanceClass>> getTodayClasses() {
        return todayClasses;
    }

    public LiveData<List<ChatMessage>> getRecentMessages() {
        return recentMessages;
    }

    public LiveData<List<ChatMessage>> getPendingPosts() {
        return pendingPosts;
    }

    public LiveData<List<CalendarEvent>> getUpcomingEvents() {
        return upcomingEvents;
    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }
}

