package com.cascade.dancestudio.games.contract;

import android.content.Context;
import android.widget.Toast;

import androidx.fragment.app.FragmentManager;

import com.cascade.dancestudio.data.model.UserProfile;

import java.util.Collections;
import java.util.List;

/**
 * Minimal shared implementation for game-host screens inside the main app.
 */
public abstract class GameHostBase implements IGameHost {

    protected final Context context;
    protected final FragmentManager fragmentManager;

    public GameHostBase(Context context, FragmentManager fragmentManager) {
        this.context = context;
        this.fragmentManager = fragmentManager;
    }

    @Override
    public UserProfile getCurrentUserProfile() {
        return new UserProfile("guest", "Guest", null, 1, 0);
    }

    @Override
    public List<UserProfile> getFriends() {
        return Collections.emptyList();
    }

    @Override
    public void onGameFinished(String gameType, int score, boolean isNewHighScore) {
        showNotification("Игра завершена! Очки: " + score);
    }

    @Override
    public void navigateBack() {
        fragmentManager.popBackStack();
    }

    protected void showNotification(String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }
}
