package com.cascade.dancestudio;

import android.view.Gravity;
import android.widget.LinearLayout;
import androidx.databinding.BindingAdapter;

public class BindingAdapters {

    @BindingAdapter("android:layout_gravity")
    public static void setLayoutGravity(LinearLayout view, int gravity) {
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) view.getLayoutParams();
        params.gravity = gravity;
        view.setLayoutParams(params);
    }
}
