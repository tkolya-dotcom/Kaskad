package com.cascade.dancestudio.ui.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;

import androidx.appcompat.widget.AppCompatButton;

/**
 * Custom button implementing iOS 2025 style glassmorphism effects
 * with liquid glass appearance, floating shadow, and interactive animations.
 */
public class GlassmorphismButton extends AppCompatButton {

    private ObjectAnimator scaleXAnimator;
    private ObjectAnimator scaleYAnimator;

    public GlassmorphismButton(Context context) {
        super(context);
        init();
    }

    public GlassmorphismButton(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public GlassmorphismButton(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    /**
     * Initialize the button with glassmorphism properties
     */
    private void init() {
        // Set elevation and translation Z for floating effect
        setElevation(12f);
        setTranslationZ(12f);

        // Initialize animators
        scaleXAnimator = ObjectAnimator.ofFloat(this, "scaleX", 1f);
        scaleYAnimator = ObjectAnimator.ofFloat(this, "scaleY", 1f);
        scaleXAnimator.setDuration(150);
        scaleYAnimator.setDuration(150);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                animatePress();
                break;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                animateRelease();
                break;
        }
        return super.onTouchEvent(event);
    }

    /**
     * Animate button press (scale down to 0.95)
     */
    private void animatePress() {
        cancelAnimations();

        // Scale down to 0.95
        scaleXAnimator.setFloatValues(getScaleX(), 0.95f);
        scaleYAnimator.setFloatValues(getScaleY(), 0.95f);

        scaleXAnimator.start();
        scaleYAnimator.start();
    }

    /**
     * Animate button release (scale back to 1.0)
     */
    private void animateRelease() {
        cancelAnimations();

        // Scale back to 1.0
        scaleXAnimator.setFloatValues(getScaleX(), 1f);
        scaleYAnimator.setFloatValues(getScaleY(), 1f);

        scaleXAnimator.start();
        scaleYAnimator.start();
    }

    /**
     * Cancel any running animations to prevent conflicts
     */
    private void cancelAnimations() {
        if (scaleXAnimator.isRunning()) {
            scaleXAnimator.cancel();
        }
        if (scaleYAnimator.isRunning()) {
            scaleYAnimator.cancel();
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        // Clean up animations to prevent memory leaks
        cancelAnimations();
    }
}
