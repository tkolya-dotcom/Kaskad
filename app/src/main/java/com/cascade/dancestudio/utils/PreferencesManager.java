package com.cascade.dancestudio.utils;

import android.content.Context;
import android.content.SharedPreferences;
import javax.inject.Inject;

public class PreferencesManager {

    private static final String PREFS_NAME = "cascade_dance_studio_prefs";

    // Notification settings keys
    private static final String KEY_NOTIFICATIONS_ENABLED = "notifications_enabled";
    private static final String KEY_SOUND_ENABLED = "sound_enabled";
    private static final String KEY_VIBRATION_ENABLED = "vibration_enabled";
    private static final String KEY_CLASS_REMINDERS = "class_reminders";
    private static final String KEY_PAYMENT_REMINDERS = "payment_reminders";
    private static final String KEY_NEWS_UPDATES = "news_updates";

    // User data keys
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_USER_ROLE = "user_role";
    private static final String KEY_USER_FIRST_NAME = "user_first_name";
    private static final String KEY_USER_LAST_NAME = "user_last_name";
    private static final String KEY_USER_EMAIL = "user_email";
    private static final String KEY_STUDIO_ID = "studio_id";
    private static final String KEY_IS_LOGGED_IN = "is_logged_in";
    private static final String KEY_ACCESS_TOKEN = "access_token";

    // Privacy settings keys
    private static final String KEY_PROFILE_VISIBILITY = "profile_visibility";
    private static final String KEY_ANALYTICS_SHARING = "analytics_sharing";
    private static final String KEY_LOCATION_SHARING = "location_sharing";

    private final SharedPreferences prefs;

    @Inject
    public PreferencesManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    // Notification Settings
    public boolean isNotificationsEnabled() {
        return prefs.getBoolean(KEY_NOTIFICATIONS_ENABLED, true);
    }

    public void setNotificationsEnabled(boolean enabled) {
        prefs.edit().putBoolean(KEY_NOTIFICATIONS_ENABLED, enabled).apply();
    }

    public boolean isSoundEnabled() {
        return prefs.getBoolean(KEY_SOUND_ENABLED, true);
    }

    public void setSoundEnabled(boolean enabled) {
        prefs.edit().putBoolean(KEY_SOUND_ENABLED, enabled).apply();
    }

    public boolean isVibrationEnabled() {
        return prefs.getBoolean(KEY_VIBRATION_ENABLED, true);
    }

    public void setVibrationEnabled(boolean enabled) {
        prefs.edit().putBoolean(KEY_VIBRATION_ENABLED, enabled).apply();
    }

    public boolean isClassRemindersEnabled() {
        return prefs.getBoolean(KEY_CLASS_REMINDERS, true);
    }

    public void setClassRemindersEnabled(boolean enabled) {
        prefs.edit().putBoolean(KEY_CLASS_REMINDERS, enabled).apply();
    }

    public boolean isPaymentRemindersEnabled() {
        return prefs.getBoolean(KEY_PAYMENT_REMINDERS, true);
    }

    public void setPaymentRemindersEnabled(boolean enabled) {
        prefs.edit().putBoolean(KEY_PAYMENT_REMINDERS, enabled).apply();
    }

    public boolean isNewsUpdatesEnabled() {
        return prefs.getBoolean(KEY_NEWS_UPDATES, true);
    }

    public void setNewsUpdatesEnabled(boolean enabled) {
        prefs.edit().putBoolean(KEY_NEWS_UPDATES, enabled).apply();
    }

    // Privacy Settings
    public String getProfileVisibility() {
        return prefs.getString(KEY_PROFILE_VISIBILITY, "friends_only");
    }

    public void setProfileVisibility(String visibility) {
        prefs.edit().putString(KEY_PROFILE_VISIBILITY, visibility).apply();
    }

    public boolean isAnalyticsSharingEnabled() {
        return prefs.getBoolean(KEY_ANALYTICS_SHARING, false);
    }

    public void setAnalyticsSharingEnabled(boolean enabled) {
        prefs.edit().putBoolean(KEY_ANALYTICS_SHARING, enabled).apply();
    }

    public boolean isLocationSharingEnabled() {
        return prefs.getBoolean(KEY_LOCATION_SHARING, false);
    }

    public void setLocationSharingEnabled(boolean enabled) {
        prefs.edit().putBoolean(KEY_LOCATION_SHARING, enabled).apply();
    }

    // User data methods
    public String getUserId() {
        return prefs.getString(KEY_USER_ID, null);
    }

    public void setUserId(String userId) {
        prefs.edit().putString(KEY_USER_ID, userId).apply();
    }

    public String getUserRole() {
        return prefs.getString(KEY_USER_ROLE, null);
    }

    public void setUserRole(String userRole) {
        prefs.edit().putString(KEY_USER_ROLE, userRole).apply();
    }

    public String getUserFirstName() {
        return prefs.getString(KEY_USER_FIRST_NAME, null);
    }

    public void setUserFirstName(String firstName) {
        prefs.edit().putString(KEY_USER_FIRST_NAME, firstName).apply();
    }

    public String getUserLastName() {
        return prefs.getString(KEY_USER_LAST_NAME, null);
    }

    public void setUserLastName(String lastName) {
        prefs.edit().putString(KEY_USER_LAST_NAME, lastName).apply();
    }

    public String getUserEmail() {
        return prefs.getString(KEY_USER_EMAIL, null);
    }

    public void setUserEmail(String email) {
        prefs.edit().putString(KEY_USER_EMAIL, email).apply();
    }

    public String getStudioId() {
        return prefs.getString(KEY_STUDIO_ID, null);
    }

    public void setStudioId(String studioId) {
        prefs.edit().putString(KEY_STUDIO_ID, studioId).apply();
    }

    public boolean getIsLoggedIn() {
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public void setIsLoggedIn(boolean isLoggedIn) {
        prefs.edit().putBoolean(KEY_IS_LOGGED_IN, isLoggedIn).apply();
    }

    public String getAccessToken() {
        return prefs.getString(KEY_ACCESS_TOKEN, null);
    }

    public void setAccessToken(String accessToken) {
        prefs.edit().putString(KEY_ACCESS_TOKEN, accessToken).apply();
    }

    public String getChildStudentId() {
        return prefs.getString("child_student_id", null);
    }

    public void setChildStudentId(String childStudentId) {
        prefs.edit().putString("child_student_id", childStudentId).apply();
    }
}
