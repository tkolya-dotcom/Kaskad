package com.cascade.dancestudio.data.model;

public class AttendanceSummary {
    private int totalStudents;
    private double averageAttendancePercent;
    private int presentToday;
    private int lateToday;
    private int absentToday;

    public AttendanceSummary() {
    }

    public AttendanceSummary(int totalStudents, double averageAttendancePercent, int presentToday, int lateToday, int absentToday) {
        this.totalStudents = totalStudents;
        this.averageAttendancePercent = averageAttendancePercent;
        this.presentToday = presentToday;
        this.lateToday = lateToday;
        this.absentToday = absentToday;
    }

    public int getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(int totalStudents) {
        this.totalStudents = totalStudents;
    }

    public double getAverageAttendancePercent() {
        return averageAttendancePercent;
    }

    public void setAverageAttendancePercent(double averageAttendancePercent) {
        this.averageAttendancePercent = averageAttendancePercent;
    }

    public int getPresentToday() {
        return presentToday;
    }

    public void setPresentToday(int presentToday) {
        this.presentToday = presentToday;
    }

    public int getLateToday() {
        return lateToday;
    }

    public void setLateToday(int lateToday) {
        this.lateToday = lateToday;
    }

    public int getAbsentToday() {
        return absentToday;
    }

    public void setAbsentToday(int absentToday) {
        this.absentToday = absentToday;
    }
}
