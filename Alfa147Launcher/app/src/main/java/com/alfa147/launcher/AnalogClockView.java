package com.alfa147.launcher;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;

import java.util.Calendar;

public class AnalogClockView extends View {

    private Paint rimPaint;
    private Paint dialPaint;
    private Paint tickPaint;
    private Paint hourPaint;
    private Paint minutePaint;
    private Paint secondPaint;
    private Paint centerPaint;
    private Paint textPaint;

    private Handler handler = new Handler();
    private Runnable ticker = new Runnable() {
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
        rimPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        rimPaint.setStyle(Paint.Style.STROKE);
        rimPaint.setStrokeWidth(3.5f);
        rimPaint.setColor(Color.parseColor("#77FFFFFF"));

        dialPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        dialPaint.setStyle(Paint.Style.FILL);
        dialPaint.setColor(Color.parseColor("#35000000"));

        tickPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        tickPaint.setStrokeWidth(2.5f);
        tickPaint.setColor(Color.parseColor("#CCFFFFFF"));

        hourPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        hourPaint.setColor(Color.WHITE);
        hourPaint.setStrokeWidth(5f);
        hourPaint.setStrokeCap(Paint.Cap.ROUND);

        minutePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        minutePaint.setColor(Color.parseColor("#E0E0E0"));
        minutePaint.setStrokeWidth(3.5f);
        minutePaint.setStrokeCap(Paint.Cap.ROUND);

        secondPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        secondPaint.setColor(Color.parseColor("#E50000")); // Alfa Red
        secondPaint.setStrokeWidth(2.0f);
        secondPaint.setStrokeCap(Paint.Cap.ROUND);

        centerPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        centerPaint.setColor(Color.parseColor("#E50000"));
        centerPaint.setStyle(Paint.Style.FILL);

        textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(Color.parseColor("#D40000"));
        textPaint.setTextSize(12f);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setLetterSpacing(0.1f);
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
        float radius = Math.min(cx, cy) - 10;

        // 1. Draw Transparent Dial and Rim
        canvas.drawCircle(cx, cy, radius, dialPaint);
        canvas.drawCircle(cx, cy, radius, rimPaint);

        // 2. Draw Hour Ticks
        for (int i = 0; i < 12; i++) {
            float angle = (float) (i * Math.PI / 6);
            float startX = (float) (cx + (radius - 12) * Math.sin(angle));
            float startY = (float) (cy - (radius - 12) * Math.cos(angle));
            float stopX = (float) (cx + radius * Math.sin(angle));
            float stopY = (float) (cy - radius * Math.cos(angle));
            canvas.drawLine(startX, startY, stopX, stopY, tickPaint);
        }

        // 3. Draw Alfa Logo / Text in Dial
        canvas.drawText("ALFA ROMEO", cx, cy - (radius * 0.35f), textPaint);

        // 4. Calculate Time Angles
        Calendar cal = Calendar.getInstance();
        int hours = cal.get(Calendar.HOUR);
        int minutes = cal.get(Calendar.MINUTE);
        int seconds = cal.get(Calendar.SECOND);

        float hourAngle = (hours + minutes / 60f) * 30f;
        float minuteAngle = (minutes + seconds / 60f) * 6f;
        float secondAngle = seconds * 6f;

        // 5. Draw Hour Hand
        drawHand(canvas, cx, cy, hourAngle, radius * 0.50f, hourPaint);

        // 6. Draw Minute Hand
        drawHand(canvas, cx, cy, minuteAngle, radius * 0.72f, minutePaint);

        // 7. Draw Second Hand (Alfa Red)
        drawHand(canvas, cx, cy, secondAngle, radius * 0.82f, secondPaint);

        // 8. Draw Center Pivot
        canvas.drawCircle(cx, cy, 5.5f, centerPaint);
    }

    private void drawHand(Canvas canvas, int cx, int cy, float deg, float length, Paint paint) {
        float rad = (float) Math.toRadians(deg);
        float endX = (float) (cx + length * Math.sin(rad));
        float endY = (float) (cy - length * Math.cos(rad));
        canvas.drawLine(cx, cy, endX, endY, paint);
    }
}
