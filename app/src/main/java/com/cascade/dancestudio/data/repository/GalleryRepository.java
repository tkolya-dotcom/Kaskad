package com.cascade.dancestudio.data.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.cascade.dancestudio.data.model.GalleryMedia;
import com.cascade.dancestudio.data.model.GalleryStats;
import com.cascade.dancestudio.data.model.GalleryUploadRequest;
import com.cascade.dancestudio.data.remote.GalleryApi;
import com.cascade.dancestudio.data.remote.GalleryClient;
import com.cascade.dancestudio.data.remote.SupabaseClient;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import java.io.File;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class GalleryRepository {

    private final GalleryApi galleryApi; // For alice.korneo.ru server (uploads)
    private final com.cascade.dancestudio.data.remote.DatabaseApi supabaseApi; // For Supabase (metadata)

    @Inject
    public GalleryRepository(GalleryClient galleryClient, SupabaseClient supabaseClient) {
        this.galleryApi = galleryClient.getGalleryApi();
        this.supabaseApi = supabaseClient.getDatabaseApi();
    }

    public LiveData<List<GalleryMedia>> getGalleryMedia(String search, String category, String type, int page, int limit) {
        MutableLiveData<List<GalleryMedia>> data = new MutableLiveData<>();
        // Use the existing getGallery method with studio_id and is_public parameters
        // For now, we'll use hardcoded values since the API method doesn't support all parameters
        String studioId = com.cascade.dancestudio.utils.Constants.KASKAD_STUDIO_ID;
        Boolean isPublic = true; // Assuming we want public gallery items

        supabaseApi.getGallery(studioId, isPublic).enqueue(new Callback<List<com.cascade.dancestudio.data.remote.dto.BusinessModels.GalleryItem>>() {
            @Override
            public void onResponse(Call<List<com.cascade.dancestudio.data.remote.dto.BusinessModels.GalleryItem>> call, Response<List<com.cascade.dancestudio.data.remote.dto.BusinessModels.GalleryItem>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    // Convert GalleryItem to GalleryMedia if needed
                    // For now, we'll create a simple conversion
                    List<GalleryMedia> galleryMediaList = new java.util.ArrayList<>();
                    for (com.cascade.dancestudio.data.remote.dto.BusinessModels.GalleryItem item : response.body()) {
                        GalleryMedia media = new GalleryMedia();
                        // Map fields as needed - this is a basic mapping
                        media.setId(item.getId());
                        media.setTitle(item.getTitle());
                        media.setDescription(item.getDescription());
                        media.setFileUrl(item.getFileUrl());
                        media.setMediaType(item.getMediaType());
                        // Category is not available in GalleryItem, set to null or default
                        media.setCategory("General");
                        galleryMediaList.add(media);
                    }
                    data.setValue(galleryMediaList);
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<List<com.cascade.dancestudio.data.remote.dto.BusinessModels.GalleryItem>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<GalleryStats> getGalleryStats() {
        MutableLiveData<GalleryStats> data = new MutableLiveData<>();
        galleryApi.getGalleryStats().enqueue(new Callback<GalleryStats>() {
            @Override
            public void onResponse(Call<GalleryStats> call, Response<GalleryStats> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<GalleryStats> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<GalleryMedia> uploadMedia(File file, GalleryUploadRequest request) {
        MutableLiveData<GalleryMedia> data = new MutableLiveData<>();

        // Create multipart body
        RequestBody fileBody = RequestBody.create(MediaType.parse("multipart/form-data"), file);
        MultipartBody.Part filePart = MultipartBody.Part.createFormData("file", file.getName(), fileBody);

        RequestBody titleBody = RequestBody.create(MediaType.parse("text/plain"), request.getTitle());
        RequestBody descriptionBody = RequestBody.create(MediaType.parse("text/plain"), request.getDescription());
        RequestBody categoryBody = RequestBody.create(MediaType.parse("text/plain"), request.getCategory());
        RequestBody mediaTypeBody = RequestBody.create(MediaType.parse("text/plain"), request.getMediaType());
        RequestBody tagsBody = RequestBody.create(MediaType.parse("text/plain"), String.join(",", request.getTags()));
        RequestBody projectIdBody = RequestBody.create(MediaType.parse("text/plain"), com.cascade.dancestudio.utils.Constants.KASKAD_STUDIO_ID);

        galleryApi.uploadMedia(filePart, titleBody, descriptionBody, categoryBody, mediaTypeBody, tagsBody, projectIdBody)
            .enqueue(new Callback<GalleryMedia>() {
                @Override
                public void onResponse(Call<GalleryMedia> call, Response<GalleryMedia> response) {
                    if (response.isSuccessful()) {
                        data.setValue(response.body());
                    } else {
                        data.setValue(null);
                    }
                }

                @Override
                public void onFailure(Call<GalleryMedia> call, Throwable t) {
                    data.setValue(null);
                }
            });

        return data;
    }

    public LiveData<Boolean> deleteMedia(String mediaId) {
        MutableLiveData<Boolean> data = new MutableLiveData<>();
        galleryApi.deleteMedia(mediaId).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                data.setValue(response.isSuccessful());
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                data.setValue(false);
            }
        });
        return data;
    }

    public LiveData<Boolean> likeMedia(String mediaId) {
        MutableLiveData<Boolean> data = new MutableLiveData<>();
        galleryApi.likeMedia(mediaId).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                data.setValue(response.isSuccessful());
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                data.setValue(false);
            }
        });
        return data;
    }

    public LiveData<Boolean> unlikeMedia(String mediaId) {
        MutableLiveData<Boolean> data = new MutableLiveData<>();
        galleryApi.unlikeMedia(mediaId).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                data.setValue(response.isSuccessful());
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                data.setValue(false);
            }
        });
        return data;
    }
}
