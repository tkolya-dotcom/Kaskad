package com.cascade.dancestudio.data.remote.dto;

import com.google.gson.annotations.SerializedName;


public class SignUpRequest {
    @SerializedName("email")
    private String email;
    @SerializedName("password")
    private String password;
    @SerializedName("user_data")
    private UserData userData;

    public SignUpRequest(String email, String password, UserData userData) {
        this.email = email;
        this.password = password;
        this.userData = userData;
    }

    
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public UserData getUserData() { return userData; }

    
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setUserData(UserData userData) { this.userData = userData; }
}


