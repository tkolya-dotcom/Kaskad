package com.cascade.dancestudio.ui.teachers;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.bumptech.glide.Glide;
import com.cascade.dancestudio.R;
import com.cascade.dancestudio.data.repository.DashboardRepository;
import com.cascade.dancestudio.databinding.FragmentTeachersDashboardBinding;
import com.cascade.dancestudio.ui.adapters.ClassesAdapter;
import com.cascade.dancestudio.ui.adapters.MessagesAdapter;
import com.cascade.dancestudio.ui.common.NewsAdapter;

import com.cascade.dancestudio.ui.viewmodel.TeachersDashboardViewModel;
import com.cascade.dancestudio.data.local.PreferencesManager;
import dagger.hilt.android.AndroidEntryPoint;

import javax.inject.Inject;

@AndroidEntryPoint
public class TeachersDashboardFragment extends Fragment {

    @Inject
    PreferencesManager preferencesManager;

    private FragmentTeachersDashboardBinding binding;

    @Inject
    TeachersDashboardViewModel viewModel;

    private ClassesAdapter classesAdapter;
    private MessagesAdapter messagesAdapter;
    private NewsAdapter newsAdapter;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentTeachersDashboardBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        setupRecyclerViews();
        observeViewModel();
        setupClickListeners();
    }

    private void setupRecyclerViews() {
        
        classesAdapter = new ClassesAdapter(classItem -> {
            // Handle class selection
            viewModel.selectClass(classItem.getId());
        });
        binding.rvClasses.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvClasses.setAdapter(classesAdapter);

        
        String currentUserId = ""; // TODO: Get current user ID from authentication
        messagesAdapter = new MessagesAdapter(currentUserId, message -> {

            viewModel.openChat(message.getRoomId());
        });
        binding.rvMessages.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvMessages.setAdapter(messagesAdapter);
    }

    private void observeViewModel() {
        
        
    }

    private void setupClickListeners() {
        binding.btnMarkAttendance.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_teachers_dashboard_to_attendance);
        });

        binding.btnViewSchedule.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_teachers_dashboard_to_schedule);
        });

        binding.btnCreatePost.setOnClickListener(v -> {
            // TODO: Navigate to create post screen when implemented
        });

        binding.btnViewAllClasses.setOnClickListener(v -> {
            // TODO: Navigate to all classes screen when implemented
        });

        binding.btnViewAllMessages.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.action_teachers_dashboard_to_chat);
        });

        binding.btnManageCostumes.setOnClickListener(v -> {
            // TODO: Navigate to costume management screen when implemented
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

