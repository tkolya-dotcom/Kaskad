package com.cascade.dancestudio.ui.settings;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.cascade.dancestudio.R;
import com.cascade.dancestudio.utils.LocaleManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class LanguageAdapter extends RecyclerView.Adapter<LanguageAdapter.LanguageViewHolder> {

    public interface OnLanguageSelectedListener {
        void onLanguageSelected(String languageCode);
    }

    private final Context context;
    private final LocaleManager localeManager;
    private final OnLanguageSelectedListener listener;
    private final List<String> languageCodes;
    private String selectedLanguage;

    public LanguageAdapter(Context context, LocaleManager localeManager, OnLanguageSelectedListener listener) {
        this.context = context;
        this.localeManager = localeManager;
        this.listener = listener;
        this.languageCodes = new ArrayList<>(localeManager.getSupportedLanguages().keySet());
        this.selectedLanguage = localeManager.getCurrentLanguage();
    }

    @NonNull
    @Override
    public LanguageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_language, parent, false);
        return new LanguageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LanguageViewHolder holder, int position) {
        String languageCode = languageCodes.get(position);
        String languageName = localeManager.getLanguageDisplayName(languageCode);

        holder.tvLanguageName.setText(languageName);
        holder.tvLanguageCode.setText(languageCode);
        holder.rbSelected.setChecked(languageCode.equals(selectedLanguage));

        // Set flag icon based on language
        int flagResId = getFlagResource(languageCode);
        holder.ivFlag.setImageResource(flagResId);

        holder.itemView.setOnClickListener(v -> {
            selectedLanguage = languageCode;
            notifyDataSetChanged();
            listener.onLanguageSelected(languageCode);
        });
    }

    @Override
    public int getItemCount() {
        return languageCodes.size();
    }

    public void setSelectedLanguage(String languageCode) {
        this.selectedLanguage = languageCode;
        notifyDataSetChanged();
    }

    private int getFlagResource(String languageCode) {
        switch (languageCode) {
            case "en":
                return R.drawable.ic_flag_us;
            case "ru":
                return R.drawable.ic_flag_ru;
            default:
                return R.drawable.ic_language; // Default language icon
        }
    }

    static class LanguageViewHolder extends RecyclerView.ViewHolder {
        ImageView ivFlag;
        TextView tvLanguageName;
        TextView tvLanguageCode;
        RadioButton rbSelected;

        LanguageViewHolder(@NonNull View itemView) {
            super(itemView);
            ivFlag = itemView.findViewById(R.id.iv_flag);
            tvLanguageName = itemView.findViewById(R.id.tv_language_name);
            tvLanguageCode = itemView.findViewById(R.id.tv_language_code);
            rbSelected = itemView.findViewById(R.id.rb_selected);
        }
    }
}
