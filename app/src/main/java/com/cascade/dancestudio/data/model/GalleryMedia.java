package com.cascade.dancestudio.data.model;

import android.os.Parcelable;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@Entity(tableName = "gallery_media")
public class GalleryMedia implements Parcelable {
    @PrimaryKey
    @SerializedName("id")
    public String id;

    @SerializedName("title")
    public String title;

    @SerializedName("description")
    public String description;

    @SerializedName("category")
    public String category; // "performance", "training", "class", "event"

    @SerializedName("media_type")
    public String mediaType; // "photo", "video"

    @SerializedName("file_url")
    public String fileUrl;

    @SerializedName("thumbnail_url")
    public String thumbnailUrl;

    @SerializedName("author_id")
    public String authorId;

    @SerializedName("author_name")
    public String authorName;

    @SerializedName("created_at")
    public String createdAt;

    @SerializedName("updated_at")
    public String updatedAt;

    @SerializedName("likes_count")
    public int likesCount;

    @SerializedName("views_count")
    public int viewsCount;

    @SerializedName("comments_count")
    public int commentsCount;

    @SerializedName("is_approved")
    public boolean isApproved;

    @SerializedName("tags")
    public List<String> tags;

    public GalleryMedia() {}

    protected GalleryMedia(android.os.Parcel in) {
        id = in.readString();
        title = in.readString();
        description = in.readString();
        category = in.readString();
        mediaType = in.readString();
        fileUrl = in.readString();
        thumbnailUrl = in.readString();
        authorId = in.readString();
        authorName = in.readString();
        createdAt = in.readString();
        updatedAt = in.readString();
        likesCount = in.readInt();
        viewsCount = in.readInt();
        commentsCount = in.readInt();
        isApproved = in.readByte() != 0;
        tags = in.createStringArrayList();
    }

    public static final Creator<GalleryMedia> CREATOR = new Creator<GalleryMedia>() {
        @Override
        public GalleryMedia createFromParcel(android.os.Parcel in) {
            return new GalleryMedia(in);
        }

        @Override
        public GalleryMedia[] newArray(int size) {
            return new GalleryMedia[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(android.os.Parcel dest, int flags) {
        dest.writeString(id);
        dest.writeString(title);
        dest.writeString(description);
        dest.writeString(category);
        dest.writeString(mediaType);
        dest.writeString(fileUrl);
        dest.writeString(thumbnailUrl);
        dest.writeString(authorId);
        dest.writeString(authorName);
        dest.writeString(createdAt);
        dest.writeString(updatedAt);
        dest.writeInt(likesCount);
        dest.writeInt(viewsCount);
        dest.writeInt(commentsCount);
        dest.writeByte((byte) (isApproved ? 1 : 0));
        dest.writeStringList(tags);
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getMediaType() { return mediaType; }
    public void setMediaType(String mediaType) { this.mediaType = mediaType; }

    public String getFileUrl() { return fileUrl; }
    public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }

    public String getThumbnailUrl() { return thumbnailUrl; }
    public void setThumbnailUrl(String thumbnailUrl) { this.thumbnailUrl = thumbnailUrl; }

    public String getAuthorId() { return authorId; }
    public void setAuthorId(String authorId) { this.authorId = authorId; }

    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }

    public int getLikesCount() { return likesCount; }
    public void setLikesCount(int likesCount) { this.likesCount = likesCount; }

    public int getViewsCount() { return viewsCount; }
    public void setViewsCount(int viewsCount) { this.viewsCount = viewsCount; }

    public int getCommentsCount() { return commentsCount; }
    public void setCommentsCount(int commentsCount) { this.commentsCount = commentsCount; }

    public boolean isApproved() { return isApproved; }
    public void setApproved(boolean approved) { isApproved = approved; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }
}
