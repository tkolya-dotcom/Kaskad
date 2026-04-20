package com.cascade.dancestudio.data.remote;

import com.cascade.dancestudio.data.model.GalleryMedia;
import com.cascade.dancestudio.data.model.GalleryStats;
import com.cascade.dancestudio.data.model.GalleryUploadRequest;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.*;
import java.util.List;

public interface GalleryApi {

    @GET("gallery")
    Call<List<GalleryMedia>> getGalleryMedia(
        @Query("search") String search,
        @Query("category") String category,
        @Query("type") String type,
        @Query("page") int page,
        @Query("limit") int limit
    );

    @GET("gallery/stats")
    Call<GalleryStats> getGalleryStats();

    @GET("gallery/{id}")
    Call<GalleryMedia> getGalleryMediaById(@Path("id") String id);

    @Multipart
    @POST("gallery/upload")
    Call<GalleryMedia> uploadMedia(
        @Part MultipartBody.Part file,
        @Part("title") RequestBody title,
        @Part("description") RequestBody description,
        @Part("category") RequestBody category,
        @Part("media_type") RequestBody mediaType,
        @Part("tags") RequestBody tags,
        @Part("project_id") RequestBody projectId
    );

    @PUT("gallery/{id}")
    Call<GalleryMedia> updateMedia(
        @Path("id") String id,
        @Body GalleryUploadRequest request
    );

    @DELETE("gallery/{id}")
    Call<Void> deleteMedia(@Path("id") String id);

    @POST("gallery/{id}/like")
    Call<Void> likeMedia(@Path("id") String id);

    @DELETE("gallery/{id}/like")
    Call<Void> unlikeMedia(@Path("id") String id);

    @POST("gallery/{id}/comment")
    Call<Void> addComment(
        @Path("id") String id,
        @Body CommentRequest comment
    );

    @GET("gallery/{id}/comments")
    Call<List<Comment>> getComments(@Path("id") String id);

    class CommentRequest {
        public String text;

        public CommentRequest(String text) {
            this.text = text;
        }
    }

    class Comment {
        public String id;
        public String text;
        public String authorId;
        public String authorName;
        public String createdAt;
    }
}
