package com.cascade.dancestudio.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class Game {
    @SerializedName("id")
    private String id;

    @SerializedName("name")
    private String name;

    @SerializedName("description")
    private String description;

    @SerializedName("image_url")
    private String imageUrl;

    @SerializedName("completion_percentage")
    private double completionPercentage;

    @SerializedName("points")
    private int points;

    @SerializedName("is_unlocked")
    private boolean isUnlocked;

    public Game() {}

    public Game(String id, String name, String description, String imageUrl,
                double completionPercentage, int points, boolean isUnlocked) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.imageUrl = imageUrl;
        this.completionPercentage = completionPercentage;
        this.points = points;
        this.isUnlocked = isUnlocked;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public double getCompletionPercentage() { return completionPercentage; }
    public void setCompletionPercentage(double completionPercentage) { this.completionPercentage = completionPercentage; }

    public int getPoints() { return points; }
    public void setPoints(int points) { this.points = points; }

    public boolean isUnlocked() { return isUnlocked; }
    public void setUnlocked(boolean unlocked) { isUnlocked = unlocked; }
}


