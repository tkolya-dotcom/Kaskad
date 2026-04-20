package com.cascade.dancestudio.data.remote;

import com.cascade.dancestudio.BuildConfig;
import com.cascade.dancestudio.data.local.PreferencesManager;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Singleton;


@Singleton
public class SupabaseClient {

    private final OkHttpClient okHttpClient;
    private final Retrofit retrofit;
    private final AuthApi authApi;
    private final DatabaseApi databaseApi;
    private final PreferencesManager preferencesManager;

    @Inject
    public SupabaseClient(PreferencesManager preferencesManager) {
        this.preferencesManager = preferencesManager;
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(BuildConfig.DEBUG ?
            HttpLoggingInterceptor.Level.BODY :
            HttpLoggingInterceptor.Level.NONE);

        Interceptor authInterceptor = chain -> {
            okhttp3.Request originalRequest = chain.request();
            okhttp3.HttpUrl url = originalRequest.url().newBuilder()
                .addQueryParameter("apikey", BuildConfig.SUPABASE_ANON_KEY)
                .build();

            // Use access token if available, otherwise fallback to anon key
            String authToken = preferencesManager.getAccessToken();
            if (authToken == null) {
                authToken = BuildConfig.SUPABASE_ANON_KEY;
            }

            okhttp3.Request newRequest = originalRequest.newBuilder()
                .url(url)
                .addHeader("Authorization", "Bearer " + authToken)
                .addHeader("Content-Type", "application/json")
                .addHeader("apikey", BuildConfig.SUPABASE_ANON_KEY)
                .build();

            return chain.proceed(newRequest);
        };

        okHttpClient = new OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(loggingInterceptor)
            .build();

        Gson gson = new GsonBuilder()
            .setLenient()
            .create();

        retrofit = new Retrofit.Builder()
            .baseUrl(BuildConfig.SUPABASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build();

        authApi = retrofit.create(AuthApi.class);
        databaseApi = retrofit.create(DatabaseApi.class);
    }

    public AuthApi getAuthApi() {
        return authApi;
    }

    public DatabaseApi getDatabaseApi() {
        return databaseApi;
    }

    public Retrofit getRetrofit() {
        return retrofit;
    }
}


