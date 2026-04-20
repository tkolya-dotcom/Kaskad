package com.cascade.dancestudio.ui.viewmodel;

public class ChildProfile {
    private final String id;
    private final String firstName;
    private final String lastName;
    private final String avatarUrl;
    private final int skillLevel;
    private final int currentStreak;
    private final int longestStreak;
    private final int totalPoints;
    
    public ChildProfile(String id, String firstName, String lastName, String avatarUrl, 
                       int skillLevel, int currentStreak, int longestStreak, int totalPoints) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.avatarUrl = avatarUrl;
        this.skillLevel = skillLevel;
        this.currentStreak = currentStreak;
        this.longestStreak = longestStreak;
        this.totalPoints = totalPoints;
    }
    
    
    public String getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getAvatarUrl() { return avatarUrl; }
    public int getSkillLevel() { return skillLevel; }
    public int getCurrentStreak() { return currentStreak; }
    public int getLongestStreak() { return longestStreak; }
    public int getTotalPoints() { return totalPoints; }
}

