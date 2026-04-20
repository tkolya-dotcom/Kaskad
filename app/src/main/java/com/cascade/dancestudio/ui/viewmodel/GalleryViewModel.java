package com.cascade.dancestudio.ui.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.cascade.dancestudio.data.model.GalleryMedia;
import com.cascade.dancestudio.data.model.GalleryStats;
import com.cascade.dancestudio.data.model.GalleryUploadRequest;
import com.cascade.dancestudio.data.repository.GalleryRepository;
import java.io.File;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class GalleryViewModel extends AndroidViewModel {

    private GalleryRepository galleryRepository;

    // LiveData for gallery data
    private final MutableLiveData<String> searchQuery = new MutableLiveData<>("");
    private final MutableLiveData<String> selectedCategory = new MutableLiveData<>("");
    private final MutableLiveData<String> selectedType = new MutableLiveData<>("");
    private final MutableLiveData<Integer> currentPage = new MutableLiveData<>(1);
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);
    private final MutableLiveData<String> error = new MutableLiveData<>();

    // Combined LiveData for gallery media
    public LiveData<List<GalleryMedia>> galleryMedia;

    // Gallery stats
    public LiveData<GalleryStats> galleryStats;

    // Upload result
    private final MutableLiveData<GalleryMedia> uploadResult = new MutableLiveData<>();
    private final MutableLiveData<Boolean> deleteResult = new MutableLiveData<>();
    private final MutableLiveData<Boolean> likeResult = new MutableLiveData<>();

    @Inject
    public GalleryViewModel(Application application, GalleryRepository galleryRepository) {
        super(application);
        this.galleryRepository = galleryRepository;
        this.galleryStats = galleryRepository.getGalleryStats();
        this.galleryMedia = Transformations.switchMap(
            combineSearchParams(),
            params -> {
                isLoading.setValue(true);
                return Transformations.map(
                    galleryRepository.getGalleryMedia(
                        params.search, params.category, params.type, params.page, 20
                    ),
                    media -> {
                        isLoading.setValue(false);
                        return media;
                    }
                );
            }
        );
    }

    // Search and filter methods
    public void setSearchQuery(String query) {
        searchQuery.setValue(query);
        currentPage.setValue(1); // Reset to first page on search
    }

    public void setCategory(String category) {
        selectedCategory.setValue(category);
        currentPage.setValue(1);
    }

    public void setType(String type) {
        selectedType.setValue(type);
        currentPage.setValue(1);
    }

    public void loadNextPage() {
        Integer current = currentPage.getValue();
        if (current != null) {
            currentPage.setValue(current + 1);
        }
    }

    public void refresh() {
        currentPage.setValue(1);
    }

    // Upload media
    public LiveData<GalleryMedia> uploadMedia(File file, GalleryUploadRequest request) {
        isLoading.setValue(true);
        return Transformations.map(
            galleryRepository.uploadMedia(file, request),
            result -> {
                isLoading.setValue(false);
                uploadResult.setValue(result);
                return result;
            }
        );
    }

    // Delete media
    public LiveData<Boolean> deleteMedia(String mediaId) {
        return Transformations.map(
            galleryRepository.deleteMedia(mediaId),
            result -> {
                deleteResult.setValue(result);
                return result;
            }
        );
    }

    // Like/Unlike media
    public LiveData<Boolean> toggleLike(String mediaId, boolean isLiked) {
        return Transformations.map(
            isLiked ? galleryRepository.unlikeMedia(mediaId) : galleryRepository.likeMedia(mediaId),
            result -> {
                likeResult.setValue(result);
                return result;
            }
        );
    }

    // Getters for LiveData
    public LiveData<String> getSearchQuery() { return searchQuery; }
    public LiveData<String> getSelectedCategory() { return selectedCategory; }
    public LiveData<String> getSelectedType() { return selectedType; }
    public LiveData<Boolean> getIsLoading() { return isLoading; }
    public LiveData<String> getError() { return error; }
    public LiveData<GalleryMedia> getUploadResult() { return uploadResult; }
    public LiveData<Boolean> getDeleteResult() { return deleteResult; }
    public LiveData<Boolean> getLikeResult() { return likeResult; }

    // Helper class for combining search parameters
    private static class SearchParams {
        final String search;
        final String category;
        final String type;
        final int page;

        SearchParams(String search, String category, String type, int page) {
            this.search = search;
            this.category = category;
            this.type = type;
            this.page = page;
        }
    }

    private LiveData<SearchParams> combineSearchParams() {
        return Transformations.switchMap(searchQuery, search ->
            Transformations.switchMap(selectedCategory, category ->
                Transformations.switchMap(selectedType, type ->
                    Transformations.map(currentPage, page ->
                        new SearchParams(search, category, type, page)
                    )
                )
            )
        );
    }
}
