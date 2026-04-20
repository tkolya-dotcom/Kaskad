package com.cascade.dancestudio.data.model;

/**
 * Data model for news items
 */
public class NewsItem {
    private String title;
    private String content;
    private String sourceUrl;
    private String imageUrl;

    public NewsItem() {}

    public NewsItem(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public NewsItem(String title, String content, String sourceUrl, String imageUrl) {
        this.title = title;
        this.content = content;
        this.sourceUrl = sourceUrl;
        this.imageUrl = imageUrl;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getSourceUrl() { return sourceUrl; }
    public void setSourceUrl(String sourceUrl) { this.sourceUrl = sourceUrl; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}
