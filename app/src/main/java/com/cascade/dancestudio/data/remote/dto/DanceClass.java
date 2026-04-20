package com.cascade.dancestudio.data.remote.dto;

/**
 * Data model for dance class information
 */
public class DanceClass {
    private String id;
    private String name;
    private String time;
    private String instructorName;
    private String room;
    private int studentCount;
    private int maxStudents;
    private String level;
    private String style;
    private boolean active;
    private java.util.Map<String, com.cascade.dancestudio.data.model.ScheduleItem> schedule;

    public DanceClass() {
    }

    public DanceClass(String id, String name, String time, String instructorName,
                     String room, int studentCount, int maxStudents, String level, String style,
                     boolean active, java.util.Map<String, com.cascade.dancestudio.data.model.ScheduleItem> schedule) {
        this.id = id;
        this.name = name;
        this.time = time;
        this.instructorName = instructorName;
        this.room = room;
        this.studentCount = studentCount;
        this.maxStudents = maxStudents;
        this.level = level;
        this.style = style;
        this.active = active;
        this.schedule = schedule;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public int getStudentCount() {
        return studentCount;
    }

    public void setStudentCount(int studentCount) {
        this.studentCount = studentCount;
    }

    public int getMaxStudents() {
        return maxStudents;
    }

    public void setMaxStudents(int maxStudents) {
        this.maxStudents = maxStudents;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getStyle() {
        return style;
    }

    public void setStyle(String style) {
        this.style = style;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public java.util.Map<String, com.cascade.dancestudio.data.model.ScheduleItem> getSchedule() {
        return schedule;
    }

    public void setSchedule(java.util.Map<String, com.cascade.dancestudio.data.model.ScheduleItem> schedule) {
        this.schedule = schedule;
    }
}
