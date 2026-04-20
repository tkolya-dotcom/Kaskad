package com.cascade.dancestudio.ui.viewmodel;

public class RecentActivity {
    private final String id;
    private final String type;
    private final String description;
    private final long timestamp;

    public RecentActivity(String id, String type, String description, long timestamp) {
        this.id = id;
        this.type = type;
        this.description = description;
        this.timestamp = timestamp;
    }

    
    public String getId() { return id; }
    public String getType() { return type; }
    public String getDescription() { return description; }
    public long getTimestamp() { return timestamp; }
}

