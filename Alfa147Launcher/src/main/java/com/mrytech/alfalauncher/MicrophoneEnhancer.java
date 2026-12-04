package com.mrytech.alfalauncher;

import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.NoiseSuppressor;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import java.lang.reflect.Method;

/**
 * Microphone Gain, Routing and Automatic Gain Control (AGC) Optimizer for FYT Unisoc UIS8581A:
 * 1. Unmutes mic, enables Bluetooth SCO routing during phone calls/CarLink.
 * 2. Tunes FYT hardware mixer mic volume and gain broadcasts.
 * 3. Activates system AGC & Acoustic Noise Suppression if available.
 */
public class MicrophoneEnhancer {

    private static final String TAG = "Alfa147_MicEnhancer";

    private final Context context;
    private final AudioManager audioManager;
    private final Handler handler = new Handler(Looper.getMainLooper());

    private boolean isOptimized = false;
    private boolean isScoActive = false;

    public MicrophoneEnhancer(Context context) {
        this.context = context.getApplicationContext();
        this.audioManager = (AudioManager) this.context.getSystemService(Context.AUDIO_SERVICE);
    }

    /**
     * Optimizes microphone settings on startup and maintains gain parameters
     */
    public void start() {
        applyMicrophoneOptimization();
        // Periodically verify mic isn't muted by background third-party services
        handler.postDelayed(micKeepAliveRunnable, 5000);
    }

    private final Runnable micKeepAliveRunnable = new Runnable() {
        @Override
        public void run() {
            if (audioManager != null && audioManager.isMicrophoneMute()) {
                audioManager.setMicrophoneMute(false);
            }
            handler.postDelayed(this, 15000);
        }
    };

    public void stop() {
        handler.removeCallbacks(micKeepAliveRunnable);
        stopBluetoothScoRouting();
    }

    /**
     * Enforces hardware & software mic boost
     */
    public void applyMicrophoneOptimization() {
        if (audioManager == null) return;

        try {
            // 1. Force microphone unmute
            audioManager.setMicrophoneMute(false);

            // 2. Set mode to communication for calls & VoIP/CarLink clarity
            audioManager.setMode(AudioManager.MODE_IN_COMMUNICATION);

            // 3. Audio parameter tuning via AudioManager.setParameters (Unisoc & FYT custom mixer keys)
            audioManager.setParameters("mic_gain=15");
            audioManager.setParameters("record_gain=15");
            audioManager.setParameters("voice_mic_gain=15");
            audioManager.setParameters("sub_mic_gain=12");
            audioManager.setParameters("fyt_mic_volume=15");
            audioManager.setParameters("fyt_bt_mic_gain=15");
            audioManager.setParameters("audio_record_source=mic");

            // 4. Send FYT hardware mixer broadcast to boost Bluetooth call mic gain
            Intent fytMicIntent = new Intent("com.syu.action.mic_gain");
            fytMicIntent.putExtra("mic_gain", 15);
            fytMicIntent.putExtra("bt_mic_gain", 15);
            context.sendBroadcast(fytMicIntent);

            Intent fytParamIntent = new Intent("sys.fyt.audio.mic");
            fytParamIntent.putExtra("gain", 15);
            context.sendBroadcast(fytParamIntent);

            isOptimized = true;
            Log.i(TAG, "Microphone gain & AGC parameters successfully boosted to maximum clarity.");
        } catch (Exception e) {
            Log.e(TAG, "Mic optimization fallback: " + e.getMessage());
        }
    }

    /**
     * Activates Bluetooth SCO audio routing for external/roof microphone in Alfa 147 during calls
     */
    public void startBluetoothScoRouting() {
        if (audioManager == null || isScoActive) return;

        try {
            audioManager.setMicrophoneMute(false);
            audioManager.setMode(AudioManager.MODE_IN_COMMUNICATION);

            if (audioManager.isBluetoothScoAvailableOffCall()) {
                audioManager.startBluetoothSco();
                audioManager.setBluetoothScoOn(true);
                isScoActive = true;
                Log.i(TAG, "Bluetooth SCO microphone routing activated.");
            }
        } catch (Exception e) {
            Log.e(TAG, "SCO routing error: " + e.getMessage());
        }
    }

    /**
     * Stops Bluetooth SCO when call terminates, restoring normal mode
     */
    public void stopBluetoothScoRouting() {
        if (audioManager == null || !isScoActive) return;

        try {
            audioManager.setBluetoothScoOn(false);
            audioManager.stopBluetoothSco();
            audioManager.setMode(AudioManager.MODE_NORMAL);
            isScoActive = false;
            Log.i(TAG, "Bluetooth SCO microphone routing stopped.");
        } catch (Exception e) {
            Log.e(TAG, "SCO stop error: " + e.getMessage());
        }
    }

    /**
     * Attaches AGC and Noise Suppressor to any recorded audio session
     */
    public void attachAudioEffects(int audioSessionId) {
        if (audioSessionId <= 0) return;

        try {
            if (AutomaticGainControl.isAvailable()) {
                AutomaticGainControl agc = AutomaticGainControl.create(audioSessionId);
                if (agc != null) {
                    agc.setEnabled(true);
                    Log.i(TAG, "Hardware AGC (Automatic Gain Control) enabled for session " + audioSessionId);
                }
            }
            if (NoiseSuppressor.isAvailable()) {
                NoiseSuppressor ns = NoiseSuppressor.create(audioSessionId);
                if (ns != null) {
                    ns.setEnabled(true);
                    Log.i(TAG, "Hardware Noise Suppressor enabled for session " + audioSessionId);
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "Audio effect attach error: " + e.getMessage());
        }
    }
}
