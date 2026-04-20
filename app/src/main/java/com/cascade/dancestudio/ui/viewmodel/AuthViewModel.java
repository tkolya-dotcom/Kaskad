package com.cascade.dancestudio.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.cascade.dancestudio.data.local.PreferencesManager;
import com.cascade.dancestudio.data.remote.AuthApi;
import com.cascade.dancestudio.data.remote.DatabaseApi;
import com.cascade.dancestudio.data.remote.dto.AuthResponse;
import com.cascade.dancestudio.data.remote.dto.Profile;
import com.cascade.dancestudio.data.remote.dto.SignInRequest;
import com.cascade.dancestudio.data.remote.dto.SignUpRequest;
import com.cascade.dancestudio.data.remote.dto.User;
import com.cascade.dancestudio.data.remote.dto.Studio;
import com.cascade.dancestudio.utils.Constants;

import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

@HiltViewModel
public class AuthViewModel extends ViewModel {

    private final AuthApi authApi;
    private final DatabaseApi databaseApi;
    private final PreferencesManager preferencesManager;

    private final MutableLiveData<AuthState> _authState = new MutableLiveData<>();
    public LiveData<AuthState> authState = _authState;

    @Inject
    public AuthViewModel(AuthApi authApi, DatabaseApi databaseApi, PreferencesManager preferencesManager) {
        this.authApi = authApi;
        this.databaseApi = databaseApi;
       this.preferencesManager = preferencesManager;
    }

    public void signUp(SignUpRequest request) {
        _authState.setValue(new AuthState.Loading());

        authApi.signUp(request).enqueue(new Callback<AuthResponse>() {
            @Override
            public void onResponse(Call<AuthResponse> call, Response<AuthResponse> response) {
                if (response.isSuccessful()) {
                    AuthResponse authResponse = response.body();
                    if (authResponse != null) {
                        // Save user data to preferences
                        preferencesManager.saveAuthData(
                            authResponse.getAccessToken(),
                            authResponse.getRefreshToken(),
                            authResponse.getUser().getId(),
                            authResponse.getUser().getRole(),
                            Constants.KASKAD_STUDIO_ID
                        );
                        preferencesManager.saveUserData(
                            "User",
                            "User",
                            authResponse.getUser().getEmail(),
                            null
                        );

                        // Create user profile directly
                        createUserProfile(authResponse);
                    } else {
                        _authState.postValue(new AuthState.Error("Registration failed"));
                    }
                } else {
                    _authState.postValue(new AuthState.Error("Registration failed"));
                }
            }

            @Override
            public void onFailure(Call<AuthResponse> call, Throwable t) {
                _authState.postValue(new AuthState.Error(t.getMessage()));
            }
        });
    }

