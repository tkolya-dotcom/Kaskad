package com.cascade.dancestudio.data.model;

public class SystemHealth {
    private boolean healthy;
    private String databaseStatus;
    private String apiStatus;
    private String storageStatus;

    public SystemHealth() {
    }

    public SystemHealth(boolean healthy, String databaseStatus, String apiStatus, String storageStatus) {
        this.healthy = healthy;
        this.databaseStatus = databaseStatus;
        this.apiStatus = apiStatus;
        this.storageStatus = storageStatus;
    }

    // Getters and setters
    public boolean isHealthy() { return healthy; }
    public void setHealthy(boolean healthy) { this.healthy = healthy; }

    public String getDatabaseStatus() { return databaseStatus; }
    public void setDatabaseStatus(String databaseStatus) { this.databaseStatus = databaseStatus; }

    public String getApiStatus() { return apiStatus; }
    public void setApiStatus(String apiStatus) { this.apiStatus = apiStatus; }

    public String getStorageStatus() { return storageStatus; }
    public void setStorageStatus(String storageStatus) { this.storageStatus = storageStatus; }
}
