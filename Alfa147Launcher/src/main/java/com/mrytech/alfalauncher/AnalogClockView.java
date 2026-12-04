package com.mrytech.alfalauncher;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;

import java.util.Calendar;

/**
 * Alfa Romeo 147 GTA / Quadrifoglio inspired Sport Chronograph Clock View.
 */
public class AnalogClockView extends View {

    private Paint outerBezelPaint;
    private Paint innerBezelPaint;
    private Paint dialBackgroundPaint;
    private Paint dialRingPaint;

    private Paint numPaint;
    private Paint numAccentPaint;
    private Paint tickMajorPaint;
    private Paint tickMinorPaint;
    private Paint redAccentTickPaint;

    private Paint brandPaint;
    private Paint subTitlePaint;

    private Paint hourHandPaint;
    private Paint minuteHandPaint;
    private Paint handLumePaint;
    private Paint secondHandPaint;
    private Paint secondTailPaint;
    private Paint centerHubOuterPaint;
    private Paint centerHubInnerPaint;
    private Paint centerPinPaint;

    private final Path handPath = new Path();
    private final Rect textBounds = new Rect();

    private final Handler handler = new Handler();
    private final Runnable ticker = new Runnable() {
        @Override
        public void run() {
            invalidate();
            handler.postDelayed(this, 1000);
        }
    };

    public AnalogClockView(Context context) {
        super(context);
        init();
    }

    public AnalogClockView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        // Outer dark brushed metallic bezel
        outerBezelPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        outerBezelPaint.setStyle(Paint.Style.STROKE);
        outerBezelPaint.setColor(Color.parseColor("#802B303A"));
        outerBezelPaint.setStrokeWidth(5.0f);

        // Thin inner silver ring
        innerBezelPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        innerBezelPaint.setStyle(Paint.Style.STROKE);
        innerBezelPaint.setColor(Color.parseColor("#B0E0E6ED"));
        innerBezelPaint.setStrokeWidth(1.5f);

        // Smoked transparent glass dial
        dialBackgroundPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        dialBackgroundPaint.setStyle(Paint.Style.FILL);

        // Subtle inner gauge track
        dialRingPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        dialRingPaint.setStyle(Paint.Style.STROKE);
        dialRingPaint.setColor(Color.parseColor("#33FFFFFF"));
        dialRingPaint.setStrokeWidth(1.0f);

