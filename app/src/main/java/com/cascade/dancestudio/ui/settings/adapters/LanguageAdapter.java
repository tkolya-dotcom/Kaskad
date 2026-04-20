package com.cascade.dancestudio.ui.settings.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.cascade.dancestudio.databinding.ItemLanguageBinding;
import com.cascade.dancestudio.utils.LocaleManager;

import java.util.AbstractMap;
import java.util.List;


public class LanguageAdapter extends ListAdapter<AbstractMap.SimpleEntry<String, String>, LanguageAdapter.LanguageViewHolder> {

    private final String currentLanguage;
    private final OnLanguageSelectedListener onLanguageSelected;
    private String selectedLanguage;

    public interface OnLanguageSelectedListener {
        void onLanguageSelected(String languageCode);
    }

    public LanguageAdapter(String currentLanguage, OnLanguageSelectedListener onLanguageSelected) {
        super(new LanguageDiffCallback());
        this.currentLanguage = currentLanguage;
        this.onLanguageSelected = onLanguageSelected;
        this.selectedLanguage = currentLanguage;
    }

    @NonNull
    @Override
    public LanguageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemLanguageBinding binding = ItemLanguageBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new LanguageViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull LanguageViewHolder holder, int position) {
        holder.bind(getItem(position));
    }

    public String getSelectedLanguage() {
        return !selectedLanguage.equals(currentLanguage) ? selectedLanguage : null;
    }

    public class LanguageViewHolder extends RecyclerView.ViewHolder {

        private final ItemLanguageBinding binding;

        public LanguageViewHolder(ItemLanguageBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(AbstractMap.SimpleEntry<String, String> language) {
            String languageCode = language.getKey();
            String languageName = language.getValue();

            binding.tvLanguageName.setText(languageName);
            binding.tvLanguageCode.setText("(" + languageCode + ")");

            
            binding.rbSelected.setChecked(languageCode.equals(selectedLanguage));

            
            binding.getRoot().setOnClickListener(v -> {
                if (!languageCode.equals(selectedLanguage)) {
                    
                    int previousPosition = getCurrentList().indexOf(new AbstractMap.SimpleEntry<>(selectedLanguage, ""));
                    if (previousPosition != -1) {
                        notifyItemChanged(previousPosition);
                    }

                    
                    selectedLanguage = languageCode;
                    binding.rbSelected.setChecked(true);
                    onLanguageSelected.onLanguageSelected(languageCode);
                }
            });

            
            binding.rbSelected.setOnClickListener(v -> {
                if (!languageCode.equals(selectedLanguage)) {
                    
                    int previousPosition = getCurrentList().indexOf(new AbstractMap.SimpleEntry<>(selectedLanguage, ""));
                    if (previousPosition != -1) {
                        notifyItemChanged(previousPosition);
                    }

                    
                    selectedLanguage = languageCode;
                    onLanguageSelected.onLanguageSelected(languageCode);
                }
            });
        }
    }

    private static class LanguageDiffCallback extends DiffUtil.ItemCallback<AbstractMap.SimpleEntry<String, String>> {
        @Override
        public boolean areItemsTheSame(
                @NonNull AbstractMap.SimpleEntry<String, String> oldItem,
                @NonNull AbstractMap.SimpleEntry<String, String> newItem
        ) {
            return oldItem.getKey().equals(newItem.getKey());
        }

        @Override
        public boolean areContentsTheSame(
                @NonNull AbstractMap.SimpleEntry<String, String> oldItem,
                @NonNull AbstractMap.SimpleEntry<String, String> newItem
        ) {
            return oldItem.equals(newItem);
        }
    }
}

