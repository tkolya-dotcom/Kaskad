package com.cascade.dancestudio;

import android.app.Application;
import android.content.Context;
import com.cascade.dancestudio.utils.LocaleManager;
import dagger.hilt.android.HiltAndroidApp;

import javax.inject.Inject;

@HiltAndroidApp
public class CascadeApplication extends Application {

    @Inject
    LocaleManager localeManager;

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(LocaleManager.initializeLanguageEarly(base));
    }
}
