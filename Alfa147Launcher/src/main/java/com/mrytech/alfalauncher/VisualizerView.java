package com.mrytech.alfalauncher;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;

import java.util.Random;

/**
 * Live Audio Spectrum & Rhythm Wave Visualizer:
 * Renders multiple vertical bars with Alfa Red to Silver/White gradient.
 * When playing (unmuted), smoothly oscillates with music rhythms.
 * When muted or sound off, bars smoothly decay to a low idle baseline (never freezes/hangs).
 * Resumes instantly and fluidly when sound/radio returns.
 */
public class VisualizerView extends View {

    private static final int BAR_COUNT = 24;
    private final float[] barHeights = new float[BAR_COUNT];
    private final float[] targetHeights = new float[BAR_COUNT];
    private final Paint barPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF barRect = new RectF();
    private final Random random = new Random();

    private volatile boolean isPlaying = false;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private boolean isAnimating = false;

    private final Runnable animator = new Runnable() {
        @Override
        public void run() {
            updateBars();
            invalidate();
            if (isAttachedToWindow()) {
                handler.postDelayed(this, 35); // ~28 FPS smooth fluid loop
            }
        }
    };

    public VisualizerView(Context context) {
        super(context);
        init();
    }

    public VisualizerView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        barPaint.setStyle(Paint.Style.FILL);
        for (int i = 0; i < BAR_COUNT; i++) {
            barHeights[i] = 0.06f;
            targetHeights[i] = 0.06f;
        }
    }

    public void setPlaying(boolean playing) {
        this.isPlaying = playing;
        if (!playing) {
            for (int i = 0; i < BAR_COUNT; i++) {
                targetHeights[i] = 0.06f;
            }
        }
        ensureAnimation();
    }

    public boolean isPlaying() {
        return this.isPlaying;
    }

    private void ensureAnimation() {
        if (!isAnimating) {
            isAnimating = true;
            handler.removeCallbacks(animator);
            handler.post(animator);
        }
    }

    private void updateBars() {
        long time = System.currentTimeMillis();
        for (int i = 0; i < BAR_COUNT; i++) {
            if (isPlaying) {
                // Dynamic acoustic wave equation + harmonics
                double wave1 = Math.sin((time * 0.009) + (i * 0.45));
                double wave2 = Math.cos((time * 0.015) + (i * 0.32));
                float noise = random.nextFloat() * 0.22f;
                float combined = (float) ((wave1 * 0.5 + wave2 * 0.3) + 0.5 + noise);
                targetHeights[i] = Math.max(0.12f, Math.min(1.0f, combined));
            } else {
                // Sound off / mute: decay smoothly to flat line
                targetHeights[i] = 0.06f;
            }
            // Smooth spring damping interpolation (0.35 factor ensures no lag upon mute/unmute)
            barHeights[i] += (targetHeights[i] - barHeights[i]) * 0.35f;
        }
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        isAnimating = true;
        handler.removeCallbacks(animator);
        handler.post(animator);
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        isAnimating = false;
        handler.removeCallbacks(animator);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int w = getWidth();
        int h = getHeight();
        if (w <= 0 || h <= 0) return;

        // Gradient from Silver White (top) to Alfa Red (#C8102E) to Dark Red (bottom)
        barPaint.setShader(new LinearGradient(
                0, 0, 0, h,
                new int[]{Color.parseColor("#FFFFFF"), Color.parseColor("#E50000"), Color.parseColor("#99101E")},
                new float[]{0.0f, 0.65f, 1.0f},
                Shader.TileMode.CLAMP));

        float totalSpacing = w * 0.04f;
        float barWidth = (w - totalSpacing) / BAR_COUNT;
        float gap = totalSpacing / (BAR_COUNT - 1);
        float radius = barWidth * 0.35f;

        for (int i = 0; i < BAR_COUNT; i++) {
            float left = i * (barWidth + gap);
            float right = left + barWidth;
            float barH = h * barHeights[i];
            float top = h - barH;
            float bottom = h;

            barRect.set(left, top, right, bottom);
            canvas.drawRoundRect(barRect, radius, radius, barPaint);
        }
    }
}