    private void createUserProfile(AuthResponse authResponse) {
        String role = authResponse.getUser().getRole() != null ? authResponse.getUser().getRole() : "child";

        if ("admin".equals(role) || "super_admin".equals(role)) {
            // Admin users should see all studios, so no specific studio ID
            Profile profile = new Profile();
            profile.setId(authResponse.getUser().getId());
            profile.setStudioId(null);
            profile.setEmail(authResponse.getUser().getEmail());
            profile.setFullName(authResponse.getUser().getFirstName() + " " + authResponse.getUser().getLastName());
            profile.setAvatarUrl(authResponse.getUser().getAvatarUrl());
            profile.setPhone(authResponse.getUser().getPhone());
            profile.setRole(role);

            // Save null studio ID for admin
            preferencesManager.saveStudioId(null);

            databaseApi.createProfile(profile).enqueue(new Callback<Profile>() {
                @Override
                public void onResponse(Call<Profile> call, Response<Profile> response) {
                    if (response.isSuccessful()) {
                        // Profile created successfully, get current auth state
                        User user = preferencesManager.getCurrentUser();
                        if (user != null) {
                            user.setStudioId(null); // Ensure admin has no studio ID
                            _authState.postValue(new AuthState.Success(user));
                        } else {
                            _authState.postValue(new AuthState.Error("Failed to get user data"));
                        }
                    } else {
                        _authState.postValue(new AuthState.Error("Profile creation failed"));
                    }
                }

                @Override
                public void onFailure(Call<Profile> call, Throwable t) {
                    _authState.postValue(new AuthState.Error("Profile creation failed: " + t.getMessage()));
                }
            });
        } else {
            // Non-admin users get assigned to Kaskad studio (hardcoded)
            String studioId = Constants.KASKAD_STUDIO_ID;

            // Create profile object from auth response
            Profile profile = new Profile();
            profile.setId(authResponse.getUser().getId());
            profile.setStudioId(studioId);
            profile.setEmail(authResponse.getUser().getEmail());
            profile.setFullName(authResponse.getUser().getFirstName() + " " + authResponse.getUser().getLastName());
            profile.setAvatarUrl(authResponse.getUser().getAvatarUrl());
            profile.setPhone(authResponse.getUser().getPhone());
            profile.setRole(role);

            // Save studio ID to preferences for future use
            preferencesManager.saveStudioId(studioId);

            databaseApi.createProfile(profile).enqueue(new Callback<Profile>() {
                @Override
                public void onResponse(Call<Profile> call, Response<Profile> response) {
                    if (response.isSuccessful()) {
                        // Profile created successfully, get current auth state
                        User user = preferencesManager.getCurrentUser();
                        if (user != null) {
                            _authState.postValue(new AuthState.Success(user));
                        } else {
                            _authState.postValue(new AuthState.Error("Failed to get user data"));
                        }
                    } else {
                        _authState.postValue(new AuthState.Error("Profile creation failed"));
                    }
                }

                @Override
                public void onFailure(Call<Profile> call, Throwable t) {
                    _authState.postValue(new AuthState.Error("Profile creation failed: " + t.getMessage()));
                }
            });
        }
    }

