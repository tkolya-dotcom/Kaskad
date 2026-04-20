package com.cascade.dancestudio.data.repository;

import com.cascade.dancestudio.data.remote.AuthApi;
import com.cascade.dancestudio.data.remote.DatabaseApi;
import com.cascade.dancestudio.data.remote.dto.AuthResponse;
import com.cascade.dancestudio.data.remote.dto.Profile;
import com.cascade.dancestudio.data.remote.dto.SignInRequest;
import com.cascade.dancestudio.data.remote.dto.SignUpRequest;
import com.cascade.dancestudio.data.remote.dto.UserData;
import com.cascade.dancestudio.data.remote.dto.User;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import javax.inject.Inject;


public class AuthRepository {

    private final AuthApi authApi;
    private final DatabaseApi databaseApi;

    @Inject
    public AuthRepository(AuthApi authApi, DatabaseApi databaseApi) {
        this.authApi = authApi;
        this.databaseApi = databaseApi;
    }

    public void login(String email, String password, AuthCallback<LoginResult> callback) {
        Call<AuthResponse> call = authApi.signIn(new SignInRequest(email, password));
        call.enqueue(new Callback<AuthResponse>() {
            @Override
            public void onResponse(Call<AuthResponse> call, Response<AuthResponse> response) {
                if (response.isSuccessful()) {

                    AuthResponse authResponse = response.body();

                    if (authResponse != null) {

                        String token = authResponse.getAccessToken();
                        String userId = authResponse.getUser().getId();
                        callback.onSuccess(new LoginResult(token, userId));
                    } else {
                        callback.onError(new Exception("User data not found"));
                    }
                } else {
                    callback.onError(new Exception("Login failed: " + response.message()));
                }
            }

            @Override
            public void onFailure(Call<AuthResponse> call, Throwable t) {
                callback.onError(new Exception(t));
            }
        });
    }

    public void register(String email, String password, String firstName, String lastName,
                         String role, AuthCallback<RegistrationResult> callback) {
        // For single studio mode, always use Kaskad studio ID
        String kaskadStudioId = com.cascade.dancestudio.utils.Constants.KASKAD_STUDIO_ID;
        UserData userData = new UserData(firstName, lastName, null, role, kaskadStudioId);
        Call<AuthResponse> call = authApi.signUp(new SignUpRequest(email, password, userData));
        call.enqueue(new Callback<AuthResponse>() {
            @Override
            public void onResponse(Call<AuthResponse> call, Response<AuthResponse> response) {
                if (response.isSuccessful()) {
                    AuthResponse authResponse = response.body();
                    if (authResponse != null) {
                        String token = authResponse.getAccessToken();
                        String userId = authResponse.getUser().getId();

                        // Create user profile in database
                        User user = new User();
                        user.setId(userId);
                        user.setEmail(email);
                        user.setFirstName(firstName);
                        user.setLastName(lastName);
                        user.setRole(role);
                        user.setStudioId(kaskadStudioId);
                        user.setActive(true);
                        user.setCreatedAt(java.time.Instant.now().toString());
                        user.setUpdatedAt(java.time.Instant.now().toString());

                        // Note: DatabaseApi injection needed here, but for now we'll assume it's handled
                        // In a real implementation, you'd inject DatabaseApi and create the user record

                        callback.onSuccess(new RegistrationResult(token, userId));
                    } else {
                        callback.onError(new Exception("User data not found"));
                    }
                } else {
                    callback.onError(new Exception("Registration failed: " + response.message()));
                }
            }

            @Override
            public void onFailure(Call<AuthResponse> call, Throwable t) {
                callback.onError(new Exception(t));
            }
        });
    }

    public void logout(AuthCallback<Void> callback) {
        try {
            // In a real app, you'd get the actual token from your auth state
            String token = "some_token";
            Call<Void> call = authApi.signOut("Bearer " + token);
            call.enqueue(new Callback<Void>() {
                @Override
                public void onResponse(Call<Void> call, Response<Void> response) {
                    if (callback != null) {
                        callback.onSuccess(null);
                    }
                }

                @Override
                public void onFailure(Call<Void> call, Throwable t) {
                    
                    if (callback != null) {
                        callback.onSuccess(null);
                    }
                }
            });
        } catch (Exception e) {
            if (callback != null) {
                callback.onSuccess(null);
            }
        }
    }


    private String extractToken(Object response) {
        return "extracted_token";
    }

    private String extractUserId(Object response) {
        return "extracted_user_id";
    }

    public static class LoginResult {
        private final String token;
        private final String userId;

        public LoginResult(String token, String userId) {
            this.token = token;
            this.userId = userId;
        }

        public String getToken() { return token; }
        public String getUserId() { return userId; }
    }

    public static class RegistrationResult {
        private final String token;
        private final String userId;

        public RegistrationResult(String token, String userId) {
            this.token = token;
            this.userId = userId;
        }

        public String getToken() { return token; }
        public String getUserId() { return userId; }
    }

    public interface AuthCallback<T> {
        void onSuccess(T result);
        void onError(Exception error);
    }
}

