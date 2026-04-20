package com.cascade.dancestudio.ui.parents;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cascade.dancestudio.R;
import com.cascade.dancestudio.databinding.FragmentChildrenBinding;
import com.cascade.dancestudio.ui.viewmodel.ChildrenDashboardViewModel;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class ChildrenFragment extends Fragment {

    private FragmentChildrenBinding binding;
    private ChildrenDashboardViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentChildrenBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(ChildrenDashboardViewModel.class);

        setupRecyclerView();
        observeViewModel();
    }

    private void setupRecyclerView() {
        binding.recyclerViewChildren.setLayoutManager(new LinearLayoutManager(requireContext()));
        // TODO: Set up adapter for children list
    }

    private void observeViewModel() {
        // TODO: Observe children data
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
