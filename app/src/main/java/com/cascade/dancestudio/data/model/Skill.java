package com.cascade.dancestudio.data.model;

public class Skill {
    private String id;
    private String name;
    private int level;
    private int progress;
    private String description;
    private String categoryId;
    private String icon;

    public Skill() {
        // Default constructor for Firebase
    }

    public Skill(String id, String name, int level, int progress, String description, String categoryId, String icon) {
        this.id = id;
        this.name = name;
        this.level = level;
        this.progress = progress;
        this.description = description;
        this.categoryId = categoryId;
        this.icon = icon;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getProgress() {
        return progress;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }
}
