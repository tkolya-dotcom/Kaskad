package com.cascade.dancestudio.games.data.models;

/**
 * Модель результата игры
 */
public class GameResult {
    private String gameId;
    private int score;
    private long timestamp;
    private boolean isNewHighScore;
    private String playerId;

    public GameResult() {
    }

    public GameResult(String gameId, int score, long timestamp, boolean isNewHighScore, String playerId) {
        this.gameId = gameId;
        this.score = score;
        this.timestamp = timestamp;
        this.isNewHighScore = isNewHighScore;
        this.playerId = playerId;
    }

    // Getters and setters
    public String getGameId() { return gameId; }
    public void setGameId(String gameId) { this.gameId = gameId; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    public boolean isNewHighScore() { return isNewHighScore; }
    public void setNewHighScore(boolean newHighScore) { isNewHighScore = newHighScore; }

    public String getPlayerId() { return playerId; }
    public void setPlayerId(String playerId) { this.playerId = playerId; }
}
