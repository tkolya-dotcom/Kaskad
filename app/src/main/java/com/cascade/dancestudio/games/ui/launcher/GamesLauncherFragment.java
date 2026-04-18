package com.cascade.dancestudio.games.ui.launcher;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cascade.dancestudio.R;
import com.cascade.dancestudio.games.contract.IGameHost;

/**
 * Фрагмент лаунчера игр - главный экран выбора игр
 */
public class GamesLauncherFragment extends Fragment {

    private static final String ARG_GAME_HOST = "game_host";
    private IGameHost gameHost;

    public static GamesLauncherFragment newInstance(IGameHost gameHost) {
        GamesLauncherFragment fragment = new GamesLauncherFragment();
        Bundle args = new Bundle();
        args.putParcelable(ARG_GAME_HOST, gameHost);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            gameHost = getArguments().getParcelable(ARG_GAME_HOST);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_games_launcher, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.games_recycler_view);
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 2));

        // Note: GamesAdapter needs to be implemented in the main app
    }
}
