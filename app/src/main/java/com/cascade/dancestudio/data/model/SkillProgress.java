package com.cascade.dancestudio.data.model;

public class SkillProgress {
    private String name;
    private int level;
    private int progress; // 0-100
    private String description;

    public SkillProgress() {}

    public SkillProgress(String name, int level, int progress, String description) {
        this.name = name;
        this.level = level;
        this.progress = progress;
        this.description = description;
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
}
