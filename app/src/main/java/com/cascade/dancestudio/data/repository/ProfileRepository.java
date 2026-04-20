package com.cascade.dancestudio.data.repository;

import com.cascade.dancestudio.utils.PreferencesManager;
import com.cascade.dancestudio.data.remote.DatabaseApi;
import com.cascade.dancestudio.data.remote.dto.Profile;
import com.cascade.dancestudio.data.remote.dto.User;
import com.cascade.dancestudio.ui.viewmodel.ChildProfile;

import java.util.List;
import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import javax.inject.Inject;

public class ProfileRepository {

    private final DatabaseApi databaseApi;
    private final PreferencesManager preferencesManager;

    @Inject
    public ProfileRepository(DatabaseApi databaseApi, PreferencesManager preferencesManager) {
        this.databaseApi = databaseApi;
        this.preferencesManager = preferencesManager;
    }

    public void getUserProfile(ProfileCallback<User> callback) {
        String userId = preferencesManager.getUserId();
        String userEmail = preferencesManager.getUserEmail();
        if (userId == null) {
            callback.onError(new Exception("User not logged in"));
            return;
        }

        // First try to get profile by user ID
        Call<List<Profile>> call = databaseApi.getCurrentUserProfile("eq." + userId);
        call.enqueue(new Callback<List<Profile>>() {
            @Override
            public void onResponse(Call<List<Profile>> call, Response<List<Profile>> response) {
                if (response.isSuccessful() && response.body() != null && !response.body().isEmpty()) {
                    Profile profile = response.body().get(0);
                    // Convert Profile to User
                    User user = new User();
                    user.setId(profile.getId());
                    user.setStudioId(profile.getStudioId());
                    user.setEmail(profile.getEmail());
                    user.setName(profile.getFullName());
                    user.setAvatarUrl(profile.getAvatarUrl());
                    user.setRole(profile.getRole());
                    user.setPhone(profile.getPhone());
                    user.setSuperAdmin(profile.isSuperAdmin());
                    callback.onSuccess(user);
                } else {
                    // If profile not found by ID, try by email (case-insensitive)
                    if (userEmail != null) {
                        Call<List<Profile>> emailCall = databaseApi.getProfiles("*", null, null);
                        emailCall.enqueue(new Callback<List<Profile>>() {
                            @Override
                            public void onResponse(Call<List<Profile>> call, Response<List<Profile>> response) {
                                if (response.isSuccessful() && response.body() != null) {
                                    // Find profile with matching email (case-insensitive)
                                    for (Profile profile : response.body()) {
                                        if (profile.getEmail() != null &&
                                            profile.getEmail().equalsIgnoreCase(userEmail)) {
                                            // Convert Profile to User
                                            User user = new User();
                                            user.setId(profile.getId());
                                            user.setStudioId(profile.getStudioId());
                                            user.setEmail(profile.getEmail());
                                            user.setName(profile.getFullName());
                                            user.setAvatarUrl(profile.getAvatarUrl());
                                            user.setRole(profile.getRole());
                                            user.setPhone(profile.getPhone());
                                            user.setSuperAdmin(profile.isSuperAdmin());
                                            callback.onSuccess(user);
                                            return;
                                        }
                                    }
                                }
                                callback.onError(new Exception("Failed to get user profile: " + response.message()));
                            }

                            @Override
                            public void onFailure(Call<List<Profile>> call, Throwable t) {
                                callback.onError(new Exception(t));
                            }
                        });
                    } else {
                        callback.onError(new Exception("Failed to get user profile: " + response.message()));
                    }
                }
            }

            @Override
            public void onFailure(Call<List<Profile>> call, Throwable t) {
                callback.onError(new Exception(t));
            }
        });
    }

    public void getChildrenProfiles(ProfileCallback<List<ChildProfile>> callback) {
        try {
            List<ChildProfile> mockChildren = new ArrayList<>();
            mockChildren.add(new ChildProfile(
                "1",
                "Anna",
                "Smith",
                null,
                3,
                7,
                14,
                250
            ));
            mockChildren.add(new ChildProfile(
                "2",
                "John",
                "Doe",
                null,
                2,
                3,
                5,
                120
            ));
            callback.onSuccess(mockChildren);
        } catch (Exception e) {
            callback.onError(e);
        }
    }

    public interface ProfileCallback<T> {
        void onSuccess(T result);
        void onError(Exception error);
    }
}

