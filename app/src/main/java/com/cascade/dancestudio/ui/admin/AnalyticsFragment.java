package com.cascade.dancestudio.ui.admin;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.cascade.dancestudio.databinding.FragmentAnalyticsBinding;
import com.cascade.dancestudio.ui.viewmodel.AdminDashboardViewModel;
import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class AnalyticsFragment extends Fragment {

    private FragmentAnalyticsBinding binding;
    private AdminDashboardViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentAnalyticsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(AdminDashboardViewModel.class);

        observeViewModel();
    }

    private void observeViewModel() {
        viewModel.studioStats.observe(getViewLifecycleOwner(), stats -> {
            if (stats != null) {
                // Update analytics UI with stats
                binding.tvTotalRevenue.setText("Руб." + String.format("%.2f", stats.getTotalRevenue()));
                binding.tvTotalUsers.setText(String.valueOf(stats.getTotalUsers()));
                binding.tvActiveUsers.setText(String.valueOf(stats.getActiveUsers()));
                binding.tvTotalClasses.setText(String.valueOf(stats.getTotalClasses()));
            }
        });

        viewModel.isLoading.observe(getViewLifecycleOwner(), isLoading -> {
            if (isLoading != null) {
                binding.progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
                binding.analyticsContent.setVisibility(isLoading ? View.GONE : View.VISIBLE);
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