    private void registerUser(String accessToken) {
        authApi.registerUser("Bearer " + accessToken).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> registerResponse) {
                if (registerResponse.isSuccessful()) {
                    // User registration successful, get current auth state
                    User user = preferencesManager.getCurrentUser();
                    if (user != null) {
                        _authState.postValue(new AuthState.Success(user));
                    } else {
                        _authState.postValue(new AuthState.Error("Failed to get user data"));
                    }
                } else {
                    _authState.postValue(new AuthState.Error("User registration failed"));
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                _authState.postValue(new AuthState.Error("User registration failed: " + t.getMessage()));
            }
        });
    }

    public void signIn(SignInRequest request) {
        _authState.setValue(new AuthState.Loading());

        authApi.signIn(request).enqueue(new Callback<AuthResponse>() {
            @Override
            public void onResponse(Call<AuthResponse> call, Response<AuthResponse> response) {
                if (response.isSuccessful()) {
                    AuthResponse authResponse = response.body();
                    if (authResponse != null) {
                        // Save basic auth data first (without role)
                        preferencesManager.saveAuthData(
                            authResponse.getAccessToken(),
                            authResponse.getRefreshToken(),
                            authResponse.getUser().getId(),
                            null, // role will be fetched from profile
                            Constants.KASKAD_STUDIO_ID
                        );
                        preferencesManager.saveUserData(
                            "User",
                            "User",
                            authResponse.getUser().getEmail(),
                            null
                        );

                        // Fetch user profile to get the role
                        fetchUserProfile(authResponse.getUser().getId(), authResponse.getAccessToken());
                    } else {
                        _authState.postValue(new AuthState.Error("Login failed"));
                    }
                } else {
                    _authState.postValue(new AuthState.Error("Login failed"));
                }
            }

            @Override
            public void onFailure(Call<AuthResponse> call, Throwable t) {
                _authState.postValue(new AuthState.Error(t.getMessage()));
            }
        });
    }

    public void signIn(String email, String password) {
        signIn(new SignInRequest(email, password));
    }

    public void signOut() {
        String token = preferencesManager.getAccessToken();
        if (token != null) {
            authApi.signOut("Bearer " + token).enqueue(new Callback<Void>() {
                @Override
                public void onResponse(Call<Void> call, Response<Void> response) {
                    preferencesManager.clearAuthData();
                    _authState.postValue(new AuthState.SignedOut());
                }

                @Override
                public void onFailure(Call<Void> call, Throwable t) {
                    preferencesManager.clearAuthData();
                    _authState.postValue(new AuthState.SignedOut());
                }
            });
        } else {
            preferencesManager.clearAuthData();
            _authState.postValue(new AuthState.SignedOut());
        }
    }

    public boolean isUserLoggedIn() {
        return preferencesManager.getAccessToken() != null;
    }

    private void fetchUserProfile(String userId, String accessToken) {
        databaseApi.getProfiles("*", null, null).enqueue(new Callback<List<Profile>>() {
            @Override
            public void onResponse(Call<List<Profile>> call, Response<List<Profile>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Profile bestProfile = null;
                    int bestRolePriority = -1;

                    // Find the profile for the current user by userId first
                    for (Profile profile : response.body()) {
                        if (userId.equals(profile.getId())) {
                            bestProfile = profile;
                            break; // Exact match by userId takes priority
                        }
                    }

                    // If no exact match by userId, find the best profile by email and role priority
                    if (bestProfile == null) {
                        String userEmail = preferencesManager.getEmail();
                        for (Profile profile : response.body()) {
                            if (userEmail != null && userEmail.equalsIgnoreCase(profile.getEmail())) {
                                int rolePriority = getRolePriority(profile.getRole());
                                if (rolePriority > bestRolePriority) {
                                    bestRolePriority = rolePriority;
                                    bestProfile = profile;
                                }
                            }
                        }
                    }

                    if (bestProfile != null) {
                        // Update preferences with the role from profile
                        preferencesManager.updateUserRole(bestProfile.getRole());
                        preferencesManager.updateStudioId(bestProfile.getStudioId());

                        // Create a User object with profile data
                        User user = new User();
                        user.setId(bestProfile.getId());
                        user.setStudioId(("admin".equals(bestProfile.getRole()) || "super_admin".equals(bestProfile.getRole())) ? null : bestProfile.getStudioId());
                        user.setEmail(bestProfile.getEmail());
                        user.setFullName(bestProfile.getFullName());
                        user.setAvatarUrl(bestProfile.getAvatarUrl());
                        user.setRole(bestProfile.getRole());
                        user.setPhone(bestProfile.getPhone());

                        _authState.postValue(new AuthState.Success(user));
                        return;
                    }

                    // Profile not found, create a default profile
                    createDefaultProfileForExistingUser(userId, accessToken);
                } else {
                    // Handle specific error codes
                    String errorMessage = getDatabaseErrorMessage(response);
                    _authState.postValue(new AuthState.Error(errorMessage));
                }
            }

            @Override
            public void onFailure(Call<List<Profile>> call, Throwable t) {
                _authState.postValue(new AuthState.Error("Failed to fetch user profile: " + t.getMessage()));
            }
        });
    }

    private int getRolePriority(String role) {
        if (role == null) return 0;
        switch (role.toLowerCase()) {
            case "super_admin": return 5;
            case "admin": return 4;
            case "teacher": return 3;
            case "parent": return 2;
            case "child": return 1;
            default: return 0;
        }
    }

    private void createDefaultProfileForExistingUser(String userId, String accessToken) {
        // Use hardcoded Kaskad studio ID for single studio mode
        createProfileWithStudioId(userId, Constants.KASKAD_STUDIO_ID);
    }

    private void createDefaultStudio(String userId) {
        Studio defaultStudio = new Studio();
        defaultStudio.setName("Kaskad");
        defaultStudio.setDescription("Default studio created for new users");
        defaultStudio.setSubscriptionPlan("free");
        defaultStudio.setActive(true);

        databaseApi.createStudio(defaultStudio).enqueue(new Callback<Studio>() {
            @Override
            public void onResponse(Call<Studio> call, Response<Studio> response) {
                if (response.isSuccessful() && response.body() != null) {
                    String studioId = response.body().getId();
                    createProfileWithStudioId(userId, studioId);
                } else {
                    _authState.postValue(new AuthState.Error("Failed to create default studio"));
                }
            }

            @Override
            public void onFailure(Call<Studio> call, Throwable t) {
                _authState.postValue(new AuthState.Error("Failed to create default studio: " + t.getMessage()));
            }
        });
    }

    private void createProfileWithStudioId(String userId, String studioId) {
        // Get user data from preferences (saved during signIn)
        String email = preferencesManager.getEmail();
        String firstName = preferencesManager.getFirstName();
        String lastName = preferencesManager.getLastName();
        String fullName = (firstName != null && lastName != null) ?
            firstName + " " + lastName : "User";

        // Create profile object
        Profile profile = new Profile();
        profile.setId(userId);
        profile.setStudioId(studioId);
        profile.setEmail(email != null ? email : "");
        profile.setFullName(fullName);
        profile.setAvatarUrl(preferencesManager.getAvatarUrl());
        profile.setPhone(""); // Empty phone for now
        profile.setRole("child"); // Default role

        // Save studio ID to preferences
        preferencesManager.saveStudioId(studioId);

        databaseApi.createProfile(profile).enqueue(new Callback<Profile>() {
            @Override
            public void onResponse(Call<Profile> call, Response<Profile> response) {
                if (response.isSuccessful()) {
                    // Update preferences with the role
                    preferencesManager.updateUserRole(profile.getRole());

                    // Create a User object with profile data
                    User user = new User();
                    user.setId(profile.getId());
                    user.setStudioId(profile.getStudioId());
                    user.setEmail(profile.getEmail());
                    user.setFullName(profile.getFullName());
                    user.setAvatarUrl(profile.getAvatarUrl());
                    user.setRole(profile.getRole());
                    user.setPhone(profile.getPhone());

                    _authState.postValue(new AuthState.Success(user));
                } else {
                    _authState.postValue(new AuthState.Error("Failed to create user profile"));
                }
            }

            @Override
            public void onFailure(Call<Profile> call, Throwable t) {
                _authState.postValue(new AuthState.Error("Failed to create user profile: " + t.getMessage()));
            }
        });
    }

    public User getCurrentUser() {
        return preferencesManager.getCurrentUser();
    }

    private String getDatabaseErrorMessage(Response<List<Profile>> response) {
        if (response.code() == 404) {
            return "Database schema not applied. Please apply the supabase_schema.sql file to your Supabase database. " +
                   "Visit your Supabase dashboard > SQL Editor and run the schema file.";
        } else if (response.code() == 400) {
            return "Database query failed. This may indicate missing tables or incorrect schema. " +
                   "Please ensure the supabase_schema.sql has been applied to your Supabase database.";
        } else if (response.code() == 401) {
            return "Authentication failed. Please check your Supabase API key and permissions.";
        } else if (response.code() == 403) {
            return "Access denied. Please check your Row Level Security (RLS) policies in Supabase.";
        } else {
            return "Database error (" + response.code() + "): " + response.message() +
                   ". Please ensure the database schema is properly applied.";
        }
    }

    public static class AuthState {
        public static class Loading extends AuthState {}
        public static class Success extends AuthState {
            public User user;
            public Success(User user) { this.user = user; }
        }
        public static class Error extends AuthState {
            public String message;
            public Error(String message) { this.message = message; }
        }
        public static class SignedOut extends AuthState {}
    }
}
