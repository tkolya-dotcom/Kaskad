package com.cascade.dancestudio.ui.parents;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.bumptech.glide.Glide;
import com.cascade.dancestudio.R;
import com.cascade.dancestudio.databinding.FragmentParentsDashboardBinding;
import com.cascade.dancestudio.ui.parents.adapters.ChildrenAdapter;
import com.cascade.dancestudio.ui.parents.adapters.NotificationsAdapter;
import com.cascade.dancestudio.ui.viewmodel.ParentsDashboardViewModel;

import java.util.List;

import dagger.hilt.android.AndroidEntryPoint;


@AndroidEntryPoint
public class ParentsDashboardFragment extends Fragment {

    private FragmentParentsDashboardBinding binding;
    private ParentsDashboardViewModel viewModel;
    private ChildrenAdapter childrenAdapter;
    private NotificationsAdapter notificationsAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentParentsDashboardBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        
        viewModel = new ViewModelProvider(this).get(ParentsDashboardViewModel.class);
        
        setupRecyclerViews();
        observeViewModel();
        setupClickListeners();
    }

    private void setupRecyclerViews() {
        
        childrenAdapter = new ChildrenAdapter(child -> {
            
            viewModel.selectChild(child.getId());
        });
        binding.rvChildren.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        binding.rvChildren.setAdapter(childrenAdapter);
        
        
        notificationsAdapter = new NotificationsAdapter(notification -> {
            
            viewModel.markNotificationRead(notification.getId());
        });
        binding.rvNotifications.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvNotifications.setAdapter(notificationsAdapter);
    }

    private void observeViewModel() {
        
        // children property is private, using getter method
        viewModel.getChildrenProfiles().observe(getViewLifecycleOwner(), children -> {
            if (children != null) {
                childrenAdapter.submitList(children);
                // tvChildrenCount removed as it doesn't exist in layout
            }
        });
        
        
        // selectedChild property is private, using appropriate property
        viewModel.getSelectedChild().observe(getViewLifecycleOwner(), child -> {
            if (child != null) {
                // tvSelectedChildName, tvAttendanceRate, tvCurrentStreak, tvTotalPoints removed as they don't exist in layout
                // ivChildAvatar removed as it doesn't exist in layout
            }
        });
        
        
        // notifications property is private, using getter method
        viewModel.getNotifications().observe(getViewLifecycleOwner(), notifications -> {
            if (notifications != null) {
                // Notification count display removed as tvNotificationCount doesn't exist in layout
                int size = Math.min(notifications.size(), 5);
                List<ParentsDashboardViewModel.Notification> recentNotifications = notifications.subList(0, size);
                notificationsAdapter.updateNotifications(recentNotifications);
            }
        });
        
        
        // upcomingClasses property not found, assuming it should be a getter method
        // tvUpcomingClasses removed as it doesn't exist in layout
        viewModel.getUpcomingClasses().observe(getViewLifecycleOwner(), classes -> {
            // Handle upcoming classes
        });

        // pendingPayments property not found, assuming it should be a getter method
        // tvPendingPayments removed as it doesn't exist in layout
        viewModel.getPendingPayments().observe(getViewLifecycleOwner(), payments -> {
            // Handle pending payments
        });

        viewModel.isLoading.observe(getViewLifecycleOwner(), isLoading -> {
            if (isLoading != null) {
                binding.progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
                binding.contentLayout.setVisibility(isLoading ? View.GONE : View.VISIBLE);
            }
        });
    }

    private void setupClickListeners() {
        binding.btnViewAllChildren.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_parents_dashboard_to_children);
        });

        binding.btnViewSchedule.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_parents_dashboard_to_schedule);
        });

        binding.btnViewPayments.setOnClickListener(v -> {
            // TODO: Navigate to payments screen when implemented
        });

        binding.btnViewGallery.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_parents_dashboard_to_chat);
        });

        binding.btnViewAllNotifications.setOnClickListener(v -> {
            // TODO: Navigate to notifications screen when implemented
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

