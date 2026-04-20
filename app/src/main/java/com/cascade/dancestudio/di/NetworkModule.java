package com.cascade.dancestudio.di;

import com.cascade.dancestudio.data.remote.GalleryClient;
import com.cascade.dancestudio.data.remote.GalleryApi;
import com.cascade.dancestudio.data.remote.SupabaseClient;
import com.cascade.dancestudio.data.remote.AuthApi;
import com.cascade.dancestudio.data.remote.DatabaseApi;
import com.cascade.dancestudio.data.remote.AttendanceApi;
import com.cascade.dancestudio.data.repository.ChatRepository;
import com.cascade.dancestudio.data.repository.AuthRepository;
import com.cascade.dancestudio.data.repository.CalendarRepository;
import com.cascade.dancestudio.data.repository.StudioRepository;
import com.cascade.dancestudio.data.repository.ProfileRepository;
import com.cascade.dancestudio.data.repository.GalleryRepository;
import com.cascade.dancestudio.data.repository.DashboardRepository;
import com.cascade.dancestudio.data.repository.AttendanceRepository;
import com.cascade.dancestudio.utils.PreferencesManager;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import javax.inject.Singleton;
import android.content.Context;

@Module
@InstallIn(SingletonComponent.class)
public class NetworkModule {

    @Provides
    @Singleton
    public static GalleryClient provideGalleryClient() {
        return new GalleryClient();
    }

    @Provides
    @Singleton
    public static GalleryApi provideGalleryApi(GalleryClient galleryClient) {
        return galleryClient.getGalleryApi();
    }

    @Provides
    @Singleton
    public static AuthApi provideAuthApi(SupabaseClient supabaseClient) {
        return supabaseClient.getAuthApi();
    }

    @Provides
    @Singleton
    public static DatabaseApi provideDatabaseApi(SupabaseClient supabaseClient) {
        return supabaseClient.getDatabaseApi();
    }

    @Provides
    @Singleton
    public static AttendanceApi provideAttendanceApi(SupabaseClient supabaseClient) {
        return supabaseClient.getRetrofit().create(AttendanceApi.class);
    }

    @Provides
    @Singleton
    public static ChatRepository provideChatRepository(DatabaseApi databaseApi) {
        return new ChatRepository(databaseApi);
    }

    @Provides
    @Singleton
    public static PreferencesManager providePreferencesManager(@ApplicationContext Context context) {
        return new PreferencesManager(context);
    }

    @Provides
    @Singleton
    public static AuthRepository provideAuthRepository(AuthApi authApi, DatabaseApi databaseApi) {
        return new AuthRepository(authApi, databaseApi);
    }

    @Provides
    @Singleton
    public static CalendarRepository provideCalendarRepository(DatabaseApi databaseApi) {
        return new CalendarRepository(databaseApi);
    }

    @Provides
    @Singleton
    public static StudioRepository provideStudioRepository(DatabaseApi databaseApi) {
        return new StudioRepository(databaseApi);
    }

    @Provides
    @Singleton
    public static ProfileRepository provideProfileRepository(DatabaseApi databaseApi, PreferencesManager preferencesManager) {
        return new ProfileRepository(databaseApi, preferencesManager);
    }

    @Provides
    @Singleton
    public static GalleryRepository provideGalleryRepository(GalleryClient galleryClient, SupabaseClient supabaseClient) {
        return new GalleryRepository(galleryClient, supabaseClient);
    }

    @Provides
    @Singleton
    public static DashboardRepository provideDashboardRepository(DatabaseApi databaseApi) {
        return new DashboardRepository(databaseApi);
    }

    @Provides
    @Singleton
    public static AttendanceRepository provideAttendanceRepository(AttendanceApi attendanceApi, PreferencesManager preferencesManager) {
        return new AttendanceRepository(attendanceApi, preferencesManager);
    }
}
