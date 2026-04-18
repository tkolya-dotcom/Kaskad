package com.cascade.dancestudio.games.contract;

import android.content.Context;
import android.widget.Toast;
import androidx.fragment.app.FragmentManager;
import com.cascade.dancestudio.data.model.UserProfile;
import com.cascade.dancestudio.games.data.models.GameResult;
import com.cascade.dancestudio.games.data.models.LeaderboardCategory;
import com.cascade.dancestudio.games.data.models.Player;
import java.util.List;

/**
 * Базовая реализация IGameHost с общими методами
 */
public abstract class GameHostBase implements IGameHost {

    protected final Context context;
    protected final FragmentManager fragmentManager;

    public GameHostBase(Context context, FragmentManager fragmentManager) {
        this.context = context;
        this.fragmentManager = fragmentManager;
    }

    @Override
    public Player getCurrentPlayer() {
        // В реальном приложении здесь будет получение данных из ViewModel или репозитория
        // Пока возвращаем гостевого игрока
        return Player.guest();
    }

    @Override
    public List<Player> getFriends() {
        // В реальном приложении здесь будет получение списка друзей
        // Пока возвращаем пустой список
        return java.util.Collections.emptyList();
    }

    @Override
    public void onGameFinished(String gameType, int score, boolean isNewHighScore) {
        // Сохраняем результат игры
        // В реальном приложении здесь будет вызов репозитория для сохранения
        showNotification("Игра завершена! Очки: " + score);
    }

    @Override
    public void navigateBack() {
        // Закрываем фрагмент игр
        fragmentManager.popBackStack();
    }

    @Override
    public void showNotification(String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }
}
