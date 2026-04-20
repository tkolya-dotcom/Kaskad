package com.cascade.dancestudio.data.model;

public class GalleryStats {
    private int totalPhotos;
    private int totalVideos;
    private int totalLikes;
    private int totalComments;
    private int totalViews;

    public GalleryStats() {}

    public GalleryStats(int totalPhotos, int totalVideos, int totalLikes, int totalComments, int totalViews) {
        this.totalPhotos = totalPhotos;
        this.totalVideos = totalVideos;
        this.totalLikes = totalLikes;
        this.totalComments = totalComments;
        this.totalViews = totalViews;
    }

    public int getTotalPhotos() {
        return totalPhotos;
    }

    public void setTotalPhotos(int totalPhotos) {
        this.totalPhotos = totalPhotos;
    }

    public int getTotalVideos() {
        return totalVideos;
    }

    public void setTotalVideos(int totalVideos) {
        this.totalVideos = totalVideos;
    }

    public int getTotalLikes() {
        return totalLikes;
    }

    public void setTotalLikes(int totalLikes) {
        this.totalLikes = totalLikes;
    }

    public int getTotalComments() {
        return totalComments;
    }

    public void setTotalComments(int totalComments) {
        this.totalComments = totalComments;
    }

    public int getTotalViews() {
        return totalViews;
    }

    public void setTotalViews(int totalViews) {
        this.totalViews = totalViews;
    }
}
