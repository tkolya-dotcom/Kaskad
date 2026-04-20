package com.cascade.dancestudio.ui.common;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import com.cascade.dancestudio.R;
import com.cascade.dancestudio.data.local.PreferencesManager;
import com.cascade.dancestudio.databinding.FragmentCommonDashboardBinding;

import dagger.hilt.android.AndroidEntryPoint;

import javax.inject.Inject;

@AndroidEntryPoint
public class DashboardFragment extends Fragment {

    @Inject
    PreferencesManager preferencesManager;

    private FragmentCommonDashboardBinding binding;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentCommonDashboardBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupUserInfo();
        setupClickListeners();
        loadDashboardData();
    }

    private void setupUserInfo() {
        String firstName = preferencesManager.getFirstName();
        String lastName = preferencesManager.getLastName();

        if (firstName != null && lastName != null) {
            binding.tvUserName.setText("Hello, " + firstName + " " + lastName + "!");
        } else {
            binding.tvUserName.setText("Hello, User!");
        }
    }

    private void setupClickListeners() {
        // Schedule button
        binding.cardSchedule.setOnClickListener(v -> {
            NavController navController = Navigation.findNavController(requireView());
            navController.navigate(R.id.navigation_schedule);
        });

        // Chat button
        binding.cardChat.setOnClickListener(v -> {
            NavController navController = Navigation.findNavController(requireView());
            navController.navigate(R.id.navigation_chat);
        });

        // Profile button
        binding.cardProfile.setOnClickListener(v -> {
            NavController navController = Navigation.findNavController(requireView());
            navController.navigate(R.id.navigation_profile);
        });

        // Settings button
        binding.cardSettings.setOnClickListener(v -> {
            // Navigate to settings - for now show a toast
            android.widget.Toast.makeText(requireContext(), "Settings - Coming Soon!", android.widget.Toast.LENGTH_SHORT).show();
        });
    }

    private void loadDashboardData() {
        // Load basic stats - for now just show placeholder data
        // In a real app, this would come from ViewModel and API calls
        binding.tvClassesCount.setText("5");
        binding.tvStudentsCount.setText("25");
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
