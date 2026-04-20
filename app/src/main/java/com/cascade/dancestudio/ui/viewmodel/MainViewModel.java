package com.cascade.dancestudio.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.cascade.dancestudio.utils.PreferencesManager;
import com.cascade.dancestudio.data.repository.StudioRepository;
import com.cascade.dancestudio.utils.Constants;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import android.util.Log;

@HiltViewModel
public class MainViewModel extends ViewModel {

    private final PreferencesManager preferencesManager;
    private final StudioRepository studioRepository;

    private final MutableLiveData<AuthState> _authState = new MutableLiveData<>(AuthState.IDLE);
    public final LiveData<AuthState> authState = _authState;
    
    private final MutableLiveData<String> _userRole = new MutableLiveData<>();
    public final LiveData<String> userRole = _userRole;
    private final MutableLiveData<String> _userId = new MutableLiveData<>();
    public final LiveData<String> userId = _userId;
    private final MutableLiveData<String> _studioId = new MutableLiveData<>();
    public final LiveData<String> studioId = _studioId;
    private final MutableLiveData<Boolean> _isLoggedIn = new MutableLiveData<>();
    public final LiveData<Boolean> isLoggedIn = _isLoggedIn;
    private final MutableLiveData<String> _accessToken = new MutableLiveData<>();
    public final LiveData<String> accessToken = _accessToken;
    private final MutableLiveData<String> _userFirstName = new MutableLiveData<>();
    public final LiveData<String> userFirstName = _userFirstName;
    private final MutableLiveData<List<com.cascade.dancestudio.data.remote.dto.Studio>> _studios = new MutableLiveData<>();
    public final LiveData<List<com.cascade.dancestudio.data.remote.dto.Studio>> studios = _studios;

    @Inject
    public MainViewModel(PreferencesManager preferencesManager, StudioRepository studioRepository) {
        this.preferencesManager = preferencesManager;
        this.studioRepository = studioRepository;

        // Initialize LiveData with current values from PreferencesManager
        _userRole.setValue(preferencesManager.getUserRole());
        _userId.setValue(preferencesManager.getUserId());
        // Always set Kaskad studio ID as default for single studio mode
        _studioId.setValue(Constants.KASKAD_STUDIO_ID);
        _isLoggedIn.setValue(preferencesManager.getIsLoggedIn());
        _accessToken.setValue(preferencesManager.getAccessToken());
        _userFirstName.setValue(preferencesManager.getUserFirstName());

        // Initialize with Kaskad studio
        initializeKaskadStudio();

        // Don't automatically update auth state on initialization - let MainActivity handle it
        // updateAuthState();
    }

    public void refreshAuthState() {
        // Update LiveData with current values from PreferencesManager
        _userRole.setValue(preferencesManager.getUserRole());
        _userId.setValue(preferencesManager.getUserId());
        _studioId.setValue(preferencesManager.getStudioId());
        _isLoggedIn.setValue(preferencesManager.getIsLoggedIn());
        _accessToken.setValue(preferencesManager.getAccessToken());
        _userFirstName.setValue(preferencesManager.getUserFirstName());

        updateAuthState();
    }
    
    private void updateAuthState() {
        if (preferencesManager.getIsLoggedIn()) {
            _authState.setValue(AuthState.AUTHENTICATED);
        } else {
            _authState.setValue(AuthState.NOT_AUTHENTICATED);
        }
    }

    public void setAuthenticated() {
        _authState.setValue(AuthState.AUTHENTICATED);
    }

    public void setNotAuthenticated() {
        _authState.setValue(AuthState.NOT_AUTHENTICATED);
    }

    public void updateUserData(String userId, String userRole, String studioId, String firstName, String lastName, String email) {
        _userId.setValue(userId);
        _userRole.setValue(userRole);
        _studioId.setValue(studioId);
        // Note: We don't update LiveData for names/email as they're not used in the current implementation
    }

    public LiveData<List<com.cascade.dancestudio.data.remote.dto.Studio>> getStudios() {
        return studios;
    }

    public void loadStudios() {
        // For single studio mode, always return Kaskad studio
        Log.d("MainViewModel", "Loading Kaskad studio (single studio mode)");
        // Studios are already initialized in initializeKaskadStudio()
        // No need to load from API
    }

    private void createDefaultStudio() {
        Log.d("MainViewModel", "Creating default studio");
        com.cascade.dancestudio.data.remote.dto.Studio defaultStudio = new com.cascade.dancestudio.data.remote.dto.Studio();
        defaultStudio.setName("Каскад");
        defaultStudio.setDescription("Школа танцев Каскад");
        defaultStudio.setAddress("ул. Ленина, 1");
        defaultStudio.setPhone("+7 (123) 456-78-90");
        defaultStudio.setEmail("info@kaskad-dance.ru");
        defaultStudio.setSubscriptionPlan("basic");
        defaultStudio.setActive(true);

        studioRepository.createStudio(defaultStudio).enqueue(new Callback<com.cascade.dancestudio.data.remote.dto.Studio>() {
            @Override
            public void onResponse(Call<com.cascade.dancestudio.data.remote.dto.Studio> call, Response<com.cascade.dancestudio.data.remote.dto.Studio> response) {
                Log.d("MainViewModel", "Default studio creation response: " + response.code());
                if (response.isSuccessful() && response.body() != null) {
                    Log.d("MainViewModel", "Default studio created, reloading studios");
                    // Reload studios to get the created default studio
                    loadStudios();
                } else {
                    Log.d("MainViewModel", "Default studio creation failed, setting empty list");
                    // If creation fails, set empty list for now
                    _studios.setValue(new java.util.ArrayList<>());
                }
            }

            @Override
            public void onFailure(Call<com.cascade.dancestudio.data.remote.dto.Studio> call, Throwable t) {
                Log.e("MainViewModel", "Default studio creation failed: " + t.getMessage());
                // If creation fails, set empty list for now
                _studios.setValue(new java.util.ArrayList<>());
            }
        });
    }

    private void initializeKaskadStudio() {
        // Create and set the Kaskad studio as the only studio
        com.cascade.dancestudio.data.remote.dto.Studio kaskadStudio = new com.cascade.dancestudio.data.remote.dto.Studio();
        kaskadStudio.setId(Constants.KASKAD_STUDIO_ID);
        kaskadStudio.setName(Constants.KASKAD_STUDIO_NAME);
        kaskadStudio.setDescription("Школа танцев Каскад");
        kaskadStudio.setAddress("ул. Ленина, 1");
        kaskadStudio.setPhone("+7 (123) 456-78-90");
        kaskadStudio.setEmail("info@kaskad-dance.ru");
        kaskadStudio.setSubscriptionPlan("basic");
        kaskadStudio.setActive(true);

        // Set the studios list to contain only Kaskad
        _studios.setValue(java.util.Arrays.asList(kaskadStudio));
    }

    public enum AuthState {
        IDLE,
        LOADING,
        AUTHENTICATED,
        NOT_AUTHENTICATED
    }
}

