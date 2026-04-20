package com.cascade.dancestudio.data.remote;

import com.cascade.dancestudio.data.remote.dto.AuthResponse;
import com.cascade.dancestudio.data.remote.dto.SignInRequest;
import com.cascade.dancestudio.data.remote.dto.SignUpRequest;
import com.cascade.dancestudio.data.remote.dto.User;
import com.cascade.dancestudio.data.remote.dto.UserData;
import com.cascade.dancestudio.data.remote.dto.AuthModels.UpdateUserRequest;
import com.cascade.dancestudio.data.remote.dto.AuthModels.RefreshTokenRequest;
import com.cascade.dancestudio.data.remote.dto.AuthModels.ResetPasswordRequest;
import retrofit2.Call;
import retrofit2.http.*;


public interface AuthApi {

    @POST("auth/v1/signup")
    Call<AuthResponse> signUp(@Body SignUpRequest request);

    @POST("auth/v1/token?grant_type=password")
    Call<AuthResponse> signIn(@Body SignInRequest request);

    @POST("auth/v1/logout")
    Call<Void> signOut(@Header("Authorization") String token);

    @GET("auth/v1/user")
    Call<User> getCurrentUser(@Header("Authorization") String token);

    @PUT("auth/v1/user")
    Call<User> updateUser(@Header("Authorization") String token, @Body UpdateUserRequest request);

    @POST("auth/v1/token?grant_type=refresh_token")
    Call<AuthResponse> refreshToken(@Body RefreshTokenRequest request);

    @POST("auth/v1/recover")
    Call<Void> resetPassword(@Body ResetPasswordRequest request);

    @POST("functions/v1/user-registration")
    Call<Void> registerUser(@Header("Authorization") String token);
}
