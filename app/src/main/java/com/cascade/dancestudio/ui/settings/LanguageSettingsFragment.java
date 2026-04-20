package com.cascade.dancestudio.ui.settings;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.cascade.dancestudio.R;
import com.cascade.dancestudio.databinding.FragmentLanguageSettingsBinding;
import com.cascade.dancestudio.utils.LocaleManager;

import dagger.hilt.android.AndroidEntryPoint;

import javax.inject.Inject;

@AndroidEntryPoint
public class LanguageSettingsFragment extends Fragment implements LanguageAdapter.OnLanguageSelectedListener {

    private FragmentLanguageSettingsBinding binding;
    private LanguageAdapter adapter;
    private String selectedLanguage;

    @Inject
    LocaleManager localeManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentLanguageSettingsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        selectedLanguage = localeManager.getCurrentLanguage();
        setupRecyclerView();
        setupButtons();
    }

    private void setupRecyclerView() {
        adapter = new LanguageAdapter(requireContext(), localeManager, this);
        binding.recyclerViewLanguages.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerViewLanguages.setAdapter(adapter);
    }

    private void setupButtons() {
        binding.btnSystemDefault.setOnClickListener(v -> {
            String systemLanguage = localeManager.getSystemLanguageOrDefault();
            onLanguageSelected(systemLanguage);
        });

        binding.btnCancel.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().onBackPressed();
            }
        });

        binding.btnConfirm.setOnClickListener(v -> {
            applyLanguageChange();
        });
    }

    @Override
    public void onLanguageSelected(String languageCode) {
        selectedLanguage = languageCode;
        adapter.setSelectedLanguage(languageCode);
    }

    private void applyLanguageChange() {
        if (!selectedLanguage.equals(localeManager.getCurrentLanguage())) {
            localeManager.setLanguage(selectedLanguage);
            Toast.makeText(requireContext(), getString(R.string.language_changed), Toast.LENGTH_SHORT).show();

            // Restart the entire application to apply language changes across all activities
            if (getActivity() != null) {
                Intent intent = new Intent(getActivity(), com.cascade.dancestudio.ui.MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                getActivity().finish();
            }
        } else {
            if (getActivity() != null) {
                getActivity().onBackPressed();
            }
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
