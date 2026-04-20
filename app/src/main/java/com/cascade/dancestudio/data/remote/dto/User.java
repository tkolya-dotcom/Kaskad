package com.cascade.dancestudio.data.remote.dto;

import com.google.gson.annotations.SerializedName;



public class User {
    private String id;
    @SerializedName("studio_id")
    private String studioId;
    private String name;
    private String email;
    private String phone;
    @SerializedName("date_of_birth")
    private String dateOfBirth;
    private String gender;
    private String address;
    @SerializedName("emergency_contact_name")
    private String emergencyContactName;
    @SerializedName("emergency_contact_phone")
    private String emergencyContactPhone;
    @SerializedName("medical_conditions")
    private String medicalConditions;
    @SerializedName("dance_experience")
    private String danceExperience;
    @SerializedName("skill_level")
    private String skillLevel;
    @SerializedName("preferred_dance_styles")
    private String preferredDanceStyles;
    @SerializedName("membership_type")
    private String membershipType;
    @SerializedName("membership_start_date")
    private String membershipStartDate;
    @SerializedName("membership_end_date")
    private String membershipEndDate;
    @SerializedName("is_active")
    private boolean isActive;
    @SerializedName("created_at")
    private String createdAt;
    @SerializedName("updated_at")
    private String updatedAt;
    @SerializedName("first_name")
    private String firstName;
    @SerializedName("last_name")
    private String lastName;
    @SerializedName("role")
    private String role;
    @SerializedName("avatar_url")
    private String avatarUrl;
    @SerializedName("full_name")
    private String fullName;
    @SerializedName("is_super_admin")
    private boolean isSuperAdmin;

    public User() {}

    public User(String id, String studioId, String name, String email, String phone, String dateOfBirth, String gender, String address, String emergencyContactName, String emergencyContactPhone, String medicalConditions, String danceExperience, String skillLevel, String preferredDanceStyles, String membershipType, String membershipStartDate, String membershipEndDate, boolean isActive, String createdAt, String updatedAt, String firstName, String lastName, String role, String avatarUrl, String fullName, boolean isSuperAdmin) {
        this.id = id;
        this.studioId = studioId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.address = address;
        this.emergencyContactName = emergencyContactName;
        this.emergencyContactPhone = emergencyContactPhone;
        this.medicalConditions = medicalConditions;
        this.danceExperience = danceExperience;
        this.skillLevel = skillLevel;
        this.preferredDanceStyles = preferredDanceStyles;
        this.membershipType = membershipType;
        this.membershipStartDate = membershipStartDate;
        this.membershipEndDate = membershipEndDate;
        this.isActive = isActive;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
        this.avatarUrl = avatarUrl;
        this.fullName = fullName;
        this.isSuperAdmin = isSuperAdmin;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getStudioId() { return studioId; }
    public void setStudioId(String studioId) { this.studioId = studioId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getEmergencyContactName() { return emergencyContactName; }
    public void setEmergencyContactName(String emergencyContactName) { this.emergencyContactName = emergencyContactName; }

    public String getEmergencyContactPhone() { return emergencyContactPhone; }
    public void setEmergencyContactPhone(String emergencyContactPhone) { this.emergencyContactPhone = emergencyContactPhone; }

    public String getMedicalConditions() { return medicalConditions; }
    public void setMedicalConditions(String medicalConditions) { this.medicalConditions = medicalConditions; }

    public String getDanceExperience() { return danceExperience; }
    public void setDanceExperience(String danceExperience) { this.danceExperience = danceExperience; }

    public String getSkillLevel() { return skillLevel; }
    public void setSkillLevel(String skillLevel) { this.skillLevel = skillLevel; }

    public String getPreferredDanceStyles() { return preferredDanceStyles; }
    public void setPreferredDanceStyles(String preferredDanceStyles) { this.preferredDanceStyles = preferredDanceStyles; }

    public String getMembershipType() { return membershipType; }
    public void setMembershipType(String membershipType) { this.membershipType = membershipType; }

    public String getMembershipStartDate() { return membershipStartDate; }
    public void setMembershipStartDate(String membershipStartDate) { this.membershipStartDate = membershipStartDate; }

    public String getMembershipEndDate() { return membershipEndDate; }
    public void setMembershipEndDate(String membershipEndDate) { this.membershipEndDate = membershipEndDate; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public boolean isSuperAdmin() { return isSuperAdmin; }
    public void setSuperAdmin(boolean superAdmin) { isSuperAdmin = superAdmin; }
}


