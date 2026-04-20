package com.cascade.dancestudio.ui.children.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.cascade.dancestudio.R;
import com.cascade.dancestudio.data.model.Achievement;
import java.util.ArrayList;
import java.util.List;

public class AchievementsAdapter extends RecyclerView.Adapter<AchievementsAdapter.AchievementViewHolder> {

    private List<Achievement> achievements = new ArrayList<>();

    @NonNull
    @Override
    public AchievementViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_achievement, parent, false);
        return new AchievementViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AchievementViewHolder holder, int position) {
        Achievement achievement = achievements.get(position);
        holder.bind(achievement);
    }

    @Override
    public int getItemCount() {
        return achievements.size();
    }

    public void setAchievements(List<Achievement> achievements) {
        this.achievements = achievements != null ? achievements : new ArrayList<>();
        notifyDataSetChanged();
    }

    static class AchievementViewHolder extends RecyclerView.ViewHolder {
        private final ImageView achievementIcon;
        private final TextView achievementTitle;
        private final TextView achievementDescription;
        private final View lockedOverlay;

        public AchievementViewHolder(@NonNull View itemView) {
            super(itemView);
            achievementIcon = itemView.findViewById(R.id.achievementIcon);
            achievementTitle = itemView.findViewById(R.id.achievementTitle);
            achievementDescription = itemView.findViewById(R.id.achievementDescription);
            lockedOverlay = itemView.findViewById(R.id.lockedOverlay);
        }

        public void bind(Achievement achievement) {
            achievementTitle.setText(achievement.getTitle());
            achievementDescription.setText(achievement.getDescription());

            if (achievement.isUnlocked()) {
                lockedOverlay.setVisibility(View.GONE);
                achievementTitle.setAlpha(1.0f);
                achievementDescription.setAlpha(1.0f);

                // Load achievement icon if available
                if (achievement.getIconUrl() != null && !achievement.getIconUrl().isEmpty()) {
                    Glide.with(itemView.getContext())
                            .load(achievement.getIconUrl())
                            .placeholder(R.drawable.ic_logo)
                            .into(achievementIcon);
                } else {
                    achievementIcon.setImageResource(R.drawable.ic_logo);
                }
            } else {
                lockedOverlay.setVisibility(View.VISIBLE);
                achievementTitle.setAlpha(0.5f);
                achievementDescription.setAlpha(0.5f);
                achievementIcon.setImageResource(R.drawable.ic_settings); // Use a lock icon or similar
            }
        }
    }
}
