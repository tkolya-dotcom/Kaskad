package com.cascade.dancestudio.ui.common;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.VideoView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import com.cascade.dancestudio.R;

public class SplashScreenFragment extends Fragment {

    private static final long SPLASH_DELAY = 2000; // 2 seconds
    private VideoView videoLogo;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.activity_splash, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        videoLogo = view.findViewById(R.id.video_logo);

        // Set up video logo
        setupVideoLogo();

        // Delay for splash screen, then navigate to login
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (getView() != null) {
                Navigation.findNavController(getView()).navigate(R.id.action_splash_to_login);
            }
        }, SPLASH_DELAY);
    }

    private void setupVideoLogo() {
        if (videoLogo != null) {
            // Set video URI from raw resources
            String videoPath = "android.resource://" + requireContext().getPackageName() + "/" + R.raw.image_text;
            videoLogo.setVideoURI(Uri.parse(videoPath));

            // Set up video completion listener
            videoLogo.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    // Loop the video
                    videoLogo.start();
                }
            });

            // Set up video prepared listener
            videoLogo.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                @Override
                public void onPrepared(MediaPlayer mp) {
                    // Set video to loop
                    mp.setLooping(true);
                    // Start playing
                    videoLogo.start();
                }
            });

            // Handle video errors
            videoLogo.setOnErrorListener(new MediaPlayer.OnErrorListener() {
                @Override
                public boolean onError(MediaPlayer mp, int what, int extra) {
                    // If video fails to load, just continue with splash screen
                    return true;
                }
            });
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (videoLogo != null) {
            videoLogo.pause();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (videoLogo != null) {
            videoLogo.resume();
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (videoLogo != null) {
            videoLogo.stopPlayback();
        }
    }
}
