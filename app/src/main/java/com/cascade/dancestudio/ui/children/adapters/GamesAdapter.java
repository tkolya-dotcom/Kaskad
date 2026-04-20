package com.cascade.dancestudio.ui.children.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.cascade.dancestudio.data.remote.dto.Game;
import com.cascade.dancestudio.databinding.ItemGameBinding;
import com.bumptech.glide.Glide;


public class GamesAdapter extends ListAdapter<Game, GamesAdapter.GameViewHolder> {

    private final OnGameClickListener onItemClick;

    public interface OnGameClickListener {
        void onGameClick(Game game);
    }

    public GamesAdapter(OnGameClickListener onItemClick) {
        super(new GameDiffCallback());
        this.onItemClick = onItemClick;
    }

    @Override
    public GameViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        ItemGameBinding binding = ItemGameBinding.inflate(
            LayoutInflater.from(parent.getContext()),
            parent,
            false
        );
        return new GameViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(GameViewHolder holder, int position) {
        holder.bind(getItem(position));
    }

    public class GameViewHolder extends RecyclerView.ViewHolder {

        private final ItemGameBinding binding;

        public GameViewHolder(ItemGameBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Game game) {
            // gameName and gameDescription removed as they don't exist in item_game.xml
            
            
            Glide.with(binding.getRoot().getContext())
                .load(game.getImageUrl())
                .placeholder(com.cascade.dancestudio.R.drawable.ic_games)
                .centerCrop()
                .into(binding.ivGameIcon);
            
            
            // progressBar and progressText removed as they don't exist in item_game.xml
            
            binding.getRoot().setOnClickListener(v -> {
                onItemClick.onGameClick(game);
            });
        }
    }

    public static class GameDiffCallback extends DiffUtil.ItemCallback<Game> {
        @Override
        public boolean areItemsTheSame(Game oldItem, Game newItem) {
            return oldItem.getId().equals(newItem.getId());
        }

        @Override
        public boolean areContentsTheSame(Game oldItem, Game newItem) {
            return oldItem.equals(newItem);
        }
    }
}

