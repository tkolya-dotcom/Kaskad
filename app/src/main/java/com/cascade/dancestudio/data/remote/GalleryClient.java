package com.cascade.dancestudio.data.remote;

import com.cascade.dancestudio.utils.Constants;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import android.util.Base64;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class GalleryClient {

    private final OkHttpClient okHttpClient;
    private final Retrofit retrofit;
    private final GalleryApi galleryApi;

    @Inject
    public GalleryClient() {
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);

        // Create basic auth header
        String credentials = Constants.GALLERY_USERNAME + ":" + Constants.GALLERY_PASSWORD;
        String basicAuth = "Basic " + Base64.encodeToString(credentials.getBytes(), Base64.NO_WRAP);

        Interceptor authInterceptor = chain -> {
            okhttp3.Request originalRequest = chain.request();
            okhttp3.Request newRequest = originalRequest.newBuilder()
                .addHeader("Authorization", basicAuth)
                .addHeader("Content-Type", "application/json")
                .build();
            return chain.proceed(newRequest);
        };

        okHttpClient = new OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(loggingInterceptor)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build();

        Gson gson = new GsonBuilder()
            .setLenient()
            .create();

        retrofit = new Retrofit.Builder()
            .baseUrl(Constants.GALLERY_SERVER_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build();

        galleryApi = retrofit.create(GalleryApi.class);
    }

    public GalleryApi getGalleryApi() {
        return galleryApi;
    }

    public Retrofit getRetrofit() {
        return retrofit;
    }
}
