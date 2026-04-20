package com.cascade.dancestudio.data.remote.dto;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "calendar_events")
public class CalendarEvent implements Parcelable {
    @PrimaryKey
    @NonNull
    private String id;
    private String title;
    private String description;
    private long startTime;
    private long endTime;
    private String location;
    private String type; // "Занятие", "Мероприятие", "Выступление", "Обучение"
    private boolean isAllDay;
    private String color;

    // New fields for enhanced functionality
    private String timezone; // e.g., "Europe/Moscow"
    private String recurrence; // e.g., "NONE", "DAILY", "WEEKLY", "MONTHLY"
    private String teacherId;
    private String teacherName;
    private int maxParticipants;
    private int currentParticipants;
    private String groupName;
    private String studioId;
    private boolean isCancelled;
    private String recurrenceRule; // RRULE format for complex recurrence

    public CalendarEvent() {}

    public CalendarEvent(@NonNull String id, String title, String description, long startTime, long endTime, String location, String type, boolean isAllDay, String color) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.startTime = startTime;
        this.endTime = endTime;
        this.location = location;
        this.type = type;
        this.isAllDay = isAllDay;
        this.color = color;
    }

    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public long getStartTime() {
        return startTime;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public long getEndTime() {
        return endTime;
    }

    public void setEndTime(long endTime) {
        this.endTime = endTime;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isAllDay() {
        return isAllDay;
    }

    public void setAllDay(boolean allDay) {
        isAllDay = allDay;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    // Getters and setters for new fields
    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getRecurrence() {
        return recurrence;
    }

    public void setRecurrence(String recurrence) {
        this.recurrence = recurrence;
    }

    public String getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public int getMaxParticipants() {
        return maxParticipants;
    }

    public void setMaxParticipants(int maxParticipants) {
        this.maxParticipants = maxParticipants;
    }

    public int getCurrentParticipants() {
        return currentParticipants;
    }

    public void setCurrentParticipants(int currentParticipants) {
        this.currentParticipants = currentParticipants;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getStudioId() {
        return studioId;
    }

    public void setStudioId(String studioId) {
        this.studioId = studioId;
    }

    public boolean isCancelled() {
        return isCancelled;
    }

    public void setCancelled(boolean cancelled) {
        isCancelled = cancelled;
    }

    public String getRecurrenceRule() {
        return recurrenceRule;
    }

    public void setRecurrenceRule(String recurrenceRule) {
        this.recurrenceRule = recurrenceRule;
    }

    // Parcelable implementation
    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(id);
        dest.writeString(title);
        dest.writeString(description);
        dest.writeLong(startTime);
        dest.writeLong(endTime);
        dest.writeString(location);
        dest.writeString(type);
        dest.writeByte((byte) (isAllDay ? 1 : 0));
        dest.writeString(color);
        dest.writeString(timezone);
        dest.writeString(recurrence);
        dest.writeString(teacherId);
        dest.writeString(teacherName);
        dest.writeInt(maxParticipants);
        dest.writeInt(currentParticipants);
        dest.writeString(groupName);
        dest.writeString(studioId);
        dest.writeByte((byte) (isCancelled ? 1 : 0));
        dest.writeString(recurrenceRule);
    }

    public static final Parcelable.Creator<CalendarEvent> CREATOR = new Parcelable.Creator<CalendarEvent>() {
        @Override
        public CalendarEvent createFromParcel(Parcel in) {
            return new CalendarEvent(in);
        }

        @Override
        public CalendarEvent[] newArray(int size) {
            return new CalendarEvent[size];
        }
    };

    private CalendarEvent(Parcel in) {
        id = in.readString();
        title = in.readString();
        description = in.readString();
        startTime = in.readLong();
        endTime = in.readLong();
        location = in.readString();
        type = in.readString();
        isAllDay = in.readByte() != 0;
        color = in.readString();
        timezone = in.readString();
        recurrence = in.readString();
        teacherId = in.readString();
        teacherName = in.readString();
        maxParticipants = in.readInt();
        currentParticipants = in.readInt();
        groupName = in.readString();
        studioId = in.readString();
        isCancelled = in.readByte() != 0;
        recurrenceRule = in.readString();
    }
}


