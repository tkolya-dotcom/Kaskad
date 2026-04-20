package com.cascade.dancestudio.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;

import dagger.hilt.android.qualifiers.ApplicationContext;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import javax.inject.Inject;

/**
 * Utility class for managing app language/locale settings
 */
public class LocaleManager {
    
    public static final String LANGUAGE_ENGLISH = "en";
    public static final String LANGUAGE_RUSSIAN = "ru";
    
    private static final String PREF_NAME = "locale_preferences";
    private static final String KEY_LANGUAGE = "selected_language";
    
    private final SharedPreferences preferences;
    private final Context context;
    
    private static final Map<String, String> SUPPORTED_LANGUAGES;
    
    static {
        SUPPORTED_LANGUAGES = new HashMap<>();
        SUPPORTED_LANGUAGES.put(LANGUAGE_ENGLISH, "English");
        SUPPORTED_LANGUAGES.put(LANGUAGE_RUSSIAN, "Русский");
    }
    
    @Inject
    public LocaleManager(@ApplicationContext Context context) {
        this.context = context;
        this.preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }
    
    /**
     * Set the app language
     */
    public void setLanguage(String languageCode) {
        preferences.edit().putString(KEY_LANGUAGE, languageCode).apply();
        applyLanguage(languageCode);
    }
    
    /**
     * Get the current language code
     */
    public String getCurrentLanguage() {
        return preferences.getString(KEY_LANGUAGE, LANGUAGE_ENGLISH);
    }
    
    /**
     * Apply language to the context
     */
    public Context applyLanguage(String languageCode) {
        Locale locale = new Locale(languageCode);
        Locale.setDefault(locale);
        
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            configuration.setLocale(locale);
            return context.createConfigurationContext(configuration);
        } else {
            //noinspection deprecation
            configuration.locale = locale;
            context.getResources().updateConfiguration(configuration, context.getResources().getDisplayMetrics());
            return context;
        }
    }
    
    /**
     * Get language display name
     */
    public String getLanguageDisplayName(String languageCode) {
        return SUPPORTED_LANGUAGES.getOrDefault(languageCode, languageCode);
    }
    
    /**
     * Get all supported languages
     */
    public Map<String, String> getSupportedLanguages() {
        return new HashMap<>(SUPPORTED_LANGUAGES);
    }
    
    /**
     * Check if the given language is supported
     */
    public boolean isLanguageSupported(String languageCode) {
        return SUPPORTED_LANGUAGES.containsKey(languageCode);
    }
    
    /**
     * Get system language if supported, otherwise return default
     */
    public String getSystemLanguageOrDefault() {
        String systemLanguage;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            systemLanguage = context.getResources().getConfiguration().getLocales().get(0).getLanguage();
        } else {
            //noinspection deprecation
            systemLanguage = context.getResources().getConfiguration().locale.getLanguage();
        }
        
        return isLanguageSupported(systemLanguage) ? systemLanguage : LANGUAGE_ENGLISH;
    }
    
    /**
     * Initialize language from preferences or system
     */
    public Context initializeLanguage() {
        String savedLanguage = getCurrentLanguage();
        String languageToUse = !savedLanguage.isEmpty() ? 
            savedLanguage : getSystemLanguageOrDefault();
        
        return applyLanguage(languageToUse);
    }

    public void toggleLanguage() {
        String nextLanguage = LANGUAGE_ENGLISH.equals(getCurrentLanguage())
            ? LANGUAGE_RUSSIAN
            : LANGUAGE_ENGLISH;
        setLanguage(nextLanguage);
    }

    public static Context initializeLanguageEarly(Context baseContext) {
        return new LocaleManager(baseContext).initializeLanguage();
    }
}
