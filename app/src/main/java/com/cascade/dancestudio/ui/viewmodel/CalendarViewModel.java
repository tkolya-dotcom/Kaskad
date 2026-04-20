package com.cascade.dancestudio.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.cascade.dancestudio.data.remote.dto.DanceClass;
import com.cascade.dancestudio.data.remote.dto.CalendarEvent;
import com.cascade.dancestudio.data.repository.CalendarRepository;
import com.cascade.dancestudio.utils.PreferencesManager;

import java.util.List;
import java.util.ArrayList;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class CalendarViewModel extends ViewModel {

    public MutableLiveData<String> selectedDate;
    public MutableLiveData<List<DanceClass>> classesForDate;
    public MutableLiveData<List<CalendarEvent>> calendarEvents;
    public MutableLiveData<List<CalendarEvent>> upcomingEvents;
    public MutableLiveData<Boolean> isLoading;
    public MutableLiveData<CalendarViewType> currentViewType;

    public enum CalendarViewType {
        MONTH, WEEK, DAY
    }

    private CalendarRepository repository;
    private PreferencesManager preferencesManager;

    @Inject
    public CalendarViewModel(CalendarRepository repository, PreferencesManager preferencesManager) {
        this.repository = repository;
        this.preferencesManager = preferencesManager;

        this.selectedDate = new MutableLiveData<>();
        this.selectedDate.setValue(getCurrentDate());

        this.classesForDate = new MutableLiveData<>();
        this.classesForDate.setValue(new ArrayList<>());

        this.calendarEvents = new MutableLiveData<>();
        this.calendarEvents.setValue(new ArrayList<>());

        this.upcomingEvents = new MutableLiveData<>();
        this.upcomingEvents.setValue(new ArrayList<>());

        this.isLoading = new MutableLiveData<>();
        this.isLoading.setValue(true);

        this.currentViewType = new MutableLiveData<>();
        this.currentViewType.setValue(CalendarViewType.MONTH);

        loadCalendarData();
    }

    public void selectDate(String date) {
        selectedDate.setValue(date);
        loadClassesForDate(date);
    }

    private void loadCalendarData() {
        isLoading.setValue(true);

        repository.getCalendarEvents().thenAccept(events -> {
            // Apply role-based filtering to all events
            List<CalendarEvent> filteredEvents = filterEventsByRole(events);
            calendarEvents.postValue(filteredEvents);

            // Filter upcoming events (next 7 days) from filtered events
            List<CalendarEvent> upcoming = new ArrayList<>();
            long now = System.currentTimeMillis();
            long weekFromNow = now + (7 * 24 * 60 * 60 * 1000);

            for (CalendarEvent event : filteredEvents) {
                if (event.getStartTime() >= now && event.getStartTime() <= weekFromNow) {
                    upcoming.add(event);
                }
            }
            upcomingEvents.postValue(upcoming);
            isLoading.postValue(false);
        }).exceptionally(throwable -> {
            // Handle error
            calendarEvents.postValue(new ArrayList<>());
            upcomingEvents.postValue(new ArrayList<>());
            isLoading.postValue(false);
            return null;
        });
    }

    private void loadClassesForDate(String date) {
        isLoading.setValue(true);

        repository.getClassesForDate(date).thenAccept(classes -> {
            // Apply role-based filtering
            List<DanceClass> filteredClasses = filterClassesByRole(classes);
            classesForDate.postValue(filteredClasses);
            isLoading.postValue(false);
        }).exceptionally(throwable -> {
            // Handle error
            classesForDate.postValue(new ArrayList<>());
            isLoading.postValue(false);
            return null;
        });
    }

    public void openClassDetails(String classId) {

    }

    public void addNewClass() {

    }

    public void openEventDetails(String eventId) {
        // TODO: Navigate to event details
    }

    public void switchToWeekView() {
        currentViewType.setValue(CalendarViewType.WEEK);
    }

    public void switchToMonthView() {
        currentViewType.setValue(CalendarViewType.MONTH);
    }

    public void switchToDayView() {
        currentViewType.setValue(CalendarViewType.DAY);
    }

    public LiveData<String> getSelectedDate() {
        return selectedDate;
    }

    public LiveData<List<DanceClass>> getClassesForDate() {
        return classesForDate;
    }

    public LiveData<List<CalendarEvent>> getCalendarEvents() {
        return calendarEvents;
    }

    public LiveData<List<CalendarEvent>> getUpcomingEvents() {
        return upcomingEvents;
    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    public LiveData<CalendarViewType> getCurrentViewType() {
        return currentViewType;
    }

    // Role-based filtering methods
    private List<DanceClass> filterClassesByRole(List<DanceClass> classes) {
        String userRole = preferencesManager.getUserRole();
        if (userRole == null) return classes;

        List<DanceClass> filteredClasses = new ArrayList<>();

        switch (userRole) {
            case "child":
                // Child sees only their own classes
                // TODO: Filter by child's group membership
                filteredClasses.addAll(classes);
                break;

            case "parent":
                // Parent sees only their child's classes
                // TODO: Filter by parent's children
                filteredClasses.addAll(classes);
                break;

            case "teacher":
                // Teacher sees classes they teach
                // TODO: Filter by teacher's assigned classes
                filteredClasses.addAll(classes);
                break;

            case "admin":
            case "super_admin":
                // Admin sees all classes
                filteredClasses.addAll(classes);
                break;

            default:
                filteredClasses.addAll(classes);
                break;
        }

        return filteredClasses;
    }

    private List<CalendarEvent> filterEventsByRole(List<CalendarEvent> events) {
        String userRole = preferencesManager.getUserRole();
        if (userRole == null) return events;

        List<CalendarEvent> filteredEvents = new ArrayList<>();

        switch (userRole) {
            case "child":
                // Child sees only events related to their groups
                // TODO: Filter by child's group membership
                filteredEvents.addAll(events);
                break;

            case "parent":
                // Parent sees events related to their child's groups
                // TODO: Filter by parent's children
                filteredEvents.addAll(events);
                break;

            case "teacher":
                // Teacher sees events for their groups
                // TODO: Filter by teacher's assigned groups
                filteredEvents.addAll(events);
                break;

            case "admin":
            case "super_admin":
                // Admin sees all events
                filteredEvents.addAll(events);
                break;

            default:
                filteredEvents.addAll(events);
                break;
        }

        return filteredEvents;
    }

    private String getCurrentDate() {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        int year = calendar.get(java.util.Calendar.YEAR);
        int month = calendar.get(java.util.Calendar.MONTH) + 1;
        int day = calendar.get(java.util.Calendar.DAY_OF_MONTH);
        return String.format("%04d-%02d-%02d", year, month, day);
    }
}
