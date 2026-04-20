package com.cascade.dancestudio.data.model;

public class StudioStats {
    private int totalUsers;
    private int activeUsers;
    private int totalClasses;
    private float totalRevenue;
    private int childrenCount;
    private int parentsCount;
    private int teachersCount;
    private String subscriptionPlan;
    private boolean isActive;

    public StudioStats() {
    }

    public StudioStats(int totalUsers, int activeUsers, int totalClasses, float totalRevenue,
                      int childrenCount, int parentsCount, int teachersCount,
                      String subscriptionPlan, boolean isActive) {
        this.totalUsers = totalUsers;
        this.activeUsers = activeUsers;
        this.totalClasses = totalClasses;
        this.totalRevenue = totalRevenue;
        this.childrenCount = childrenCount;
        this.parentsCount = parentsCount;
        this.teachersCount = teachersCount;
        this.subscriptionPlan = subscriptionPlan;
        this.isActive = isActive;
    }

    // Getters and setters
    public int getTotalUsers() { return totalUsers; }
    public void setTotalUsers(int totalUsers) { this.totalUsers = totalUsers; }

    public int getActiveUsers() { return activeUsers; }
    public void setActiveUsers(int activeUsers) { this.activeUsers = activeUsers; }

    public int getTotalClasses() { return totalClasses; }
    public void setTotalClasses(int totalClasses) { this.totalClasses = totalClasses; }

    public float getTotalRevenue() { return totalRevenue; }
    public void setTotalRevenue(float totalRevenue) { this.totalRevenue = totalRevenue; }

    public int getChildrenCount() { return childrenCount; }
    public void setChildrenCount(int childrenCount) { this.childrenCount = childrenCount; }

    public int getParentsCount() { return parentsCount; }
    public void setParentsCount(int parentsCount) { this.parentsCount = parentsCount; }

    public int getTeachersCount() { return teachersCount; }
    public void setTeachersCount(int teachersCount) { this.teachersCount = teachersCount; }

    public String getSubscriptionPlan() { return subscriptionPlan; }
    public void setSubscriptionPlan(String subscriptionPlan) { this.subscriptionPlan = subscriptionPlan; }

    public boolean isIsActive() { return isActive; }
    public void setIsActive(boolean isActive) { this.isActive = isActive; }
}
