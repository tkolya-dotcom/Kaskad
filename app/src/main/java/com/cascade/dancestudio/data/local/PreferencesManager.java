package com.cascade.dancestudio.data.local;

import android.content.Context;
import android.content.SharedPreferences;
import com.cascade.dancestudio.data.remote.dto.User;
import dagger.hilt.android.qualifiers.ApplicationContext;
import javax.inject.Inject;
import javax.inject.Singleton;


@Singleton
public class PreferencesManager {

    private static final String PREFS_NAME = "cascade_preferences";

    
    private static final String ACCESS_TOKEN = "access_token";
    private static final String REFRESH_TOKEN = "refresh_token";
    private static final String USER_ID = "user_id";
    private static final String USER_ROLE = "user_role";
    private static final String STUDIO_ID = "studio_id";
    private static final String IS_LOGGED_IN = "is_logged_in";
    private static final String FIRST_NAME = "first_name";
    private static final String LAST_NAME = "last_name";
    private static final String EMAIL = "email";
    private static final String AVATAR_URL = "avatar_url";
    private static final String NOTIFICATION_ENABLED = "notification_enabled";
    private static final String DARK_MODE = "dark_mode";

    private final SharedPreferences sharedPreferences;

    @Inject
    public PreferencesManager(@ApplicationContext Context context) {
        this.sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    
    public String getAccessToken() {
        return sharedPreferences.getString(ACCESS_TOKEN, null);
    }

    public String getRefreshToken() {
        return sharedPreferences.getString(REFRESH_TOKEN, null);
    }

    public String getUserId() {
        return sharedPreferences.getString(USER_ID, null);
    }

    public String getUserRole() {
        return sharedPreferences.getString(USER_ROLE, null);
    }

    public String getStudioId() {
        return sharedPreferences.getString(STUDIO_ID, null);
    }

    public boolean isLoggedIn() {
        return sharedPreferences.getBoolean(IS_LOGGED_IN, false);
    }

    public boolean getIsLoggedIn() {
        return isLoggedIn();
    }

    
    public String getFirstName() {
        return sharedPreferences.getString(FIRST_NAME, null);
    }

    public String getLastName() {
        return sharedPreferences.getString(LAST_NAME, null);
    }

    public String getEmail() {
        return sharedPreferences.getString(EMAIL, null);
    }

    public String getAvatarUrl() {
        return sharedPreferences.getString(AVATAR_URL, null);
    }

    
    public User getCurrentUser() {
        String userId = getUserId();
        String firstName = getFirstName();
        String lastName = getLastName();
        String email = getEmail();
        String role = getUserRole();
        String studioId = getStudioId();
        String avatarUrl = getAvatarUrl();

        if (userId != null && firstName != null && lastName != null && email != null && role != null && studioId != null) {
            return new User(
                userId,
                studioId,
                null, // name
                email,
                null, // phone
                null, // dateOfBirth
                null, // gender
                null, // address
                null, // emergencyContactName
                null, // emergencyContactPhone
                null, // medicalConditions
                null, // danceExperience
                null, // skillLevel
                null, // preferredDanceStyles
                null, // membershipType
                null, // membershipStartDate
                null, // membershipEndDate
                true, // isActive
                null, // createdAt
                null, // updatedAt
                firstName,
                lastName,
                role,
                avatarUrl,
                null, // fullName
                false // isSuperAdmin
            );
        } else {
            return null;
        }
    }

    
    public boolean isNotificationEnabled() {
        return sharedPreferences.getBoolean(NOTIFICATION_ENABLED, true);
    }

    public boolean isDarkMode() {
        return sharedPreferences.getBoolean(DARK_MODE, false);
    }

    public void saveAuthData(String accessToken, String refreshToken, String userId, String userRole, String studioId) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(ACCESS_TOKEN, accessToken);
        editor.putString(REFRESH_TOKEN, refreshToken);
        editor.putString(USER_ID, userId);
        editor.putString(USER_ROLE, userRole);
        // Always use Kaskad studio ID for single studio mode
        editor.putString(STUDIO_ID, com.cascade.dancestudio.utils.Constants.KASKAD_STUDIO_ID);
        editor.putBoolean(IS_LOGGED_IN, true);
        editor.commit();
    }

    public void saveUserData(String firstName, String lastName, String email, String avatarUrl) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(FIRST_NAME, firstName);
        editor.putString(LAST_NAME, lastName);
        editor.putString(EMAIL, email);
        if (avatarUrl != null) {
            editor.putString(AVATAR_URL, avatarUrl);
        }
        editor.apply();
    }

    public void clearAuthData() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.remove(ACCESS_TOKEN);
        editor.remove(REFRESH_TOKEN);
        editor.remove(USER_ID);
        editor.remove(USER_ROLE);
        editor.remove(STUDIO_ID);
        editor.putBoolean(IS_LOGGED_IN, false);
        editor.apply();
    }

    public void setNotificationEnabled(boolean enabled) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(NOTIFICATION_ENABLED, enabled);
        editor.apply();
    }

    public void setDarkMode(boolean enabled) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(DARK_MODE, enabled);
        editor.apply();
    }

    public void updateUserRole(String userRole) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(USER_ROLE, userRole);
        editor.apply();
    }

    public void updateStudioId(String studioId) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(STUDIO_ID, studioId);
        editor.apply();
    }

    public void saveStudioId(String studioId) {
        updateStudioId(studioId);
    }
}


