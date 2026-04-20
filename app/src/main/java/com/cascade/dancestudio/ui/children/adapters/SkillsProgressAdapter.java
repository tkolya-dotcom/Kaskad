package com.cascade.dancestudio.ui.children.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.cascade.dancestudio.R;
import com.cascade.dancestudio.data.model.SkillProgress;
import java.util.ArrayList;
import java.util.List;

public class SkillsProgressAdapter extends RecyclerView.Adapter<SkillsProgressAdapter.SkillViewHolder> {

    private List<SkillProgress> skills = new ArrayList<>();

    @NonNull
    @Override
    public SkillViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_skill_progress, parent, false);
        return new SkillViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SkillViewHolder holder, int position) {
        SkillProgress skill = skills.get(position);
        holder.bind(skill);
    }

    @Override
    public int getItemCount() {
        return skills.size();
    }

    public void setSkills(List<SkillProgress> skills) {
        this.skills = skills != null ? skills : new ArrayList<>();
        notifyDataSetChanged();
    }

    static class SkillViewHolder extends RecyclerView.ViewHolder {
        private final TextView skillName;
        private final TextView skillLevel;
        private final ProgressBar skillProgress;
        private final TextView skillDescription;

        public SkillViewHolder(@NonNull View itemView) {
            super(itemView);
            skillName = itemView.findViewById(R.id.skillName);
            skillLevel = itemView.findViewById(R.id.skillLevel);
            skillProgress = itemView.findViewById(R.id.skillProgress);
            skillDescription = itemView.findViewById(R.id.skillDescription);
        }

        public void bind(SkillProgress skill) {
            skillName.setText(skill.getName());
            skillLevel.setText("Уровень " + skill.getLevel());
            skillProgress.setProgress(skill.getProgress());
            skillProgress.setMax(100);
            skillDescription.setText(skill.getDescription());
        }
    }
}
