package com.cascade.dancestudio.ui.animated;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AnimatedBackgroundView extends View {

    private static class Particle {
        float x;
        float y;
        float vx;
        float vy;
        float size;

        public Particle(float x, float y, float vx, float vy, float size) {
            this.x = x;
            this.y = y;
            this.vx = vx;
            this.vy = vy;
            this.size = size;
        }
    }

    private final ArrayList<Particle> particles = new ArrayList<>();
    private final Paint bgPaint = new Paint();
    private final Paint gridPaint = new Paint();
    private final Paint particlePaint = new Paint();
    private final Paint linePaint = new Paint();
    private final Random random = new Random();

    private boolean initialized = false;
    private int particleCount = 50; // Further reduced for performance
    private float gridSize = 500f;
    private float maxConnectionDistance = 500f; // Reduced connection distance
    private boolean isVisible = true;
    private long lastFrameTime = 0;
    private static final long FRAME_INTERVAL = 60; // ~30 FPS instead of 60

    public AnimatedBackgroundView(Context context) {
        super(context);
        init();
    }

    public AnimatedBackgroundView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public AnimatedBackgroundView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        // Фон
        bgPaint.setColor(Color.argb(26, 10, 14, 39));

        // Сетка
        gridPaint.setColor(Color.argb(26, 0, 217, 255));
        gridPaint.setStrokeWidth(1f);

        // Частицы
        particlePaint.setColor(Color.argb(153, 0, 217, 255));
        particlePaint.setStyle(Paint.Style.FILL);

        // Соединительные линии
        linePaint.setColor(Color.argb(51, 0, 217, 255));
        linePaint.setStrokeWidth(4f);

        setFocusable(false);
        setClickable(false);
    }

    private void ensureInitialized(int width, int height) {
        if (initialized || width <= 0 || height <= 0) return;

        particles.clear();
        for (int i = 0; i < particleCount; i++) {
            Particle p = new Particle(
                    random.nextFloat() * width,
                    random.nextFloat() * height,
                    (random.nextFloat() - 0.5f) * 2f, // Увеличено с 0.5f на 2f (в 4 раза быстрее)
                    (random.nextFloat() - 0.5f) * 2f, // Увеличено с 0.5f на 2f (в 4 раза быстрее)
                    random.nextFloat() * 5f + 2f
            );
            particles.add(p);
        }

        initialized = true;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int w = getWidth();
        int h = getHeight();
        if (w <= 0 || h <= 0) return;

        ensureInitialized(w, h);

        // Заполнить фон
        canvas.drawRect(0f, 0f, w, h, bgPaint);

        // Нарисовать сетку
        for (int x = 0; x < w; x += (int) gridSize) {
            canvas.drawLine(x, 0f, x, h, gridPaint);
        }
        for (int y = 0; y < h; y += (int) gridSize) {
            canvas.drawLine(0f, y, w, y, gridPaint);
        }

        // Обновить и рисовать частицы
        for (int i = 0; i < particles.size(); i++) {
            Particle p = particles.get(i);

            p.x += p.vx;
            p.y += p.vy;

            // Отскок от границ
            if (p.x < 0 || p.x > w) p.vx *= -1f;
            if (p.y < 0 || p.y > h) p.vy *= -1f;

            // Нарисовать частицу
            canvas.drawCircle(p.x, p.y, p.size, particlePaint);

            // Соединить частицы линиями
            for (int j = i + 1; j < particles.size(); j++) {
                Particle o = particles.get(j);
                float dx = p.x - o.x;
                float dy = p.y - o.y;
                float dist = (float) Math.sqrt(dx * dx + dy * dy);
                if (dist < maxConnectionDistance) {
                    float alphaFactor = 0.2f * (1f - dist / maxConnectionDistance);
                    int alpha = (int) (alphaFactor * 255);
                    linePaint.setAlpha(alpha);
                    canvas.drawLine(p.x, p.y, o.x, o.y, linePaint);
                }
            }
        }

        // Frame rate limiting to prevent ANR
        if (isVisible) {
            long currentTime = System.currentTimeMillis();
            if (currentTime - lastFrameTime >= FRAME_INTERVAL) {
                lastFrameTime = currentTime;
                postInvalidateOnAnimation();
            } else {
                // Schedule next frame at appropriate time
                postDelayed(() -> postInvalidateOnAnimation(), FRAME_INTERVAL - (currentTime - lastFrameTime));
            }
        }
    }

    @Override
    protected void onVisibilityChanged(View changedView, int visibility) {
        super.onVisibilityChanged(changedView, visibility);
        isVisible = visibility == VISIBLE;
        if (isVisible) {
            lastFrameTime = System.currentTimeMillis();
            postInvalidateOnAnimation();
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        isVisible = false;
    }
}