        // Italian Sport typography for 12, 3, 6, 9
        numPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        numPaint.setColor(Color.WHITE);
        numPaint.setTextAlign(Paint.Align.CENTER);
        numPaint.setTypeface(Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD_ITALIC));

        // Red indicator pips on 12, 3, 6, 9
        numAccentPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        numAccentPaint.setColor(Color.parseColor("#C8102E")); // Alfa Red
        numAccentPaint.setStyle(Paint.Style.FILL);

        // Chrono ticks
        tickMajorPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        tickMajorPaint.setColor(Color.parseColor("#E0E6ED"));
        tickMajorPaint.setStrokeWidth(2.8f);
        tickMajorPaint.setStrokeCap(Paint.Cap.ROUND);

        tickMinorPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        tickMinorPaint.setColor(Color.parseColor("#70A0B0C0"));
        tickMinorPaint.setStrokeWidth(1.2f);

        redAccentTickPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        redAccentTickPaint.setColor(Color.parseColor("#C8102E"));
        redAccentTickPaint.setStrokeWidth(3.5f);
        redAccentTickPaint.setStrokeCap(Paint.Cap.ROUND);

        // Brand labels
        brandPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        brandPaint.setColor(Color.parseColor("#F5F5F7"));
        brandPaint.setTextAlign(Paint.Align.CENTER);
        brandPaint.setTypeface(Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD));
        brandPaint.setLetterSpacing(0.20f);

        subTitlePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        subTitlePaint.setColor(Color.parseColor("#D4A373")); // Warm gold/champagne or Alfa Red
        subTitlePaint.setColor(Color.parseColor("#C8102E"));
        subTitlePaint.setTextAlign(Paint.Align.CENTER);
        subTitlePaint.setTypeface(Typeface.create(Typeface.SERIF, Typeface.BOLD_ITALIC));
        subTitlePaint.setLetterSpacing(0.08f);

        // Sword/Skeleton hands
        hourHandPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        hourHandPaint.setColor(Color.parseColor("#EAEAEA"));
        hourHandPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        hourHandPaint.setStrokeWidth(1.5f);

        minuteHandPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        minuteHandPaint.setColor(Color.parseColor("#FFFFFF"));
        minuteHandPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        minuteHandPaint.setStrokeWidth(1.5f);

        handLumePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        handLumePaint.setColor(Color.parseColor("#99C8102E")); // Alfa Red luminescence
        handLumePaint.setStyle(Paint.Style.FILL);

        // Red second hand
        secondHandPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        secondHandPaint.setColor(Color.parseColor("#E50000")); // Vibrant Alfa Red
        secondHandPaint.setStrokeWidth(2.2f);
        secondHandPaint.setStrokeCap(Paint.Cap.ROUND);

        secondTailPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        secondTailPaint.setColor(Color.parseColor("#C8102E"));
        secondTailPaint.setStrokeWidth(3.8f);
        secondTailPaint.setStrokeCap(Paint.Cap.ROUND);

        // Hubs
        centerHubOuterPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        centerHubOuterPaint.setColor(Color.parseColor("#C8102E"));
        centerHubOuterPaint.setStyle(Paint.Style.FILL);

        centerHubInnerPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        centerHubInnerPaint.setColor(Color.parseColor("#E0E6ED"));
        centerHubInnerPaint.setStyle(Paint.Style.FILL);

        centerPinPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        centerPinPaint.setColor(Color.parseColor("#15171C"));
        centerPinPaint.setStyle(Paint.Style.FILL);
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        handler.post(ticker);
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        handler.removeCallbacks(ticker);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int width = getWidth();
        int height = getHeight();
        int cx = width / 2;
        int cy = height / 2;
        float radius = Math.min(cx, cy) - 10f;
        if (radius <= 0) return;

        // Dynamic smoked glass radial shader
        dialBackgroundPaint.setShader(new RadialGradient(
                cx, cy, radius,
                new int[]{Color.parseColor("#66141824"), Color.parseColor("#B0080B10")},
                new float[]{0.3f, 1.0f},
                Shader.TileMode.CLAMP));

        // 1. Draw Dial Glass & Metallic Rims
        canvas.drawCircle(cx, cy, radius, dialBackgroundPaint);
        canvas.drawCircle(cx, cy, radius, outerBezelPaint);
        canvas.drawCircle(cx, cy, radius - 4f, innerBezelPaint);
        canvas.drawCircle(cx, cy, radius * 0.72f, dialRingPaint);

        // 2. Draw Ticks & Numbers
        numPaint.setTextSize(radius * 0.19f);
        float numOffset = radius * 0.16f;

        for (int i = 0; i < 60; i++) {
            float angleDeg = i * 6f;
            float angleRad = (float) Math.toRadians(angleDeg);
            boolean isMajor = (i % 5 == 0);
            boolean isCardinal = (i % 15 == 0); // 12, 3, 6, 9

            float outerR = radius - 7f;
            float innerR = isCardinal ? (radius - 20f) : (isMajor ? (radius - 15f) : (radius - 10f));
            Paint tickPaint = isCardinal ? redAccentTickPaint : (isMajor ? tickMajorPaint : tickMinorPaint);

            float startX = (float) (cx + innerR * Math.sin(angleRad));
            float startY = (float) (cy - innerR * Math.cos(angleRad));
            float stopX = (float) (cx + outerR * Math.sin(angleRad));
            float stopY = (float) (cy - outerR * Math.cos(angleRad));
            canvas.drawLine(startX, startY, stopX, stopY, tickPaint);

            // Draw small red dot at 12, 3, 6, 9 just inside the bezel
            if (isCardinal) {
                float dotR = radius - 26f;
                float dotX = (float) (cx + dotR * Math.sin(angleRad));
                float dotY = (float) (cy - dotR * Math.cos(angleRad));
                canvas.drawCircle(dotX, dotY, 2.5f, numAccentPaint);
            }
        }

        // Draw Italian Sport numerals for 12, 3, 6, 9
        drawCenteredText(canvas, "12", cx, cy - radius + numOffset + 12f, numPaint);
        drawCenteredText(canvas, "3", cx + radius - numOffset - 8f, cy + 6f, numPaint);
        drawCenteredText(canvas, "6", cx, cy + radius - numOffset - 2f, numPaint);
        drawCenteredText(canvas, "9", cx - radius + numOffset + 8f, cy + 6f, numPaint);

        // 3. Draw Alfa Inscriptions
        brandPaint.setTextSize(radius * 0.11f);
        canvas.drawText("ALFA ROMEO", cx, cy - (radius * 0.30f), brandPaint);

        subTitlePaint.setTextSize(radius * 0.095f);
        canvas.drawText("Cuore Sportivo", cx, cy + (radius * 0.38f), subTitlePaint);

        // 4. Calculate Time Angles
        Calendar cal = Calendar.getInstance();
        int hours = cal.get(Calendar.HOUR);
        int minutes = cal.get(Calendar.MINUTE);
        int seconds = cal.get(Calendar.SECOND);

        float hourAngle = (hours + minutes / 60f) * 30f;
        float minuteAngle = (minutes + seconds / 60f) * 6f;
        float secondAngle = seconds * 6f;

        // 5. Draw Sword/Skeleton Hour and Minute Hands
        drawSwordHand(canvas, cx, cy, hourAngle, radius * 0.50f, radius * 0.065f, hourHandPaint);
        drawSwordHand(canvas, cx, cy, minuteAngle, radius * 0.74f, radius * 0.052f, minuteHandPaint);

        // 6. Draw Second Hand with Red Counterweight & Tail
        canvas.save();
        canvas.rotate(secondAngle, cx, cy);
        // Main pointer
        canvas.drawLine(cx, cy, cx, cy - (radius * 0.85f), secondHandPaint);
        // Counterweight tail
        canvas.drawLine(cx, cy, cx, cy + (radius * 0.22f), secondTailPaint);
        canvas.drawCircle(cx, cy + (radius * 0.15f), 3.5f, numAccentPaint);
        canvas.restore();

        // 7. Center Hub / Pivot Cap
        canvas.drawCircle(cx, cy, radius * 0.065f, centerHubOuterPaint);
        canvas.drawCircle(cx, cy, radius * 0.038f, centerHubInnerPaint);
        canvas.drawCircle(cx, cy, radius * 0.015f, centerPinPaint);
    }

    private void drawSwordHand(Canvas canvas, int cx, int cy, float angleDeg, float length, float halfWidth, Paint paint) {
        canvas.save();
        canvas.rotate(angleDeg, cx, cy);

        handPath.reset();
        // Base tail
        handPath.moveTo(cx - (halfWidth * 0.6f), cy + (length * 0.15f));
        handPath.lineTo(cx + (halfWidth * 0.6f), cy + (length * 0.15f));
        // Broad shoulders
        handPath.lineTo(cx + halfWidth, cy - (length * 0.25f));
        // Sword taper
        handPath.lineTo(cx + (halfWidth * 0.35f), cy - (length * 0.82f));
        // Sharp point
        handPath.lineTo(cx, cy - length);
        handPath.lineTo(cx - (halfWidth * 0.35f), cy - (length * 0.82f));
        handPath.lineTo(cx - halfWidth, cy - (length * 0.25f));
        handPath.close();

        canvas.drawPath(handPath, paint);

        // Inner luminous red slit
        handPath.reset();
        handPath.moveTo(cx - (halfWidth * 0.22f), cy - (length * 0.15f));
        handPath.lineTo(cx + (halfWidth * 0.22f), cy - (length * 0.15f));
        handPath.lineTo(cx + (halfWidth * 0.12f), cy - (length * 0.75f));
        handPath.lineTo(cx - (halfWidth * 0.12f), cy - (length * 0.75f));
        handPath.close();
        canvas.drawPath(handPath, handLumePaint);

        canvas.restore();
    }

    private void drawCenteredText(Canvas canvas, String text, float cx, float cy, Paint paint) {
        paint.getTextBounds(text, 0, text.length(), textBounds);
        canvas.drawText(text, cx, cy + (textBounds.height() / 2f), paint);
    }
}
