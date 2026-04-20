package com.cascade.dancestudio.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.cascade.dancestudio.utils.LocaleManager;

public class LanguageSettingsViewModel extends ViewModel {

    private MutableLiveData<String> currentLanguage;
    private MutableLiveData<LanguageChangeState> languageChangeState;
    private LocaleManager localeManager;

    public LanguageSettingsViewModel(LocaleManager localeManager) {
        this.localeManager = localeManager;
        this.currentLanguage = new MutableLiveData<>();
        this.languageChangeState = new MutableLiveData<>();
        this.currentLanguage.setValue(localeManager.getCurrentLanguage());
        this.languageChangeState.setValue(new LanguageChangeState.Idle());
    }

    public LiveData<String> getCurrentLanguage() {
        return currentLanguage;
    }

    public LiveData<LanguageChangeState> getLanguageChangeState() {
        return languageChangeState;
    }

    public void selectLanguage(String languageCode) {
        languageChangeState.setValue(new LanguageChangeState.Loading());
        try {
            localeManager.setLanguage(languageCode);
            currentLanguage.setValue(languageCode);
            languageChangeState.setValue(new LanguageChangeState.Success());
        } catch (Exception e) {
            languageChangeState.setValue(new LanguageChangeState.Error(e.getMessage()));
        }
    }

    public static abstract class LanguageChangeState {
        public static class Idle extends LanguageChangeState {}
        public static class Loading extends LanguageChangeState {}
        public static class Success extends LanguageChangeState {}
        public static class Error extends LanguageChangeState {
            private String message;

            public Error(String message) {
                this.message = message;
            }

            public String getMessage() {
                return message;
            }
        }
    }
}

