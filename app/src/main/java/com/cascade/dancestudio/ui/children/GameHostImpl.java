package com.cascade.dancestudio.ui.children;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.widget.Toast;

import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;

// Temporarily commented out due to dance-games module exclusion
// import com.cascade.dancestudio.games.contract.GameHostBase;
// import com.cascade.dancestudio.games.contract.IGameHost;
// import com.cascade.dancestudio.games.data.models.GameResult;
// import com.cascade.dancestudio.games.data.models.LeaderboardCategory;
// import com.cascade.dancestudio.games.data.models.Player;
import com.cascade.dancestudio.data.model.UserProfile;
import com.cascade.dancestudio.ui.viewmodel.MainViewModel;

import java.util.ArrayList;
import java.util.List;

/**
 * Stub implementation of IGameHost for compilation purposes.
 * The actual implementation is in the dance-games module which is temporarily excluded.
 */
public class GameHostImpl implements Parcelable {

    private final Context context;
    private final FragmentManager fragmentManager;
    private final MainViewModel viewModel;

    public GameHostImpl(Context context, FragmentManager fragmentManager, MainViewModel viewModel) {
        this.context = context;
        this.fragmentManager = fragmentManager;
        this.viewModel = viewModel;
    }

    public UserProfile getCurrentUserProfile() {
        // Stub implementation
        return new UserProfile("guest", "Гость", null, 1, 0);
    }

    public List<UserProfile> getFriends() {
        // Stub implementation
        return new ArrayList<>();
    }

    public void onGameFinished(String gameType, int score, boolean isNewHighScore) {
        // Stub implementation
        showNotification("Игра завершена! Очки: " + score);
    }

    public void navigateBack() {
        // Stub implementation
        fragmentManager.popBackStack();
    }

    public void showNotification(String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        // Stub implementation
    }

    public static final Creator<GameHostImpl> CREATOR = new Creator<GameHostImpl>() {
        @Override
        public GameHostImpl createFromParcel(Parcel in) {
            return new GameHostImpl(null, null, null);
        }

        @Override
        public GameHostImpl[] newArray(int size) {
            return new GameHostImpl[size];
        }
    };
}
