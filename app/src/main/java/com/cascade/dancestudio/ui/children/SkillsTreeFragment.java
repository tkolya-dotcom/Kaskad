package com.cascade.dancestudio.ui.children;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;

import com.cascade.dancestudio.databinding.FragmentSkillsTreeBinding;
import com.cascade.dancestudio.ui.children.adapters.SkillsAdapter;
import com.cascade.dancestudio.ui.viewmodel.ChildrenDashboardViewModel;
import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class SkillsTreeFragment extends Fragment {

    private FragmentSkillsTreeBinding binding;
    private ChildrenDashboardViewModel viewModel;
    private SkillsAdapter skillsAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentSkillsTreeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(ChildrenDashboardViewModel.class);

        setupRecyclerView();
        observeViewModel();

        // Load skills data
        // loadSkillsData(); // Method not implemented, using viewModel instead
    }

    private void setupRecyclerView() {
        skillsAdapter = new SkillsAdapter();
        binding.rvSkills.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvSkills.setAdapter(skillsAdapter);
    }

    private void observeViewModel() {
        viewModel.skills.observe(getViewLifecycleOwner(), skills -> {
            if (skills != null) {
                skillsAdapter.setSkills(skills);
            }
        });

        viewModel.isLoading.observe(getViewLifecycleOwner(), isLoading -> {
            if (isLoading != null) {
                binding.progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
                binding.contentLayout.setVisibility(isLoading ? View.GONE : View.VISIBLE);
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
