package com.cascade.dancestudio.ui.settings;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.cascade.dancestudio.R;
import com.cascade.dancestudio.databinding.FragmentNotificationSettingsBinding;
import com.cascade.dancestudio.utils.PreferencesManager;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class NotificationSettingsFragment extends Fragment {

    private FragmentNotificationSettingsBinding binding;
    private PreferencesManager preferencesManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentNotificationSettingsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        preferencesManager = new PreferencesManager(requireContext());
        setupNotificationSwitches();
        loadCurrentSettings();
    }

    private void setupNotificationSwitches() {
        // Set up listeners for switches
        binding.switchPushNotifications.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                preferencesManager.setNotificationsEnabled(isChecked);
                // Enable/disable other switches based on main notifications setting
                binding.switchNotificationSound.setEnabled(isChecked);
                binding.switchVibration.setEnabled(isChecked);
                binding.switchClassReminders.setEnabled(isChecked);
                binding.switchPaymentReminders.setEnabled(isChecked);
                binding.switchEventNotifications.setEnabled(isChecked);
            }
        });

        binding.switchNotificationSound.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                preferencesManager.setSoundEnabled(isChecked);
            }
        });

        binding.switchVibration.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                preferencesManager.setVibrationEnabled(isChecked);
            }
        });

        binding.switchClassReminders.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                preferencesManager.setClassRemindersEnabled(isChecked);
            }
        });

        binding.switchPaymentReminders.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                preferencesManager.setPaymentRemindersEnabled(isChecked);
            }
        });

        binding.switchEventNotifications.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                preferencesManager.setNewsUpdatesEnabled(isChecked);
            }
        });
    }

    private void loadCurrentSettings() {
        // Load current settings from preferences
        boolean notificationsEnabled = preferencesManager.isNotificationsEnabled();
        binding.switchPushNotifications.setChecked(notificationsEnabled);

        // Enable/disable other switches based on main setting
        binding.switchNotificationSound.setEnabled(notificationsEnabled);
        binding.switchVibration.setEnabled(notificationsEnabled);
        binding.switchClassReminders.setEnabled(notificationsEnabled);
        binding.switchPaymentReminders.setEnabled(notificationsEnabled);
        binding.switchEventNotifications.setEnabled(notificationsEnabled);

        // Load individual settings
        binding.switchNotificationSound.setChecked(preferencesManager.isSoundEnabled());
        binding.switchVibration.setChecked(preferencesManager.isVibrationEnabled());
        binding.switchClassReminders.setChecked(preferencesManager.isClassRemindersEnabled());
        binding.switchPaymentReminders.setChecked(preferencesManager.isPaymentRemindersEnabled());
        binding.switchEventNotifications.setChecked(preferencesManager.isNewsUpdatesEnabled());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
