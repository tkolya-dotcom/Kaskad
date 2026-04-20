package com.cascade.dancestudio.data.repository;

import com.cascade.dancestudio.data.remote.DatabaseApi;
import com.cascade.dancestudio.data.remote.dto.DanceClass;
import com.cascade.dancestudio.data.remote.dto.CalendarEvent;

import javax.inject.Inject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class CalendarRepository {

    private final DatabaseApi databaseApi;

    @Inject
    public CalendarRepository(DatabaseApi databaseApi) {
        this.databaseApi = databaseApi;
    }

    public CompletableFuture<List<DanceClass>> getClassesForDate(String date) {
        CompletableFuture<List<DanceClass>> future = new CompletableFuture<>();

        // Use hardcoded Kaskad studio ID for single studio mode
        String studioId = com.cascade.dancestudio.utils.Constants.KASKAD_STUDIO_ID;
        Call<List<DanceClass>> call = databaseApi.getClassesByDate(studioId);
        call.enqueue(new Callback<List<DanceClass>>() {
            @Override
            public void onResponse(Call<List<DanceClass>> call, Response<List<DanceClass>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    // Filter classes by date from the schedule JSONB field
                    List<DanceClass> filteredClasses = new java.util.ArrayList<>();
                    for (DanceClass danceClass : response.body()) {
                        if (danceClass.isActive()) {
                            // Parse schedule JSONB to check if class occurs on the requested date
                            if (isClassScheduledOnDate(danceClass, date)) {
                                filteredClasses.add(danceClass);
                            }
                        }
                    }
                    future.complete(filteredClasses);
                } else {
                    future.completeExceptionally(new Exception("Failed to get classes for date: " +
                        (response.message() != null ? response.message() : "Unknown error")));
                }
            }

            @Override
            public void onFailure(Call<List<DanceClass>> call, Throwable t) {
                future.completeExceptionally(t);
            }
        });

        return future;
    }

    public CompletableFuture<List<CalendarEvent>> getCalendarEvents() {
        CompletableFuture<List<CalendarEvent>> future = new CompletableFuture<>();

        // Use hardcoded Kaskad studio ID for single studio mode
        String studioId = com.cascade.dancestudio.utils.Constants.KASKAD_STUDIO_ID;
        Call<List<CalendarEvent>> call = databaseApi.getCalendarEvents(studioId);
        call.enqueue(new Callback<List<CalendarEvent>>() {
            @Override
            public void onResponse(Call<List<CalendarEvent>> call, Response<List<CalendarEvent>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    future.complete(response.body());
                } else {
                    future.completeExceptionally(new Exception("Failed to get calendar events: " +
                        (response.message() != null ? response.message() : "Unknown error")));
                }
            }

            @Override
            public void onFailure(Call<List<CalendarEvent>> call, Throwable t) {
                future.completeExceptionally(t);
            }
        });

        return future;
    }

    public CompletableFuture<DanceClass> createClass(DanceClass classData) {
        CompletableFuture<DanceClass> future = new CompletableFuture<>();

        Call<DanceClass> call = databaseApi.createClass(classData);
        call.enqueue(new Callback<DanceClass>() {
            @Override
            public void onResponse(Call<DanceClass> call, Response<DanceClass> response) {
                if (response.isSuccessful() && response.body() != null) {
                    future.complete(response.body());
                } else {
                    future.completeExceptionally(new Exception("Failed to create class: " +
                        (response.message() != null ? response.message() : "Unknown error")));
                }
            }

            @Override
            public void onFailure(Call<DanceClass> call, Throwable t) {
                future.completeExceptionally(t);
            }
        });

        return future;
    }

    /**
     * Checks if a dance class is scheduled on the given date
     * @param danceClass The dance class to check
     * @param date The date in YYYY-MM-DD format
     * @return true if the class occurs on this date
     */
    private boolean isClassScheduledOnDate(DanceClass danceClass, String date) {
        if (danceClass.getSchedule() == null || danceClass.getSchedule().isEmpty()) {
            return false;
        }

        try {
            // Parse the date to get day of week
            java.time.LocalDate localDate = java.time.LocalDate.parse(date);
            java.time.DayOfWeek dayOfWeek = localDate.getDayOfWeek();

            // Convert to lowercase day name (assuming schedule uses English day names)
            String dayName = dayOfWeek.name().toLowerCase();

            // Check if the schedule contains this day
            return danceClass.getSchedule().containsKey(dayName);

        } catch (Exception e) {
            // If date parsing fails, return false
            return false;
        }
    }
}

