package com.mrytech.alfalauncher;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;

import java.util.Random;

/**
 * Lightweight, non-intrusive Ambient Atmosphere layer:
 * 1. Gentle falling micro rain/mist bokeh particles (rainy evening mood).
 * 2. Subtle 4-second breathing street lamp warmth & headlight glow.
 * Optimized for low CPU on automotive Unisoc chipsets.
 */
public class AmbientEffectView extends View {

    private static final int PARTICLE_COUNT = 38;
    private final float[] pX = new float[PARTICLE_COUNT];
    private final float[] pY = new float[PARTICLE_COUNT];
    private final float[] pSpeed = new float[PARTICLE_COUNT];
    private final float[] pAlpha = new float[PARTICLE_COUNT];
    private final float[] pLength = new float[PARTICLE_COUNT];

    private Paint rainPaint;
    private Paint glowPaint;
    private final Random random = new Random();

    private long startTime;
    private boolean initialized = false;

    private final Handler handler = new Handler();
    private final Runnable animator = new Runnable() {
        @Override
        public void run() {
            invalidate();
            handler.postDelayed(this, 33); // ~30 FPS is smooth and ultra low-overhead
        }
    };

    public AmbientEffectView(Context context) {
        super(context);
        init();
    }

    public AmbientEffectView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        rainPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        rainPaint.setColor(Color.WHITE);
        rainPaint.setStrokeWidth(1.4f);
        rainPaint.setStrokeCap(Paint.Cap.ROUND);

        glowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        glowPaint.setStyle(Paint.Style.FILL);

        startTime = System.currentTimeMillis();
    }

    private void initParticles(int w, int h) {
        for (int i = 0; i < PARTICLE_COUNT; i++) {
            pX[i] = random.nextFloat() * w;
            pY[i] = random.nextFloat() * h;
            pSpeed[i] = 2.5f + random.nextFloat() * 4.5f;
            pAlpha[i] = 0.08f + random.nextFloat() * 0.16f; // Soft & subtle
            pLength[i] = 6f + random.nextFloat() * 12f;
        }
        initialized = true;
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        handler.post(animator);
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        handler.removeCallbacks(animator);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int w = getWidth();
        int h = getHeight();
        if (w <= 0 || h <= 0) return;

        if (!initialized) {
            initParticles(w, h);
        }

        long elapsed = System.currentTimeMillis() - startTime;
        // 4-second sinusoidal breathing cycle (0.0 to 1.0)
        double cycle = (elapsed % 4000) / 4000.0 * 2.0 * Math.PI;
        float breathAlpha = (float) ((Math.sin(cycle) + 1.0) / 2.0); // 0.0 ~ 1.0
        float glowIntensity = 0.08f + (breathAlpha * 0.12f); // 8% to 20% alpha

        // 1. Warm Street Lamp & Wet Cobblestone Glow (Right Side)
        int warmColor = Color.argb((int) (glowIntensity * 255), 255, 175, 75);
        int transColor = Color.TRANSPARENT;
        glowPaint.setShader(new RadialGradient(
                w * 0.88f, h * 0.45f, w * 0.38f,
                warmColor, transColor,
                Shader.TileMode.CLAMP));
        canvas.drawCircle(w * 0.88f, h * 0.45f, w * 0.38f, glowPaint);

        // 2. Soft Headlight Beam Ambient Glow (Left / Front of car)
        int coolGlowColor = Color.argb((int) (glowIntensity * 0.75f * 255), 180, 215, 255);
        glowPaint.setShader(new RadialGradient(
                w * 0.35f, h * 0.62f, w * 0.28f,
                coolGlowColor, transColor,
                Shader.TileMode.CLAMP));
        canvas.drawCircle(w * 0.35f, h * 0.62f, w * 0.28f, glowPaint);

        // 3. Falling micro rain / mist streaks (gentle drift)
        for (int i = 0; i < PARTICLE_COUNT; i++) {
            pY[i] += pSpeed[i];
            pX[i] += pSpeed[i] * 0.25f; // Slight natural wind slant

            if (pY[i] > h) {
                pY[i] = -20f;
                pX[i] = random.nextFloat() * w;
            }
            if (pX[i] > w) {
                pX[i] = 0f;
            }

            rainPaint.setAlpha((int) (pAlpha[i] * 255));
            canvas.drawLine(pX[i], pY[i], pX[i] + pLength[i] * 0.25f, pY[i] + pLength[i], rainPaint);
        }
    }
}
