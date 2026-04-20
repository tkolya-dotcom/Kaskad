package com.cascade.dancestudio.data.model;

public class StudentAttendance {
    private String studentName;
    private String groupName;
    private int totalLessons;
    private int presentCount;
    private int lateCount;
    private int absentCount;
    private double attendancePercent;

    public StudentAttendance() {
    }

    public StudentAttendance(String studentName, String groupName, int totalLessons,
                           int presentCount, int lateCount, int absentCount) {
        this.studentName = studentName;
        this.groupName = groupName;
        this.totalLessons = totalLessons;
        this.presentCount = presentCount;
        this.lateCount = lateCount;
        this.absentCount = absentCount;
        this.attendancePercent = totalLessons > 0 ? (double) presentCount / totalLessons * 100 : 0;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public int getTotalLessons() {
        return totalLessons;
    }

    public void setTotalLessons(int totalLessons) {
        this.totalLessons = totalLessons;
        updateAttendancePercent();
    }

    public int getPresentCount() {
        return presentCount;
    }

    public void setPresentCount(int presentCount) {
        this.presentCount = presentCount;
        updateAttendancePercent();
    }

    public int getLateCount() {
        return lateCount;
    }

    public void setLateCount(int lateCount) {
        this.lateCount = lateCount;
    }

    public int getAbsentCount() {
        return absentCount;
    }

    public void setAbsentCount(int absentCount) {
        this.absentCount = absentCount;
    }

    public double getAttendancePercent() {
        return attendancePercent;
    }

    private void updateAttendancePercent() {
        this.attendancePercent = totalLessons > 0 ? (double) presentCount / totalLessons * 100 : 0;
    }
}
