package com.cascade.dancestudio.ui.admin;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.cascade.dancestudio.R;
import com.cascade.dancestudio.databinding.FragmentAdminDashboardBinding;
import com.cascade.dancestudio.databinding.FragmentSuperAdminDashboardBinding;
import com.cascade.dancestudio.ui.viewmodel.MainViewModel;
import dagger.hilt.android.AndroidEntryPoint;


@AndroidEntryPoint
public class AdminDashboardFragment extends Fragment {

    private FragmentAdminDashboardBinding adminBinding;
    private FragmentSuperAdminDashboardBinding superAdminBinding;
    private boolean isSuperAdmin = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Return a container FrameLayout that will hold the appropriate dashboard layout
        FrameLayout rootView = new FrameLayout(requireContext());
        rootView.setLayoutParams(new ViewGroup.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        ));
        return rootView;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Observe user role from MainViewModel to determine if user is super admin
        MainViewModel mainViewModel = ((com.cascade.dancestudio.ui.MainActivity) requireActivity()).getViewModel();
        mainViewModel.userRole.observe(getViewLifecycleOwner(), role -> {
            isSuperAdmin = "super_admin".equals(role);
            // Update UI based on the new role
            updateUIBasedOnRole();
        });

        setupWelcomeMessage();
        setupClickListeners();
    }

    private void setupWelcomeMessage() {
        // Set welcome message based on isSuperAdmin
        String welcomeText = isSuperAdmin ? "Welcome, Super Admin!" : "Welcome, Admin!";
        if (isSuperAdmin && superAdminBinding != null) {
            superAdminBinding.tvWelcomeMessage.setText(welcomeText);
        } else if (adminBinding != null) {
            adminBinding.tvAdminWelcome.setText(welcomeText);
        }
    }

    private void updateUIBasedOnRole() {
        // Get the root container FrameLayout
        FrameLayout rootView = (FrameLayout) getView();
        if (rootView == null) return;

        // Remove all existing children
        rootView.removeAllViews();

        // Inflate the appropriate layout based on role
        if (isSuperAdmin) {
            superAdminBinding = FragmentSuperAdminDashboardBinding.inflate(getLayoutInflater(), rootView, false);
            rootView.addView(superAdminBinding.getRoot());
        } else {
            adminBinding = FragmentAdminDashboardBinding.inflate(getLayoutInflater(), rootView, false);
            rootView.addView(adminBinding.getRoot());
        }

        // Update welcome message and actions
        setupWelcomeMessage();
        setupClickListeners();
    }

    private void setupClickListeners() {
        if (isSuperAdmin && superAdminBinding != null) {
            // Only btnSettings remains after removing money-related buttons
            superAdminBinding.btnSettings.setOnClickListener(v -> {
                NavHostFragment.findNavController(this).navigate(R.id.fragment_settings_main);
            });
        } else if (adminBinding != null) {
            adminBinding.btnManageUsers.setOnClickListener(v ->
                NavHostFragment.findNavController(this).navigate(R.id.action_admin_to_users));
            adminBinding.btnAnalytics.setOnClickListener(v ->
                NavHostFragment.findNavController(this).navigate(R.id.action_admin_to_analytics));
            adminBinding.btnSettings.setOnClickListener(v -> {
                NavHostFragment.findNavController(this).navigate(R.id.action_admin_to_settings);
            });
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        adminBinding = null;
        superAdminBinding = null;
    }
}
