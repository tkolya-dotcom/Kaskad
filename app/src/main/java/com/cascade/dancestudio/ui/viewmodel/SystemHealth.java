package com.cascade.dancestudio.ui.viewmodel;

public class SystemHealth {
    private final boolean isHealthy;
    private final String databaseStatus;
    private final String apiStatus;
    private final String storageStatus;

    public SystemHealth(boolean isHealthy, String databaseStatus, String apiStatus, String storageStatus) {
        this.isHealthy = isHealthy;
        this.databaseStatus = databaseStatus;
        this.apiStatus = apiStatus;
        this.storageStatus = storageStatus;
    }

    
    public boolean isHealthy() { return isHealthy; }
    public String getDatabaseStatus() { return databaseStatus; }
    public String getApiStatus() { return apiStatus; }
    public String getStorageStatus() { return storageStatus; }
}

