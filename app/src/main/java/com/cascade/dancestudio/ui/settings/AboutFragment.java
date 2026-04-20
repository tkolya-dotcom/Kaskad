package com.cascade.dancestudio.ui.settings;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.cascade.dancestudio.R;

public class AboutFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_about, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Set up about information
        TextView appVersion = view.findViewById(R.id.app_version);
        TextView appDescription = view.findViewById(R.id.app_description);
        TextView developerInfo = view.findViewById(R.id.developer_info);

        if (appVersion != null) {
            appVersion.setText("Version 1.0.0");
        }
        if (appDescription != null) {
            appDescription.setText("Welcome to Kaskad Dance Studio, your best dance group.");
            appDescription.setText("Добро пожаловать в Kaskad Dance Studio, вашу лучшую танцевальную группу.");
        }
        if (developerInfo != null) {
            developerInfo.setText("Developed by CNL personally for Kaskad Dance Studio ");
            developerInfo.setText("Разработано CNL специально для танцевальной студии Каскад ");
        }
    }
}
