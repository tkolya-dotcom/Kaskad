package com.cascade.dancestudio.ui.animated;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;

public class MatrixRainView extends View {

    private static class TrailPosition {
        int y;
        char character;

        public TrailPosition(int y, char character) {
            this.y = y;
            this.character = character;
        }
    }

    private final Paint paint = new Paint();
    private final Random random = new Random();
    private final ArrayList<Float> drops = new ArrayList<>();
    private final ArrayList<Float> speeds = new ArrayList<>();
    private final ArrayList<LinkedList<TrailPosition>> trails = new ArrayList<>();
    private final char[] characters = "ア イ ウ エ オ カ キ ク ケ コ サ シ ス セ ソ タ チ ツ テ ト ナ ニ ヌ ネ ノ ハ ヒ フ ヘ ホ マ ミ ム メ モ ヤ ユ ヨ ラ リ ル レ ロ ワ ヲ ン ".toCharArray();
    private final String specialWord = "КАСКАД";
    private final char[] specialChars = specialWord.toCharArray();

    private int fontSize = 64;
    private int columns = 0;
    private boolean initialized = false;
    private static final int TRAIL_LENGTH = 10;
    private int specialColumnStart = -1;
    private int specialColumnEnd = -1;
    private static final float SPECIAL_SPEED_MULTIPLIER = 0.05f;
    private int wordLength = 6;

    // Новые переменные для замирания
    private boolean wordAssembled = false;
    private int pauseFrameCounter = 0;
    private static final int PAUSE_DURATION = 60;
    private static final int ALIGNMENT_THRESHOLD = 3;

    public MatrixRainView(Context context) {
        super(context);
        init();
    }

    public MatrixRainView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public MatrixRainView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        // Цвет букв: светло-розовый
        paint.setColor(Color.argb(255, 255, 182, 193));  // #FFB6C1 light pink [web:18]
        paint.setTextSize(64f);
        paint.setAntiAlias(true);
        wordLength = specialChars.length;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int height = getHeight();
        int width = getWidth();
        if (height <= 0 || width <= 0) return;

        if (!initialized) {
            initializeDrops(width);
            initialized = true;
        }

        // Полупрозрачный фон для эффекта следа (светло-голубой оттенок)
        canvas.drawColor(Color.argb(30, 173, 216, 230));  // #ADD8E6 light blue [web:11]

        // Проверяем, выстроилось ли слово в линию
        if (!wordAssembled) {
            checkWordAlignment();
        } else {
            pauseFrameCounter++;
            if (pauseFrameCounter >= PAUSE_DURATION) {
                wordAssembled = false;
                pauseFrameCounter = 0;
            }
        }

        // Рисуем падающие символы со следом
        for (int i = 0; i < drops.size(); i++) {
            char text;

            if (i >= specialColumnStart && i < specialColumnEnd) {
                int charIndex = i - specialColumnStart;
                text = specialChars[charIndex];
            } else {
                text = characters[random.nextInt(characters.length)];
            }

            float x = i * fontSize;
            float y = drops.get(i) * fontSize;

            LinkedList<TrailPosition> trail = trails.get(i);
            trail.addLast(new TrailPosition(Math.round(drops.get(i)), text));

            while (trail.size() > TRAIL_LENGTH) {
                trail.removeFirst();
            }

            // Нарисовать весь след с исчезающей альфой (розовый градиент)
            for (int j = 0; j < trail.size(); j++) {
                TrailPosition tp = trail.get(j);
                float trailY = tp.y * fontSize;

                float alpha = (float) (j + 1) / trail.size();
                int color = Color.argb((int)(alpha * 255), 255, 182, 193);  // Light pink градиент [web:18]
                paint.setColor(color);

                canvas.drawText(String.valueOf(tp.character), x, trailY, paint);
            }

            // Восстановить основной розовый цвет
            paint.setColor(Color.argb(255, 255, 182, 193));  // #FFB6C1 [web:18]
            paint.setAlpha(255);

            if (drops.get(i) * fontSize > getHeight() && random.nextInt(50) > 48) {
                drops.set(i, 0f);
                trail.clear();

                if (i >= specialColumnStart && i < specialColumnEnd && i == specialColumnEnd - 1) {
                    generateNewWordPosition();
                    wordAssembled = false;
                    pauseFrameCounter = 0;
                }
            }

            float speedMultiplier = 1f;

            if (i >= specialColumnStart && i < specialColumnEnd) {
                speedMultiplier = SPECIAL_SPEED_MULTIPLIER;
                if (wordAssembled) {
                    speedMultiplier = 0f;
                }
            }

            drops.set(i, drops.get(i) + speeds.get(i) * speedMultiplier);
        }

        postInvalidateOnAnimation();
    }

    private void checkWordAlignment() {
        if (specialColumnStart < 0 || specialColumnEnd < 0) return;

        float firstLetterY = drops.get(specialColumnStart);
        boolean allAligned = true;

        for (int i = specialColumnStart; i < specialColumnEnd; i++) {
            float letterY = drops.get(i);
            if (Math.abs(letterY - firstLetterY) > ALIGNMENT_THRESHOLD) {
                allAligned = false;
                break;
            }
        }

        if (allAligned) {
            wordAssembled = true;
            pauseFrameCounter = 0;
        }
    }

    private void generateNewWordPosition() {
        int maxStart = columns - wordLength;
        if (maxStart <= 0) {
            specialColumnStart = 0;
        } else {
            specialColumnStart = random.nextInt(maxStart);
        }
        specialColumnEnd = specialColumnStart + wordLength;
    }

    private void initializeDrops(int width) {
        columns = width / fontSize;
        drops.clear();
        speeds.clear();
        trails.clear();

        generateNewWordPosition();

        for (int i = 0; i < columns; i++) {
            drops.add((float) random.nextInt(50));
            float speed = 0.1f + (random.nextFloat() * 1.2f);
            speeds.add(speed);
            trails.add(new LinkedList<>());
        }
    }
}
