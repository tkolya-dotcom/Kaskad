package com.cascade.dancestudio.ui.children;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager;
import com.cascade.dancestudio.databinding.FragmentMySkillsBinding;
import com.cascade.dancestudio.ui.children.adapters.SkillsProgressAdapter;
import com.cascade.dancestudio.ui.children.adapters.AchievementsAdapter;
import com.cascade.dancestudio.ui.viewmodel.ChildrenDashboardViewModel;
import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class MySkillsFragment extends Fragment {

    private FragmentMySkillsBinding binding;
    private ChildrenDashboardViewModel viewModel;
    private SkillsProgressAdapter skillsAdapter;
    private AchievementsAdapter achievementsAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentMySkillsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(ChildrenDashboardViewModel.class);

        setupUI();
        setupRecyclerViews();
        observeViewModel();
        loadData();
    }

    private void setupUI() {
        // Setup level progress
        binding.levelProgress.setMax(100);
        binding.levelProgress.setProgress(75); // Example progress
        binding.levelText.setText("Уровень 5");
        binding.xpText.setText("750/1000 XP");

        // Setup stats
        binding.statsStreak.setText("7 дней");
        binding.statsClasses.setText("24 занятия");
        binding.statsAchievements.setText("12 достижений");
    }

    private void setupRecyclerViews() {
        // Skills progress RecyclerView
        skillsAdapter = new SkillsProgressAdapter();
        binding.rvSkillsProgress.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvSkillsProgress.setAdapter(skillsAdapter);

        // Achievements RecyclerView
        achievementsAdapter = new AchievementsAdapter();
        binding.rvAchievements.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvAchievements.setAdapter(achievementsAdapter);
    }

    private void observeViewModel() {
        viewModel.skillsProgress.observe(getViewLifecycleOwner(), skills -> {
            if (skills != null) {
                skillsAdapter.setSkills(skills);
            }
        });

        viewModel.achievements.observe(getViewLifecycleOwner(), achievements -> {
            if (achievements != null) {
                achievementsAdapter.setAchievements(achievements);
            }
        });

        viewModel.isLoading.observe(getViewLifecycleOwner(), isLoading -> {
            if (isLoading != null) {
                binding.progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
                binding.contentLayout.setVisibility(isLoading ? View.GONE : View.VISIBLE);
            }
        });
    }

    private void loadData() {
        viewModel.loadSkillsProgress();
        viewModel.loadAchievements();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
