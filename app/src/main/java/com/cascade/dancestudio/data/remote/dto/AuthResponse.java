package com.cascade.dancestudio.data.remote.dto;

import com.google.gson.annotations.SerializedName;


public class AuthResponse {
    @SerializedName("access_token")
    private String accessToken;
    @SerializedName("refresh_token")
    private String refreshToken;
    @SerializedName("user")
    private AuthUser user;
    @SerializedName("expires_in")
    private long expiresIn;

    public AuthResponse(String accessToken, String refreshToken, AuthUser user, long expiresIn) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.user = user;
        this.expiresIn = expiresIn;
    }

    
    public String getAccessToken() { return accessToken; }
    public String getRefreshToken() { return refreshToken; }
    public AuthUser getUser() { return user; }
    public long getExpiresIn() { return expiresIn; }

    
    public void setAccessToken(String accessToken) { this.accessToken = accessToken; }
    public void setRefreshToken(String refreshToken) { this.refreshToken = refreshToken; }
    public void setUser(AuthUser user) { this.user = user; }
    public void setExpiresIn(long expiresIn) { this.expiresIn = expiresIn; }
}


