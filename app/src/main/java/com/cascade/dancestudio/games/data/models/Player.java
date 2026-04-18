package com.cascade.dancestudio.games.data.models;

/**
 * Модель игрока
 */
public class Player {
    private String id;
    private String name;
    private String avatarUrl;
    private int level;
    private int totalScore;
    private boolean isGuest;

    public Player() {
    }

    public Player(String id, String name, String avatarUrl, int level, int totalScore, boolean isGuest) {
        this.id = id;
        this.name = name;
        this.avatarUrl = avatarUrl;
        this.level = level;
        this.totalScore = totalScore;
        this.isGuest = isGuest;
    }

    /**
     * Создает гостевого игрока
     */
    public static Player guest() {
        return new Player("guest", "Гость", null, 1, 0, true);
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }

    public int getTotalScore() { return totalScore; }
    public void setTotalScore(int totalScore) { this.totalScore = totalScore; }

    public boolean isGuest() { return isGuest; }
    public void setGuest(boolean guest) { isGuest = guest; }
}
