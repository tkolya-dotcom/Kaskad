package com.cascade.dancestudio.ui.children.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.cascade.dancestudio.data.remote.dto.UserBadge
import com.cascade.dancestudio.databinding.ItemBadgeBinding
import com.bumptech.glide.Glide

/**
 * Adapter for displaying badges in the children's dashboard
 */
class BadgesAdapter : ListAdapter<UserBadge, BadgesAdapter.BadgeViewHolder>(BadgeDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BadgeViewHolder {
        val binding = ItemBadgeBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BadgeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BadgeViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class BadgeViewHolder(
        private val binding: ItemBadgeBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(badge: UserBadge) {
            binding.badgeName.text = badge.name
            binding.badgeDescription.text = badge.description
            
            // Load badge image
            Glide.with(binding.root.context)
                .load(badge.imageUrl)
                .centerCrop()
                .into(binding.badgeImage)
                
            // Show locked/unlocked state
            binding.lockIcon.visibility = if (badge.isUnlocked) android.view.View.GONE else android.view.View.VISIBLE
            binding.overlay.visibility = if (badge.isUnlocked) android.view.View.GONE else android.view.View.VISIBLE
        }
    }

    class BadgeDiffCallback : DiffUtil.ItemCallback<UserBadge>() {
        override fun areItemsTheSame(oldItem: UserBadge, newItem: UserBadge): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: UserBadge, newItem: UserBadge): Boolean {
            return oldItem == newItem
        }
    }
}