package com.cascade.dancestudio.data.model;

import java.util.Date;

public class Attendance {
    private String id;
    private String studentId;
    private String classId;
    private Date date;
    private boolean present;
    private boolean late;
    private String notes;
    private Date timestamp;

    public Attendance() {
        // Default constructor for Firebase
    }

    public Attendance(String id, String studentId, String classId, Date date, boolean present, boolean late, String notes) {
        this.id = id;
        this.studentId = studentId;
        this.classId = classId;
        this.date = date;
        this.present = present;
        this.late = late;
        this.notes = notes;
        this.timestamp = new Date();
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getClassId() {
        return classId;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public boolean isPresent() {
        return present;
    }

    public void setPresent(boolean present) {
        this.present = present;
    }

    public boolean isLate() {
        return late;
    }

    public void setLate(boolean late) {
        this.late = late;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }
}
