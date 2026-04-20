package com.cascade.dancestudio.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.cascade.dancestudio.data.remote.dto.User;
import com.cascade.dancestudio.data.repository.ProfileRepository;

import java.util.List;
import java.util.ArrayList;

import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;

@HiltViewModel
public class ProfileViewModel extends ViewModel {

    private MutableLiveData<User> userProfile;
    private MutableLiveData<List<ChildProfile>> childrenProfiles;
    private MutableLiveData<Boolean> isLoading;
    private MutableLiveData<Boolean> updateSuccess;

    private ProfileRepository repository;

    @Inject
    public ProfileViewModel(ProfileRepository repository) {
        this.repository = repository;
        
        this.userProfile = new MutableLiveData<>();
        this.userProfile.setValue(null);
        
        this.childrenProfiles = new MutableLiveData<>();
        this.childrenProfiles.setValue(new ArrayList<>());
        
        this.isLoading = new MutableLiveData<>();
        this.isLoading.setValue(true);
        
        this.updateSuccess = new MutableLiveData<>();
        this.updateSuccess.setValue(false);
        
        loadUserProfile();
        loadChildrenProfiles();
    }

    private void loadUserProfile() {
        isLoading.setValue(true);

        repository.getUserProfile(new ProfileRepository.ProfileCallback<User>() {
            @Override
            public void onSuccess(User user) {
                userProfile.setValue(user);
                isLoading.setValue(false);
            }

            @Override
            public void onError(Exception error) {
                userProfile.setValue(null);
                isLoading.setValue(false);
                // TODO: Handle error - could add error LiveData
            }
        });
    }

    private void loadChildrenProfiles() {
        
        
        childrenProfiles.setValue(new ArrayList<>());
    }

    public void editProfile() {
        // Navigate to edit profile screen
        // This will be handled by the Fragment using Navigation component
    }

    public void changePassword() {
        // Navigate to change password screen
        // This will be handled by the Fragment using Navigation component
    }

    public void manageChildren() {
        // Navigate to children management screen
        // This will be handled by the Fragment using Navigation component
    }

    public void openSettings() {
        // Navigate to settings screen
        // This will be handled by the Fragment using Navigation component
    }

    public void openNotificationSettings() {
        // Navigate to notification settings
        // This will be handled by the Fragment using Navigation component
    }

    public void openPrivacySettings() {
        // Navigate to privacy settings
        // This will be handled by the Fragment using Navigation component
    }

    public void openHelp() {
        // Navigate to help screen
        // This will be handled by the Fragment using Navigation component
    }

    public void showAbout() {
        // Show about dialog
        // This will be handled by the Fragment
    }

    public void logout() {
        // Perform logout - clear user data and navigate to login
        // This will be handled by the Fragment
    }

    public void changeProfilePicture() {
        // Open image picker for profile picture
        // This will be handled by the Fragment
    }

    public void updateProfile(String firstName, String lastName, String phone) {
        isLoading.setValue(true);
        updateSuccess.setValue(false);

        // Simulate API call - in real implementation, this would call repository
        try {
            User currentUser = userProfile.getValue();
            if (currentUser != null) {
                // Create updated user with all required fields
                User updatedUser = new User(
                    currentUser.getId(),
                    currentUser.getStudioId(),
                    currentUser.getName(),
                    currentUser.getEmail(),
                    phone,
                    currentUser.getDateOfBirth(),
                    currentUser.getGender(),
                    currentUser.getAddress(),
                    currentUser.getEmergencyContactName(),
                    currentUser.getEmergencyContactPhone(),
                    currentUser.getMedicalConditions(),
                    currentUser.getDanceExperience(),
                    currentUser.getSkillLevel(),
                    currentUser.getPreferredDanceStyles(),
                    currentUser.getMembershipType(),
                    currentUser.getMembershipStartDate(),
                    currentUser.getMembershipEndDate(),
                    currentUser.isActive(),
                    currentUser.getCreatedAt(),
                    currentUser.getUpdatedAt(),
                    firstName,
                    lastName,
                    currentUser.getRole(),
                    currentUser.getAvatarUrl(),
                    currentUser.getFullName(),
                    currentUser.isSuperAdmin()
                );
                userProfile.setValue(updatedUser);
                updateSuccess.setValue(true);
            }
        } catch (Exception e) {
            updateSuccess.setValue(false);
        } finally {
            isLoading.setValue(false);
        }
    }

    public void changePassword(String currentPassword, String newPassword) {
        isLoading.setValue(true);
        updateSuccess.setValue(false);

        // Simulate password change - in real implementation, this would call repository
        try {
            // Here you would validate current password and update to new password
            // For now, just simulate success
            updateSuccess.setValue(true);
        } catch (Exception e) {
            updateSuccess.setValue(false);
        } finally {
            isLoading.setValue(false);
        }
    }

    public LiveData<User> getUserProfile() {
        return userProfile;
    }

    public LiveData<List<ChildProfile>> getChildrenProfiles() {
        return childrenProfiles;
    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    public LiveData<Boolean> getUpdateSuccess() {
        return updateSuccess;
    }

    public static class ChildProfile {
        private String id;
        private String firstName;
        private String lastName;
        private String avatarUrl;
        private int skillLevel;
        private int currentStreak;
        private int longestStreak;
        private int totalPoints;

        public ChildProfile(String id, String firstName, String lastName, String avatarUrl, 
                           int skillLevel, int currentStreak, int longestStreak, int totalPoints) {
            this.id = id;
            this.firstName = firstName;
            this.lastName = lastName;
            this.avatarUrl = avatarUrl;
            this.skillLevel = skillLevel;
            this.currentStreak = currentStreak;
            this.longestStreak = longestStreak;
            this.totalPoints = totalPoints;
        }

        
        public String getId() { return id; }
        public String getFirstName() { return firstName; }
        public String getLastName() { return lastName; }
        public String getAvatarUrl() { return avatarUrl; }
        public int getSkillLevel() { return skillLevel; }
        public int getCurrentStreak() { return currentStreak; }
        public int getLongestStreak() { return longestStreak; }
        public int getTotalPoints() { return totalPoints; }
    }
}

