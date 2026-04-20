package com.cascade.dancestudio.ui.settings;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RadioGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.cascade.dancestudio.R;
import com.cascade.dancestudio.databinding.FragmentPrivacySettingsBinding;
import com.cascade.dancestudio.utils.PreferencesManager;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class PrivacySettingsFragment extends Fragment {

    private FragmentPrivacySettingsBinding binding;
    private PreferencesManager preferencesManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentPrivacySettingsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        preferencesManager = new PreferencesManager(requireContext());
        setupPrivacyControls();
        loadCurrentSettings();
    }

    private void setupPrivacyControls() {
        // Set up profile visibility radio group
        binding.radioGroupProfileVisibility.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                String visibility = "friends_only"; // default
                if (checkedId == R.id.radioPublic) {
                    visibility = "public";
                } else if (checkedId == R.id.radioFriendsOnly) {
                    visibility = "friends_only";
                } else if (checkedId == R.id.radioPrivate) {
                    visibility = "private";
                }
                preferencesManager.setProfileVisibility(visibility);
            }
        });

        // Set up analytics sharing switch
        binding.switchAnalytics.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                preferencesManager.setAnalyticsSharingEnabled(isChecked);
            }
        });

        // Set up location sharing switch
        binding.switchLocation.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                preferencesManager.setLocationSharingEnabled(isChecked);
            }
        });

        // Set up button click listeners (for future functionality)
        binding.buttonChangePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: Implement change password functionality
            }
        });

        binding.buttonTwoFactorAuth.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: Implement two-factor auth functionality
            }
        });

        binding.buttonDownloadData.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: Implement download data functionality
            }
        });

        binding.buttonDeleteAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: Implement delete account functionality
            }
        });
    }

    private void loadCurrentSettings() {
        // Load profile visibility
        String visibility = preferencesManager.getProfileVisibility();
        if ("public".equals(visibility)) {
            binding.radioPublic.setChecked(true);
        } else if ("friends_only".equals(visibility)) {
            binding.radioFriendsOnly.setChecked(true);
        } else if ("private".equals(visibility)) {
            binding.radioPrivate.setChecked(true);
        } else {
            binding.radioFriendsOnly.setChecked(true); // default
        }

        // Load analytics sharing
        binding.switchAnalytics.setChecked(preferencesManager.isAnalyticsSharingEnabled());

        // Load location sharing
        binding.switchLocation.setChecked(preferencesManager.isLocationSharingEnabled());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
