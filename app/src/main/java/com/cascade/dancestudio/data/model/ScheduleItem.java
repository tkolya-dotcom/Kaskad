package com.cascade.dancestudio.data.model;

import java.util.Map;

/**
 * Model for schedule item
 */
public class ScheduleItem {
    private String startTime;
    private String endTime;
    private String roomId;
    private String instructorId;
    private Map<String, Boolean> daysOfWeek;

    public ScheduleItem() {
    }

    public ScheduleItem(String startTime, String endTime, String roomId, String instructorId, Map<String, Boolean> daysOfWeek) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.roomId = roomId;
        this.instructorId = instructorId;
        this.daysOfWeek = daysOfWeek;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public String getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(String instructorId) {
        this.instructorId = instructorId;
    }

    public Map<String, Boolean> getDaysOfWeek() {
        return daysOfWeek;
    }

    public void setDaysOfWeek(Map<String, Boolean> daysOfWeek) {
        this.daysOfWeek = daysOfWeek;
    }
}