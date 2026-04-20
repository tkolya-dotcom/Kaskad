package com.cascade.dancestudio.ui.children;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.cascade.dancestudio.R;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.GridLayoutManager;

import com.bumptech.glide.Glide;
import com.cascade.dancestudio.databinding.FragmentChildrenDashboardBinding;
import com.cascade.dancestudio.ui.children.adapters.BadgesAdapter;
import com.cascade.dancestudio.ui.children.adapters.GamesAdapter;
import com.cascade.dancestudio.ui.viewmodel.ChildrenDashboardViewModel;
import dagger.hilt.android.AndroidEntryPoint;


@AndroidEntryPoint
public class ChildrenDashboardFragment extends Fragment {

    private FragmentChildrenDashboardBinding binding;
    private ChildrenDashboardViewModel viewModel;
    private BadgesAdapter badgesAdapter;
    private GamesAdapter gamesAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentChildrenDashboardBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        
        viewModel = new ViewModelProvider(this).get(ChildrenDashboardViewModel.class);
        
        setupRecyclerViews();
        observeViewModel();
        setupClickListeners();
    }

    private void setupRecyclerViews() {
        
        badgesAdapter = new BadgesAdapter();
        binding.recyclerViewBadges.setLayoutManager(new GridLayoutManager(getContext(), 3));
        binding.recyclerViewBadges.setAdapter(badgesAdapter);
        
        
        gamesAdapter = new GamesAdapter(game -> {
            
            viewModel.launchGame(game.getId());
        });
        binding.recyclerViewGames.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.recyclerViewGames.setAdapter(gamesAdapter);
    }

    private void observeViewModel() {
        
        viewModel.childrenProfile.observe(getViewLifecycleOwner(), profile -> {
            if (profile != null) {
                binding.tvUserName.setText(profile.getFirstName() + " " + profile.getLastName());
                // tvCurrentStreak, tvLongestStreak, tvTotalPoints removed as they don't exist in fragment_children_dashboard.xml
                binding.tvSkillLevel.setText("Level " + profile.getSkillLevel());
                
                
                Glide.with(this)
                    .load(profile.getAvatarUrl())
                    .placeholder(com.cascade.dancestudio.R.drawable.ic_child_avatar)
                    .into(binding.ivUserAvatar);
            }
        });
        
        
        viewModel.badges.observe(getViewLifecycleOwner(), badges -> {
            if (badges != null) {
                // Badges submission - no changes needed
            }
        });
        
        
        viewModel.games.observe(getViewLifecycleOwner(), games -> {
            if (games != null) {
                // Games submission - no changes needed
            }
        });
        
        
        viewModel.isLoading.observe(getViewLifecycleOwner(), isLoading -> {
            if (isLoading != null) {
                binding.progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
                binding.contentLayout.setVisibility(isLoading ? View.GONE : View.VISIBLE);
            }
        });
    }

    private void setupClickListeners() {
        binding.btnViewSkills.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_children_dashboard_to_skills);
        });

        binding.btnViewAllBadges.setOnClickListener(v -> {
            // TODO: Navigate to badges screen when implemented
        });

        binding.btnViewAllGames.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_children_dashboard_to_games);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

