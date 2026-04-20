package com.cascade.dancestudio.ui.viewmodel;

public class StudioStats {
    private final int totalUsers;
    private final int activeUsers;
    private final int totalClasses;
    private final double totalRevenue;
    private final int childrenCount;
    private final int parentsCount;
    private final int teachersCount;

    public StudioStats(int totalUsers, int activeUsers, int totalClasses, double totalRevenue, 
                      int childrenCount, int parentsCount, int teachersCount) {
        this.totalUsers = totalUsers;
        this.activeUsers = activeUsers;
        this.totalClasses = totalClasses;
        this.totalRevenue = totalRevenue;
        this.childrenCount = childrenCount;
        this.parentsCount = parentsCount;
        this.teachersCount = teachersCount;
    }

    
    public int getTotalUsers() { return totalUsers; }
    public int getActiveUsers() { return activeUsers; }
    public int getTotalClasses() { return totalClasses; }
    public double getTotalRevenue() { return totalRevenue; }
    public int getChildrenCount() { return childrenCount; }
    public int getParentsCount() { return parentsCount; }
    public int getTeachersCount() { return teachersCount; }
}

