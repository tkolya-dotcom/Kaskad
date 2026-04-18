package com.cascade.dancestudio.games.contract;

import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.cascade.dancestudio.games.data.models.GameResult;
import com.cascade.dancestudio.games.data.models.LeaderboardCategory;
import com.cascade.dancestudio.games.data.models.Player;
import com.cascade.dancestudio.data.model.UserProfile;
import java.util.List;

/**
 * Основной интерфейс для интеграции модуля игр с основным приложением.
 * Основное приложение должно реализовать этот интерфейс и передать
 * его реализацию при запуске игр через GamesEntry.
 */
public interface IGameHost extends Parcelable {

    /**
     * Возвращает профиль текущего пользователя.
     * Используется для отображения имени и аватара в играх.
     */
    @NonNull
    UserProfile getCurrentUserProfile();

    /**
     * Возвращает список друзей текущего пользователя.
     * Используется для отображения персонального рейтинга.
     */
    @NonNull
    List<UserProfile> getFriends();

    /**
     * Вызывается при завершении игры.
     * @param gameType Тип игры (RHYTHM, ECHO, POSE, и т.д.)
     * @param score Набранные очки
     * @param isNewHighScore Является ли результат новым рекордом
     */
    void onGameFinished(@NonNull String gameType, int score, boolean isNewHighScore);

    /**
     * Вызывается при нажатии кнопки "Назад" в игровом меню.
     * Позволяет основному приложению корректно завершить модуль игр.
     */
    void navigateBack();
}
