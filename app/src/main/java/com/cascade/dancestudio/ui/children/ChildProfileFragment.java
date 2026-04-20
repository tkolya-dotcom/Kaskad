package com.cascade.dancestudio.ui.children;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.cascade.dancestudio.databinding.FragmentChildProfileBinding;
import com.cascade.dancestudio.ui.viewmodel.ProfileViewModel;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class ChildProfileFragment extends Fragment {

    private FragmentChildProfileBinding binding;
    private ProfileViewModel viewModel;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        viewModel = new ViewModelProvider(this).get(ProfileViewModel.class);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentChildProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        setupViews();
        observeViewModel();
    }

    private void setupViews() {
        // Setup child profile specific views
        // This would include child-specific profile information and settings
    }

    private void observeViewModel() {
        // Observe profile data changes
        viewModel.getUserProfile().observe(getViewLifecycleOwner(), profile -> {
            if (profile != null) {
                // Update UI with profile data
                updateProfileUI(profile);
            }
        });
    }

    private void updateProfileUI(Object profile) {
        // Update the UI with profile information
        // This would bind profile data to the views
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
