package com.cascade.dancestudio.data.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class GalleryUploadRequest {
    @SerializedName("title")
    public String title;

    @SerializedName("description")
    public String description;

    @SerializedName("category")
    public String category;

    @SerializedName("media_type")
    public String mediaType;

    @SerializedName("tags")
    public List<String> tags;

    public GalleryUploadRequest() {}

    public GalleryUploadRequest(String title, String description, String category, String mediaType, List<String> tags) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.mediaType = mediaType;
        this.tags = tags;
    }

    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getMediaType() { return mediaType; }
    public void setMediaType(String mediaType) { this.mediaType = mediaType; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }
}
