package com.cascade.dancestudio.data.remote.dto.messenger;

import com.google.gson.annotations.SerializedName;
import java.util.UUID;

/**
 * Data Transfer Object for Media entity
 * Represents files attached to messages (photos, videos, documents, etc.)
 */
public class MediaDto {
    @SerializedName("id")
    private UUID id;

    @SerializedName("message_id")
    private UUID messageId;

    @SerializedName("file_name")
    private String fileName;

    @SerializedName("file_url")
    private String fileUrl;

    @SerializedName("thumbnail_url")
    private String thumbnailUrl;

    @SerializedName("file_size")
    private Long fileSize;

    @SerializedName("mime_type")
    private String mimeType;

    @SerializedName("duration")
    private Integer duration; // For voice/video

    @SerializedName("width")
    private Integer width; // For images/videos

    @SerializedName("height")
    private Integer height;

    @SerializedName("uploaded_by")
    private UUID uploadedBy;

    @SerializedName("created_at")
    private String createdAt;

    @SerializedName("uploader_name")
    private String uploaderName;

    @SerializedName("uploader_avatar")
    private String uploaderAvatar;

    public MediaDto() {}

    public MediaDto(UUID id, UUID messageId, String fileName, String fileUrl, String thumbnailUrl,
                   Long fileSize, String mimeType, Integer duration, Integer width, Integer height,
                   UUID uploadedBy, String createdAt, String uploaderName, String uploaderAvatar) {
        this.id = id;
        this.messageId = messageId;
        this.fileName = fileName;
        this.fileUrl = fileUrl;
        this.thumbnailUrl = thumbnailUrl;
        this.fileSize = fileSize;
        this.mimeType = mimeType;
        this.duration = duration;
        this.width = width;
        this.height = height;
        this.uploadedBy = uploadedBy;
        this.createdAt = createdAt;
        this.uploaderName = uploaderName;
        this.uploaderAvatar = uploaderAvatar;
    }

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getMessageId() { return messageId; }
    public void setMessageId(UUID messageId) { this.messageId = messageId; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getFileUrl() { return fileUrl; }
    public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }

    public String getThumbnailUrl() { return thumbnailUrl; }
    public void setThumbnailUrl(String thumbnailUrl) { this.thumbnailUrl = thumbnailUrl; }

    public Long getFileSize() { return fileSize; }
    public void setFileSize(Long fileSize) { this.fileSize = fileSize; }

    public String getMimeType() { return mimeType; }
    public void setMimeType(String mimeType) { this.mimeType = mimeType; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public Integer getWidth() { return width; }
    public void setWidth(Integer width) { this.width = width; }

    public Integer getHeight() { return height; }
    public void setHeight(Integer height) { this.height = height; }

    public UUID getUploadedBy() { return uploadedBy; }
    public void setUploadedBy(UUID uploadedBy) { this.uploadedBy = uploadedBy; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUploaderName() { return uploaderName; }
    public void setUploaderName(String uploaderName) { this.uploaderName = uploaderName; }

    public String getUploaderAvatar() { return uploaderAvatar; }
    public void setUploaderAvatar(String uploaderAvatar) { this.uploaderAvatar = uploaderAvatar; }
}
