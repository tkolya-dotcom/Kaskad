package com.cascade.dancestudio.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.cascade.dancestudio.data.local.PreferencesManager;

import javax.inject.Inject;

public class SettingsMainViewModel extends ViewModel {

    private MutableLiveData<LogoutState> logoutState;
    private PreferencesManager preferencesManager;

    @Inject
    public SettingsMainViewModel(PreferencesManager preferencesManager) {
        this.preferencesManager = preferencesManager;
        this.logoutState = new MutableLiveData<>();
        this.logoutState.setValue(new LogoutState.Idle());
    }

    public LiveData<LogoutState> getLogoutState() {
        return logoutState;
    }

    public void logout() {
        logoutState.setValue(new LogoutState.Loading());
        try {
            preferencesManager.clearAuthData();
            logoutState.setValue(new LogoutState.Success());
        } catch (Exception e) {
            logoutState.setValue(new LogoutState.Error(e.getMessage()));
        }
    }

    public void resetLogoutState() {
        logoutState.setValue(new LogoutState.Idle());
    }

    public static abstract class LogoutState {
        public static class Idle extends LogoutState {}
        public static class Loading extends LogoutState {}
        public static class Success extends LogoutState {}
        public static class Error extends LogoutState {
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

