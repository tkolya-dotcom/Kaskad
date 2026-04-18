package com.cascade.dancestudio.games.ui.minigames.pose;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/**
 * Кастомное представление для отображения куклы в игре поз
 */
public class DollView extends View {

    private Paint paint;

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
        paint = new Paint();
        paint.setColor(Color.BLUE);
        paint.setStyle(Paint.Style.FILL);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        // Рисуем простую куклу (голова, тело, руки, ноги)
        int headRadius = 50;
        int bodyHeight = 100;
        int limbWidth = 20;

        // Голова
        canvas.drawCircle(centerX, centerY - bodyHeight/2 - headRadius, headRadius, paint);

        // Тело
        canvas.drawRect(centerX - limbWidth/2, centerY - bodyHeight/2,
                       centerX + limbWidth/2, centerY + bodyHeight/2, paint);

        // Руки
        canvas.drawRect(centerX - limbWidth/2 - 40, centerY - bodyHeight/4,
                       centerX + limbWidth/2 - 40, centerY + bodyHeight/4, paint);
        canvas.drawRect(centerX - limbWidth/2 + 40, centerY - bodyHeight/4,
                       centerX + limbWidth/2 + 40, centerY + bodyHeight/4, paint);

        // Ноги
        canvas.drawRect(centerX - limbWidth/2 - 15, centerY + bodyHeight/2,
                       centerX + limbWidth/2 - 15, centerY + bodyHeight/2 + 60, paint);
        canvas.drawRect(centerX - limbWidth/2 + 15, centerY + bodyHeight/2,
                       centerX + limbWidth/2 + 15, centerY + bodyHeight/2 + 60, paint);
    }
}
