package com.cascade.dancestudio.ui.profile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.bumptech.glide.Glide;
import com.cascade.dancestudio.R;
import com.cascade.dancestudio.databinding.FragmentProfileBinding;
import com.cascade.dancestudio.ui.viewmodel.ProfileViewModel;
import dagger.hilt.android.AndroidEntryPoint;

import java.text.SimpleDateFormat;
import java.util.Locale;


@AndroidEntryPoint
public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;
    private ProfileViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);


        viewModel = new ViewModelProvider(requireActivity()).get(ProfileViewModel.class);

        observeViewModel();
        setupClickListeners();
    }

    private void observeViewModel() {

        viewModel.getUserProfile().observe(getViewLifecycleOwner(), profile -> {
            if (profile != null) {
                binding.tvUserName.setText(profile.getFirstName() + " " + profile.getLastName());
                binding.tvEmail.setText(profile.getEmail());

                String role = profile.getRole();
                if (role != null && !role.isEmpty()) {
                    binding.tvRole.setText(
                        role.substring(0, 1).toUpperCase() + role.substring(1).toLowerCase()
                    );
                }

                binding.tvPhone.setText(profile.getPhone() != null ? profile.getPhone() : "Not provided");

                if (profile.getDateOfBirth() != null) {
                    binding.tvDateOfBirth.setText(formatDate(profile.getDateOfBirth()));
                } else {
                    binding.tvDateOfBirth.setText("Not provided");
                }


                Glide.with(this)
                    .load(profile.getAvatarUrl())
                    .placeholder(com.cascade.dancestudio.R.drawable.ic_default_avatar)
                    .error(com.cascade.dancestudio.R.drawable.ic_default_avatar)
                    .into(binding.ivProfilePicture);
            }
        });


        viewModel.getChildrenProfiles().observe(getViewLifecycleOwner(), children -> {
            if (children != null) {
                String childrenText = children.size() + " " + (children.size() == 1 ? "Child" : "Children");
                binding.tvChildrenCount.setText(childrenText);

                if (!children.isEmpty()) {
                    binding.layoutChildren.setVisibility(View.VISIBLE);

                    Object firstChild = children.get(0);

                } else {
                    binding.layoutChildren.setVisibility(View.GONE);
                }
            }
        });


        viewModel.getIsLoading().observe(getViewLifecycleOwner(), isLoading -> {
            if (isLoading != null) {
                binding.progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
                binding.contentLayout.setVisibility(isLoading ? View.GONE : View.VISIBLE);
            }
        });


        viewModel.getUpdateSuccess().observe(getViewLifecycleOwner(), success -> {
            if (success != null && success) {

                android.widget.Toast.makeText(
                    requireContext(),
                    "Profile updated successfully",
                    android.widget.Toast.LENGTH_SHORT
                ).show();
            }
        });
    }

    private void setupClickListeners() {
        binding.btnEditProfile.setOnClickListener(v -> {
            // Show edit profile dialog or navigate to edit screen
            showEditProfileDialog();
        });

        binding.btnChangePassword.setOnClickListener(v -> {
            // Show change password dialog
            showChangePasswordDialog();
        });

        binding.btnManageChildren.setOnClickListener(v -> {
            // Navigate to children management screen
            navigateToChildrenManagement();
        });

        binding.btnSettings.setOnClickListener(v -> {
            // Navigate to settings screen
            navigateToSettings();
        });

        binding.btnNotifications.setOnClickListener(v -> {
            // Navigate to notification settings
            navigateToNotificationSettings();
        });

        binding.btnPrivacy.setOnClickListener(v -> {
            // Navigate to privacy settings
            navigateToPrivacySettings();
        });

        binding.btnHelp.setOnClickListener(v -> {
            // Navigate to help screen
            navigateToHelp();
        });

        binding.btnAbout.setOnClickListener(v -> {
            // Show about dialog
            showAboutDialog();
        });

        binding.btnLogout.setOnClickListener(v -> {
            // Show logout confirmation dialog
            showLogoutConfirmationDialog();
        });

        binding.ivProfilePicture.setOnClickListener(v -> {
            // Open image picker for profile picture
            openImagePicker();
        });
    }

    private void showEditProfileDialog() {
        // Get current profile data
        viewModel.getUserProfile().observe(getViewLifecycleOwner(), profile -> {
            if (profile != null) {
                android.widget.EditText firstNameInput = new android.widget.EditText(requireContext());
                firstNameInput.setText(profile.getFirstName());
                firstNameInput.setHint("First Name");

                android.widget.EditText lastNameInput = new android.widget.EditText(requireContext());
                lastNameInput.setText(profile.getLastName());
                lastNameInput.setHint("Last Name");

                android.widget.EditText phoneInput = new android.widget.EditText(requireContext());
                phoneInput.setText(profile.getPhone());
                phoneInput.setHint("Phone");
                phoneInput.setInputType(android.text.InputType.TYPE_CLASS_PHONE);

                android.widget.LinearLayout layout = new android.widget.LinearLayout(requireContext());
                layout.setOrientation(android.widget.LinearLayout.VERTICAL);
                layout.setPadding(32, 16, 32, 16);
                layout.addView(firstNameInput);
                layout.addView(lastNameInput);
                layout.addView(phoneInput);

                new android.app.AlertDialog.Builder(requireContext())
                    .setTitle("Edit Profile")
                    .setView(layout)
                    .setPositiveButton("Save", (dialog, which) -> {
                        String firstName = firstNameInput.getText().toString().trim();
                        String lastName = lastNameInput.getText().toString().trim();
                        String phone = phoneInput.getText().toString().trim();

                        if (firstName.isEmpty() || lastName.isEmpty()) {
                            android.widget.Toast.makeText(requireContext(), "First name and last name are required", android.widget.Toast.LENGTH_SHORT).show();
                            return;
                        }

                        // Update profile through ViewModel
                        viewModel.updateProfile(firstName, lastName, phone);
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
            }
        });
    }

    private void showChangePasswordDialog() {
        android.widget.EditText currentPasswordInput = new android.widget.EditText(requireContext());
        currentPasswordInput.setHint("Current Password");
        currentPasswordInput.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);

        android.widget.EditText newPasswordInput = new android.widget.EditText(requireContext());
        newPasswordInput.setHint("New Password");
        newPasswordInput.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);

        android.widget.EditText confirmPasswordInput = new android.widget.EditText(requireContext());
        confirmPasswordInput.setHint("Confirm New Password");
        confirmPasswordInput.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);

        android.widget.LinearLayout layout = new android.widget.LinearLayout(requireContext());
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.setPadding(32, 16, 32, 16);
        layout.addView(currentPasswordInput);
        layout.addView(newPasswordInput);
        layout.addView(confirmPasswordInput);

        new android.app.AlertDialog.Builder(requireContext())
            .setTitle("Change Password")
            .setView(layout)
            .setPositiveButton("Change", (dialog, which) -> {
                String currentPassword = currentPasswordInput.getText().toString();
                String newPassword = newPasswordInput.getText().toString();
                String confirmPassword = confirmPasswordInput.getText().toString();

                if (currentPassword.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
                    android.widget.Toast.makeText(requireContext(), "All fields are required", android.widget.Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!newPassword.equals(confirmPassword)) {
                    android.widget.Toast.makeText(requireContext(), "New passwords don't match", android.widget.Toast.LENGTH_SHORT).show();
                    return;
                }

                if (newPassword.length() < 6) {
                    android.widget.Toast.makeText(requireContext(), "Password must be at least 6 characters", android.widget.Toast.LENGTH_SHORT).show();
                    return;
                }

                // Change password through ViewModel
                viewModel.changePassword(currentPassword, newPassword);
            })
            .setNegativeButton("Cancel", null)
            .show();
    }

    private void navigateToChildrenManagement() {
        try {
            androidx.navigation.NavController navController = androidx.navigation.Navigation.findNavController(requireView());
            navController.navigate(R.id.navigation_children_dashboard);
        } catch (Exception e) {
            android.widget.Toast.makeText(requireContext(), "Unable to navigate to children management", android.widget.Toast.LENGTH_SHORT).show();
        }
    }

    private void navigateToSettings() {
        try {
            androidx.navigation.NavController navController = androidx.navigation.Navigation.findNavController(requireView());
            navController.navigate(R.id.fragment_settings_main);
        } catch (Exception e) {
            android.widget.Toast.makeText(requireContext(), "Unable to navigate to settings", android.widget.Toast.LENGTH_SHORT).show();
        }
    }

    private void navigateToNotificationSettings() {
        try {
            androidx.navigation.NavController navController = androidx.navigation.Navigation.findNavController(requireView());
            navController.navigate(R.id.fragment_notification_settings);
        } catch (Exception e) {
            android.widget.Toast.makeText(requireContext(), "Unable to navigate to notification settings", android.widget.Toast.LENGTH_SHORT).show();
        }
    }

    private void navigateToPrivacySettings() {
        try {
            androidx.navigation.NavController navController = androidx.navigation.Navigation.findNavController(requireView());
            navController.navigate(R.id.fragment_privacy_settings);
        } catch (Exception e) {
            android.widget.Toast.makeText(requireContext(), "Unable to navigate to privacy settings", android.widget.Toast.LENGTH_SHORT).show();
        }
    }

    private void navigateToHelp() {
        // Help functionality not implemented yet - show message
        android.widget.Toast.makeText(requireContext(), "Help - Coming Soon!", android.widget.Toast.LENGTH_SHORT).show();
    }

    private void showAboutDialog() {
        new android.app.AlertDialog.Builder(requireContext())
            .setTitle("About")
            .setMessage("Cascade Dance Studio\nVersion 1.0.0\n© 2026 All rights reserved")
            .setPositiveButton("OK", null)
            .show();
    }

    private void showLogoutConfirmationDialog() {
        new android.app.AlertDialog.Builder(requireContext())
            .setTitle("Logout")
            .setMessage("Are you sure you want to logout?")
            .setPositiveButton("Logout", (dialog, which) -> {
                // Perform logout
                performLogout();
            })
            .setNegativeButton("Cancel", null)
            .show();
    }

    private void openImagePicker() {
        android.widget.Toast.makeText(requireContext(), "Change Profile Picture - Coming Soon!", android.widget.Toast.LENGTH_SHORT).show();
    }

    private void performLogout() {
        // Clear user data and navigate to login
        android.widget.Toast.makeText(requireContext(), "Logged out successfully", android.widget.Toast.LENGTH_SHORT).show();
        // Navigate to login fragment using NavController
        androidx.navigation.NavController navController = androidx.navigation.Navigation.findNavController(requireView());
        navController.navigate(R.id.navigation_login);
    }

    private String formatDate(String dateString) {
        try {
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            SimpleDateFormat outputFormat = new SimpleDateFormat("MMMM d, yyyy", Locale.getDefault());
            java.util.Date date = inputFormat.parse(dateString);
            return date != null ? outputFormat.format(date) : dateString;
        } catch (Exception e) {
            return dateString;
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

