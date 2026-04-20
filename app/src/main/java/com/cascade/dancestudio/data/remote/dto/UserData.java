package com.cascade.dancestudio.data.remote.dto;

import com.google.gson.annotations.SerializedName;


public class UserData {
    @SerializedName("first_name")
    private String firstName;
    @SerializedName("last_name")
    private String lastName;
    @SerializedName("phone")
    private String phone;
    @SerializedName("role")
    private String role;
    @SerializedName("studio_id")
    private String studioId;
    @SerializedName("date_of_birth")
    private String dateOfBirth;
    @SerializedName("parent_id")
    private String parentId;

    public UserData(String firstName, String lastName, String phone, String role, String studioId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.role = role;
        this.studioId = studioId;
        this.dateOfBirth = null;
        this.parentId = null;
    }

    public UserData(String studioId, String firstName, String lastName, String role, String phone, String dateOfBirth, String parentId) {
        this.studioId = studioId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
        this.phone = phone;
        this.dateOfBirth = dateOfBirth;
        this.parentId = parentId;
    }

    
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPhone() { return phone; }
    public String getRole() { return role; }
    public String getStudioId() { return studioId; }
    public String getDateOfBirth() { return dateOfBirth; }
    public String getParentId() { return parentId; }

    
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setRole(String role) { this.role = role; }
    public void setStudioId(String studioId) { this.studioId = studioId; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public void setParentId(String parentId) { this.parentId = parentId; }
}


