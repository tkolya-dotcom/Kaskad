package com.cascade.dancestudio.ui.children;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cascade.dancestudio.R;
import com.cascade.dancestudio.ui.viewmodel.MainViewModel;
// Temporarily commented out due to dance-games module exclusion
// import com.cascade.dancestudio.games.contract.IGameHost;
import com.cascade.dancestudio.data.model.UserProfile;
// import com.cascade.dancestudio.games.ui.leaderboard.LeaderboardFragment;

import java.util.ArrayList;
import java.util.List;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class GamesFragment extends Fragment implements com.cascade.dancestudio.games.contract.IGameHost {

    private MainViewModel viewModel;
    private TextView tvPlayerScore;
    private RecyclerView rvGames;
    private ImageButton btnClose;
    private ImageButton btnLeaderboard;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        viewModel = new ViewModelProvider(this).get(MainViewModel.class);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_games, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initializeViews(view);
        setupGamesList();
        updatePlayerInfo();
        setupClickListeners();
    }

    private void initializeViews(View view) {
        tvPlayerScore = view.findViewById(R.id.tvPlayerScore);
        rvGames = view.findViewById(R.id.rvGames);
        btnClose = view.findViewById(R.id.btnClose);
        btnLeaderboard = view.findViewById(R.id.btnLeaderboard);
    }

    private void setupGamesList() {
        rvGames.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        rvGames.setAdapter(new GamesAdapter(
            getAvailableGames(),
            this::navigateToGame,
            this::getHighScore
        ));
    }

    private void updatePlayerInfo() {
        UserProfile user = getCurrentUserProfile();
        if (tvPlayerScore != null && user != null) {
            tvPlayerScore.setText("Всего очков: " + user.getTotalScore());
        }
    }

    private void setupClickListeners() {
        if (btnClose != null) {
            btnClose.setOnClickListener(v -> navigateBack());
        }
        if (btnLeaderboard != null) {
            btnLeaderboard.setOnClickListener(v -> showLeaderboard());
        }
    }

    private List<GameInfo> getAvailableGames() {
        List<GameInfo> games = new ArrayList<>();
        games.add(new GameInfo("rhythm_sneakers", "Ритм-Кроссовки", "Попадай в ритм!", R.drawable.ic_rhythm_game, R.color.game_rhythm));
        games.add(new GameInfo("dance_echo", "Танцевальное Эхо", "Запомни последовательность!", R.drawable.ic_memory_game, R.color.game_memory));
        games.add(new GameInfo("pose_master", "Мастер Поз", "Повтори позу точно!", R.drawable.ic_pose_game, R.color.game_pose));
        games.add(new GameInfo("style_stylist", "Собери Танцора", "Подбери костюм!", R.drawable.ic_style_game, R.color.game_style));
        games.add(new GameInfo("move_matcher", "Азбука Движений", "Изучай термины!", R.drawable.ic_quiz_game, R.color.game_quiz));
        games.add(new GameInfo("choreographer", "Хореограф", "Создай танец!", R.drawable.ic_choreographer_game, R.color.game_choreographer));
        games.add(new GameInfo("dance_quiz", "Танцевальная Викторина", "Отвечай на вопросы!", R.drawable.ic_quiz_game, R.color.game_quiz));
        games.add(new GameInfo("virtual_dj", "Танцевальный Диджей", "Микшуй музыку!", R.drawable.ic_dj_game, R.color.game_dj));
        return games;
    }

    private long getHighScore(String gameId) {
        // Mock high scores - in real implementation, get from repository
        return (1000 + (long)(Math.random() * 49000));
    }

    private void navigateToGame(GameInfo gameInfo, Integer position) {
        showNotification("Игра " + gameInfo.getName() + " в разработке");
    }

    private void showLeaderboard() {
        // Temporarily disabled due to dance-games module exclusion
        // LeaderboardFragment leaderboardFragment = new LeaderboardFragment();
        // Bundle args = new Bundle();
        // args.putParcelable("game_host", this);
        // leaderboardFragment.setArguments(args);
        // leaderboardFragment.show(getParentFragmentManager(), "leaderboard");
        showNotification("Таблица лидеров временно недоступна");
    }

    // IGameHost implementation
    @Override
    public UserProfile getCurrentUserProfile() {
        // Return guest profile for now - implement real user data later
        return new UserProfile("guest", "Гость", null, 1, 0);
    }

    @Override
    public List<UserProfile> getFriends() {
        return new ArrayList<>();
    }

    @Override
    public void onGameFinished(String gameType, int score, boolean isNewHighScore) {
        showNotification("Игра завершена! Очки: " + score);
        if (isNewHighScore) {
            showNotification("Новый рекорд!");
        }
    }

    public void showNotification(String message) {
        if (getContext() != null) {
            android.widget.Toast.makeText(getContext(), message, android.widget.Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void navigateBack() {
        requireActivity().onBackPressed();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(android.os.Parcel dest, int flags) {
        // Note: This is a simplified implementation. In a real app,
        // you would need to properly serialize the fragment state
        // For now, we'll leave it empty as this is just to fix compilation
    }

    // Inner class for game information
    public static class GameInfo {
        private final String id;
        private final String name;
        private final String description;
        private final int iconResId;
        private final int colorResId;

        public GameInfo(String id, String name, String description, int iconResId, int colorResId) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.iconResId = iconResId;
            this.colorResId = colorResId;
        }

        public String getId() { return id; }
        public String getName() { return name; }
        public String getDescription() { return description; }
        public int getIconResId() { return iconResId; }
        public int getColorResId() { return colorResId; }
    }
}

