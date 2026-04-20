package com.cascade.dancestudio.data.remote.dto;

/**
 * Data model for class information
 */
public class ClassItem {
    private String id;
    private String name;
    private String time;
    private int studentCount;
    private String instructorName;
    private String room;

    public ClassItem() {
    }

    public ClassItem(String id, String name, String time, int studentCount, String instructorName, String room) {
        this.id = id;
        this.name = name;
        this.time = time;
        this.studentCount = studentCount;
        this.instructorName = instructorName;
        this.room = room;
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

    public int getStudentCount() {
        return studentCount;
    }

    public void setStudentCount(int studentCount) {
        this.studentCount = studentCount;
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
}
