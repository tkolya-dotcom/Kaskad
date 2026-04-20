package com.cascade.dancestudio.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class Badge {
    @SerializedName("id")
    private String id;

    @SerializedName("name")
    private String name;

    @SerializedName("description")
    private String description;

    @SerializedName("image_url")
    private String imageUrl;

    @SerializedName("is_earned")
    private boolean isEarned;

    @SerializedName("earned_date")
    private long earnedDate;

    public Badge() {}

    public Badge(String id, String name, String description, String imageUrl, boolean isEarned, long earnedDate) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.imageUrl = imageUrl;
        this.isEarned = isEarned;
        this.earnedDate = earnedDate;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public boolean isEarned() { return isEarned; }
    public void setEarned(boolean earned) { isEarned = earned; }

    public long getEarnedDate() { return earnedDate; }
    public void setEarnedDate(long earnedDate) { this.earnedDate = earnedDate; }
}


