package com.cascade.dancestudio.ui.settings;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.cascade.dancestudio.R;
import com.cascade.dancestudio.databinding.FragmentSettingsMainBinding;
import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class SettingsMainFragment extends Fragment {

    private FragmentSettingsMainBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentSettingsMainBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupClickListeners();
    }

    private void setupClickListeners() {
        binding.cardLanguage.setOnClickListener(v -> {
            navigateToSettingsFragment(R.id.action_to_language_settings);
        });

        binding.cardNotifications.setOnClickListener(v -> {
            navigateToSettingsFragment(R.id.action_to_notification_settings);
        });

        binding.cardPrivacy.setOnClickListener(v -> {
            navigateToSettingsFragment(R.id.action_to_privacy_settings);
        });

        binding.cardAbout.setOnClickListener(v -> {
            navigateToSettingsFragment(R.id.action_to_about);
        });

        binding.cardHelp.setOnClickListener(v -> {
            navigateToSettingsFragment(R.id.action_to_help);
        });
    }

    private void navigateToSettingsFragment(int actionId) {
        try {
            NavHostFragment.findNavController(this).navigate(actionId);
        } catch (Exception e) {
            // Log the error for debugging
            android.util.Log.e("SettingsMainFragment", "Navigation failed: " + e.getMessage());
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
