package com.cascade.dancestudio.ui.children;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.cascade.dancestudio.R;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class GamesAdapter extends RecyclerView.Adapter<GamesAdapter.GameViewHolder> {

    private final List<GamesFragment.GameInfo> games;
    private final BiConsumer<GamesFragment.GameInfo, Integer> onGameClick;
    private final Function<String, Long> getHighScore;

    public GamesAdapter(List<GamesFragment.GameInfo> games,
                       BiConsumer<GamesFragment.GameInfo, Integer> onGameClick,
                       Function<String, Long> getHighScore) {
        this.games = games;
        this.onGameClick = onGameClick;
        this.getHighScore = getHighScore;
    }

    @NonNull
    @Override
    public GameViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_game, parent, false);
        return new GameViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GameViewHolder holder, int position) {
        GamesFragment.GameInfo game = games.get(position);
        holder.bind(game, position);
    }

    @Override
    public int getItemCount() {
        return games.size();
    }

    class GameViewHolder extends RecyclerView.ViewHolder {
        private final ImageView ivGameIcon;
        private final TextView tvGameName;
        private final TextView tvGameDescription;
        private final TextView tvHighScore;

        public GameViewHolder(@NonNull View itemView) {
            super(itemView);
            ivGameIcon = itemView.findViewById(R.id.ivGameIcon);
            tvGameName = itemView.findViewById(R.id.tvGameName);
            tvGameDescription = itemView.findViewById(R.id.tvGameDescription);
            tvHighScore = itemView.findViewById(R.id.tvHighScore);
        }

        public void bind(GamesFragment.GameInfo game, int position) {
            ivGameIcon.setImageResource(game.getIconResId());
            tvGameName.setText(game.getName());
            tvGameDescription.setText(game.getDescription());

            long highScore = getHighScore.apply(game.getId());
            tvHighScore.setText("Рекорд: " + highScore);

            itemView.setOnClickListener(v -> onGameClick.accept(game, position));
        }
    }
}
