package com.cascade.dancestudio.ui.children.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.cascade.dancestudio.data.model.Skill;
import com.cascade.dancestudio.databinding.ItemSkillBinding;
import java.util.ArrayList;
import java.util.List;

public class SkillsAdapter extends RecyclerView.Adapter<SkillsAdapter.SkillViewHolder> {

    private List<Skill> skills = new ArrayList<>();

    @NonNull
    @Override
    public SkillViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemSkillBinding binding = ItemSkillBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new SkillViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull SkillViewHolder holder, int position) {
        Skill skill = skills.get(position);
        holder.bind(skill);
    }

    @Override
    public int getItemCount() {
        return skills.size();
    }

    public void setSkills(List<Skill> skills) {
        this.skills = skills;
        notifyDataSetChanged();
    }

    static class SkillViewHolder extends RecyclerView.ViewHolder {

        private final ItemSkillBinding binding;

        public SkillViewHolder(ItemSkillBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Skill skill) {
            binding.tvSkillName.setText(skill.getName());
            binding.tvSkillLevel.setText("Уровень: " + skill.getLevel());
            binding.progressBar.setProgress(skill.getProgress());
            
            // Update visual representation based on progress
            if (skill.getProgress() >= 100) {
                binding.ivSkillIcon.setAlpha(1.0f);
                binding.tvSkillName.setTextColor(binding.tvSkillName.getResources().getColor(android.R.color.white));
            } else {
                binding.ivSkillIcon.setAlpha(0.6f);
                binding.tvSkillName.setTextColor(binding.tvSkillName.getResources().getColor(android.R.color.darker_gray));
            }
        }
    }
}
