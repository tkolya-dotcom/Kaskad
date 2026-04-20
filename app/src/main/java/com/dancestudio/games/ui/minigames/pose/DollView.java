package com.dancestudio.games.ui.minigames.pose;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/**
 * Minimal local fallback for the pose preview view while the external games module
 * is kept out of the main app build.
 */
public class DollView extends View {

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

    public DollView(Context context) {
        super(context);
        init();
    }

    public DollView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public DollView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        paint.setColor(Color.parseColor("#55C2FF"));
        paint.setStyle(Paint.Style.FILL);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        canvas.drawCircle(centerX, centerY - 100, 30, paint);
        canvas.drawRect(centerX - 20, centerY - 70, centerX + 20, centerY + 30, paint);
        canvas.drawRect(centerX - 55, centerY - 45, centerX - 20, centerY - 20, paint);
        canvas.drawRect(centerX + 20, centerY - 45, centerX + 55, centerY - 20, paint);
        canvas.drawRect(centerX - 18, centerY + 30, centerX - 5, centerY + 90, paint);
        canvas.drawRect(centerX + 5, centerY + 30, centerX + 18, centerY + 90, paint);
    }
}
