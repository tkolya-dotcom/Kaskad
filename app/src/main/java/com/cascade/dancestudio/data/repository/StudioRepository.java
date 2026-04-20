package com.cascade.dancestudio.data.repository;

import com.cascade.dancestudio.data.remote.DatabaseApi;
import com.cascade.dancestudio.data.remote.dto.Studio;
import com.cascade.dancestudio.utils.Constants;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

import okhttp3.Request;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

@Singleton
public class StudioRepository {

    private final DatabaseApi databaseApi;

    @Inject
    public StudioRepository(DatabaseApi databaseApi) {
        this.databaseApi = databaseApi;
    }

    public Call<List<Studio>> getStudios() {
        // For single studio mode, return only Kaskad studio
        Studio kaskadStudio = new Studio();
        kaskadStudio.setId(Constants.KASKAD_STUDIO_ID);
        kaskadStudio.setName(Constants.KASKAD_STUDIO_NAME);
        kaskadStudio.setDescription("Kaskad Dance Studio - Professional dance training");
        kaskadStudio.setSubscriptionPlan("premium");
        kaskadStudio.setActive(true);

        // Return a call that would return the single studio
        // Note: This is a simplified implementation for single studio mode
        return new Call<List<Studio>>() {
            @Override
            public retrofit2.Response<List<Studio>> execute() throws java.io.IOException {
                return retrofit2.Response.success(Arrays.asList(kaskadStudio));
            }

            @Override
            public void enqueue(retrofit2.Callback<List<Studio>> callback) {
                callback.onResponse(this, retrofit2.Response.success(Arrays.asList(kaskadStudio)));
            }

            @Override
            public boolean isExecuted() {
                return true;
            }

            @Override
            public void cancel() {}

            @Override
            public boolean isCanceled() {
                return false;
            }

            @Override
            public Call<List<Studio>> clone() {
                return this;
            }

            @Override
            public okhttp3.Request request() {
                return new okhttp3.Request.Builder().url("http://localhost").build();
            }
        };
    }

    public Call<Studio> createStudio(Studio studio) {
        // For single studio mode, only allow creating Kaskad studio if it doesn't exist
        if (!Constants.KASKAD_STUDIO_ID.equals(studio.getId())) {
            studio.setId(Constants.KASKAD_STUDIO_ID);
            studio.setName(Constants.KASKAD_STUDIO_NAME);
        }
        return databaseApi.createStudio(studio);
    }
}
