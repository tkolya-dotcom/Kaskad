package com.cascade.dancestudio.ui.children.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.cascade.dancestudio.data.remote.dto.Game
import com.cascade.dancestudio.databinding.ItemGameBinding
import com.bumptech.glide.Glide

/**
 * Adapter for displaying mini-games in the children's dashboard
 */
class GamesAdapter(
    private val onItemClick: (Game) -> Unit
) : ListAdapter<Game, GamesAdapter.GameViewHolder>(GameDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GameViewHolder {
        val binding = ItemGameBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return GameViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GameViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class GameViewHolder(
        private val binding: ItemGameBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(game: Game) {
            binding.gameName.text = game.name
            binding.gameDescription.text = game.description
            
            // Load game image
            Glide.with(binding.root.context)
                .load(game.imageUrl)
                .centerCrop()
                .into(binding.gameImage)
                
            // Show game progress
            binding.progressBar.progress = game.completionPercentage
            binding.progressText.text = "${game.completionPercentage}%"
            
            binding.root.setOnClickListener {
                onItemClick(game)
            }
        }
    }

    class GameDiffCallback : DiffUtil.ItemCallback<Game>() {
        override fun areItemsTheSame(oldItem: Game, newItem: Game): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Game, newItem: Game): Boolean {
            return oldItem == newItem
        }
    }
}