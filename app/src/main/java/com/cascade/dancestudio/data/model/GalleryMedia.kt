package com.cascade.dancestudio.data.model

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "gallery_media")
data class GalleryMedia(
    @PrimaryKey
    @SerializedName("id")
    val id: String,

    @SerializedName("title")
    val title: String,

    @SerializedName("description")
    val description: String,

    @SerializedName("category")
    val category: String, // "performance", "training", "class", "event"

    @SerializedName("media_type")
    val mediaType: String, // "photo", "video"

    @SerializedName("file_url")
    val fileUrl: String,

    @SerializedName("thumbnail_url")
    val thumbnailUrl: String? = null,

    @SerializedName("author_id")
    val authorId: String,

    @SerializedName("author_name")
    val authorName: String,

    @SerializedName("created_at")
    val createdAt: String,

    @SerializedName("updated_at")
    val updatedAt: String,

    @SerializedName("likes_count")
    val likesCount: Int = 0,

    @SerializedName("views_count")
    val viewsCount: Int = 0,

    @SerializedName("comments_count")
    val commentsCount: Int = 0,

    @SerializedName("is_approved")
    val isApproved: Boolean = false,

    @SerializedName("tags")
    val tags: List<String> = emptyList()
) : Parcelable

@Parcelize
data class GalleryStats(
    @SerializedName("total_photos")
    val totalPhotos: Int = 0,

    @SerializedName("total_videos")
    val totalVideos: Int = 0,

    @SerializedName("total_likes")
    val totalLikes: Int = 0,

    @SerializedName("total_comments")
    val totalComments: Int = 0,

    @SerializedName("total_views")
    val totalViews: Int = 0
) : Parcelable

@Parcelize
data class GalleryUploadRequest(
    @SerializedName("title")
    val title: String,

    @SerializedName("description")
    val description: String,

    @SerializedName("category")
    val category: String,

    @SerializedName("media_type")
    val mediaType: String,

    @SerializedName("tags")
    val tags: List<String> = emptyList()
) : Parcelable

enum class MediaCategory(val displayName: String) {
    PERFORMANCE("Выступление"),
    TRAINING("Обучение"),
    CLASS("Занятие"),
    EVENT("Мероприятие");

    companion object {
        fun fromDisplayName(displayName: String): MediaCategory? {
            return values().find { it.displayName == displayName }
        }
    }
}

enum class MediaType(val displayName: String) {
    PHOTO("Фото"),
    VIDEO("Видео");

    companion object {
        fun fromDisplayName(displayName: String): MediaType? {
            return values().find { it.displayName == displayName }
        }
    }
}
