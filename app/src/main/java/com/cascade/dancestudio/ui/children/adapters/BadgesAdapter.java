package com.cascade.dancestudio.ui.children.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.cascade.dancestudio.data.remote.dto.UserBadge;
import com.cascade.dancestudio.databinding.ItemBadgeBinding;
import com.bumptech.glide.Glide;


public class BadgesAdapter extends ListAdapter<UserBadge, BadgesAdapter.BadgeViewHolder> {

    public BadgesAdapter() {
        super(new BadgeDiffCallback());
    }

    @Override
    public BadgeViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        ItemBadgeBinding binding = ItemBadgeBinding.inflate(
            LayoutInflater.from(parent.getContext()),
            parent,
            false
        );
        return new BadgeViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(BadgeViewHolder holder, int position) {
        holder.bind(getItem(position));
    }

    public static class BadgeViewHolder extends RecyclerView.ViewHolder {

        private final ItemBadgeBinding binding;

        public BadgeViewHolder(ItemBadgeBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(UserBadge badge) {
            // badgeName and badgeDescription removed as they don't exist in item_badge.xml


            Glide.with(binding.getRoot().getContext())
                .load(badge.getImageUrl())
                .placeholder(com.cascade.dancestudio.R.drawable.ic_star)
                .centerCrop()
                .into(binding.ivBadgeIcon);


            // lockIcon and overlay removed as they don't exist in item_badge.xml
        }
    }

    public static class BadgeDiffCallback extends DiffUtil.ItemCallback<UserBadge> {
        @Override
        public boolean areItemsTheSame(UserBadge oldItem, UserBadge newItem) {
            return oldItem.getId().equals(newItem.getId());
        }

        @Override
        public boolean areContentsTheSame(UserBadge oldItem, UserBadge newItem) {
            return oldItem.equals(newItem);
        }
    }
}

