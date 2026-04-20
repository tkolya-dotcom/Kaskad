package com.cascade.dancestudio.ui.teachers;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.cascade.dancestudio.databinding.FragmentAttendanceBinding;
import com.cascade.dancestudio.ui.viewmodel.AttendanceViewModel;

import java.util.ArrayList;
import java.util.List;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class AttendanceFragment extends Fragment {

    private FragmentAttendanceBinding binding;
    private AttendanceViewModel viewModel;
    private AttendanceAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentAttendanceBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(AttendanceViewModel.class);

        setupFilters();
        setupRecyclerView();
        observeViewModel();
        loadInitialData();
    }

    private void setupFilters() {
        // Setup groups spinner
        List<String> groups = new ArrayList<>();
        groups.add("Все группы");
        groups.add("Группа A");
        groups.add("Группа B");
        groups.add("Группа C");

        ArrayAdapter<String> groupAdapter = new ArrayAdapter<>(requireContext(),
            android.R.layout.simple_spinner_item, groups);
        groupAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerClass.setAdapter(groupAdapter);

        binding.spinnerClass.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedGroup = groups.get(position);
                viewModel.setSelectedGroup(selectedGroup);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
            }
        });

        // Setup date spinner (simplified)
        List<String> dates = new ArrayList<>();
        dates.add("Сегодня");
        dates.add("Вчера");
        dates.add("Неделя");

        ArrayAdapter<String> dateAdapter = new ArrayAdapter<>(requireContext(),
            android.R.layout.simple_spinner_item, dates);
        dateAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerDate.setAdapter(dateAdapter);
    }

    private void setupRecyclerView() {
        binding.rvAttendance.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new AttendanceAdapter();
        binding.rvAttendance.setAdapter(adapter);
    }

    private void observeViewModel() {
        viewModel.getAttendanceSummary().observe(getViewLifecycleOwner(), summary -> {
            if (summary != null) {
                updateMetricsDisplay(summary);
            }
        });

        viewModel.getStudentAttendanceList().observe(getViewLifecycleOwner(), attendanceList -> {
            if (attendanceList != null) {
                adapter.setAttendanceList(attendanceList);
            }
        });

        viewModel.getIsLoading().observe(getViewLifecycleOwner(), isLoading -> {
            // Handle loading state
            binding.rvAttendance.setVisibility(isLoading ? View.GONE : View.VISIBLE);
        });

        viewModel.getErrorMessage().observe(getViewLifecycleOwner(), errorMessage -> {
            if (errorMessage != null && !errorMessage.isEmpty()) {
                Toast.makeText(requireContext(), errorMessage, Toast.LENGTH_LONG).show();
            }
        });
    }

    private void updateMetricsDisplay(com.cascade.dancestudio.data.model.AttendanceSummary summary) {
        binding.tvPresentCount.setText("Присутствуют: " + summary.getPresentToday());
        binding.tvAbsentCount.setText("Отсутствуют: " + summary.getAbsentToday());
    }

    private void loadInitialData() {
        viewModel.setSelectedGroup("Все группы");
        viewModel.setSelectedDate("today");
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
