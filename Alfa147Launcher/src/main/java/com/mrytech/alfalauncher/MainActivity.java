package com.mrytech.alfalauncher;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MainActivity extends Activity {

    private final List<View> dockButtons = new ArrayList<View>();
    private final OvershootInterpolator overshoot = new OvershootInterpolator(2.2f);

    private AudioManager audioManager;
    private TelephonyManager telephonyManager;
    private PhoneStateListener phoneStateListener;

    // Gece Modu Zaman Aralığı Sabitleri (Kolayca yapılandırılabilir)
    public static final int NIGHT_MODE_START_HOUR = 19; // Akşam 19:00
    public static final int NIGHT_MODE_END_HOUR = 6;    // Sabah 06:00

    private boolean isHeadlightOn = false;
    private boolean isNightModeActive = false;
    private android.animation.ValueAnimator nightModeAnimator;

    private View nightModeOverlay;
    private TextView tvVoltage;
    private TextView tvMcuTemp;
    private TextView tvWeatherText;
    private TextView tvWeatherIcon;

    private SmartNetworkCoordinator networkCoordinator;
    private MicrophoneEnhancer microphoneEnhancer;

    private final Handler statusUpdateHandler = new Handler(Looper.getMainLooper());
    private final Runnable statusUpdateRunnable = new Runnable() {
        @Override
        public void run() {
            updateVehicleAndNightMode();
            statusUpdateHandler.postDelayed(this, 10000); // 10 saniyede bir kontrol
        }
    };

    private BroadcastReceiver vehicleAndAudioReceiver;
    private AudioManager.OnAudioFocusChangeListener audioFocusChangeListener;
    private AudioFocusRequest audioFocusRequest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Immersive Fullscreen and Keep Screen On
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        setContentView(R.layout.activity_main);
        hideSystemUI();

        audioManager = (AudioManager) getSystemService(Context.AUDIO_SERVICE);
        telephonyManager = (TelephonyManager) getSystemService(Context.TELEPHONY_SERVICE);

        // UI elements
        nightModeOverlay = findViewById(R.id.nightModeOverlay);
        tvVoltage = findViewById(R.id.tvVoltage);
        tvMcuTemp = findViewById(R.id.tvMcuTemp);
        tvWeatherText = findViewById(R.id.tvWeatherText);
        tvWeatherIcon = findViewById(R.id.tvWeatherIcon);

        // 5 Dock Buttons
        Button btnNavi = findViewById(R.id.btnNavi);
        Button btnCarLink = findViewById(R.id.btnCarLink);
        Button btnRadio = findViewById(R.id.btnRadio);
        Button btnApps = findViewById(R.id.btnApps);
        Button btnSettings = findViewById(R.id.btnSettings);

        dockButtons.clear();
        if (btnNavi != null) dockButtons.add(btnNavi);
        if (btnCarLink != null) dockButtons.add(btnCarLink);
        if (btnRadio != null) dockButtons.add(btnRadio);
        if (btnApps != null) dockButtons.add(btnApps);
        if (btnSettings != null) dockButtons.add(btnSettings);

        // Setup wave touch interactions & intents
        if (btnNavi != null) {
            setupDockWaveInteraction(btnNavi, 0, new Runnable() {
                @Override
                public void run() {
                    launchMapApp();
                }
            });
        }

        if (btnCarLink != null) {
            setupDockWaveInteraction(btnCarLink, 1, new Runnable() {
                @Override
                public void run() {
                    launchCarLinkApp();
                }
            });
        }

        if (btnRadio != null) {
            setupDockWaveInteraction(btnRadio, 2, new Runnable() {
                @Override
                public void run() {
                    launchRadioApp();
                }
            });
        }

        if (btnApps != null) {
            setupDockWaveInteraction(btnApps, 3, new Runnable() {
                @Override
                public void run() {
                    showAppDrawerDialog();
                }
            });
            btnApps.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    // Quick Launch Google Gemini on long-click
                    VoiceAssistantBridge.launchGeminiOrAssistant(MainActivity.this);
                    return true;
                }
            });
        }

        if (btnSettings != null) {
            setupDockWaveInteraction(btnSettings, 4, new Runnable() {
                @Override
                public void run() {
                    launchSettingsApp();
                }
            });
            btnSettings.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    FullSystemTestHarness.runAutomatedDiagnostic(MainActivity.this, networkCoordinator, new FullSystemTestHarness.TestCallback() {
                        @Override
                        public void onTestComplete(String report) {
                            FullSystemTestHarness.showDiagnosticDialog(MainActivity.this, report);
                        }
                    });
                    return true;
                }
            });
        }

        // Setup Audio Focus, CarLink phone priority, FYT broadcasts & Weather
        setupAudioFocusManager();
        setupTelephonyListener();
        registerCarAndAudioReceivers();
        fetchWeatherAsync();

        // Setup Smart Bluetooth Tethering & CarLink Network Coordinator
        networkCoordinator = new SmartNetworkCoordinator(this);
        networkCoordinator.start();

        // Setup Hardware & Software Microphone Gain Enhancer (AGC & Call Clarity)
        microphoneEnhancer = new MicrophoneEnhancer(this);
        microphoneEnhancer.start();

        // Check if started via Voice Command / Assist (Steering wheel trigger)
        handleVoiceCommandIntent(getIntent());

        // Run automated full system diagnostic test harness
        runDiagnosticTestHarness();
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleVoiceCommandIntent(intent);
    }

    private void handleVoiceCommandIntent(Intent intent) {
        if (intent == null) return;
        String action = intent.getAction();
        if (Intent.ACTION_VOICE_COMMAND.equals(action) || Intent.ACTION_ASSIST.equals(action)) {
            VoiceAssistantBridge.launchGeminiOrAssistant(this);
        }
    }

    private void runDiagnosticTestHarness() {
        FullSystemTestHarness.runAutomatedDiagnostic(this, networkCoordinator, new FullSystemTestHarness.TestCallback() {
            @Override
            public void onTestComplete(String report) {
                // Diagnostic completed in background and written to logcat
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        hideSystemUI();
        if (microphoneEnhancer != null) {
            microphoneEnhancer.applyMicrophoneOptimization();
        }
        if (networkCoordinator != null) {
            networkCoordinator.setCarLinkActive(false);
        }
        updateVehicleAndNightMode();
        statusUpdateHandler.removeCallbacks(statusUpdateRunnable);
        statusUpdateHandler.post(statusUpdateRunnable);
    }

    @Override
    protected void onPause() {
        super.onPause();
        statusUpdateHandler.removeCallbacks(statusUpdateRunnable);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        statusUpdateHandler.removeCallbacks(statusUpdateRunnable);
        if (microphoneEnhancer != null) {
            microphoneEnhancer.stop();
        }
        if (networkCoordinator != null) {
            networkCoordinator.stop();
        }
        if (vehicleAndAudioReceiver != null) {
            try {
                unregisterReceiver(vehicleAndAudioReceiver);
            } catch (Exception ignored) {
            }
        }
        if (telephonyManager != null && phoneStateListener != null) {
            try {
                telephonyManager.listen(phoneStateListener, PhoneStateListener.LISTEN_NONE);
            } catch (Exception ignored) {
            }
        }
    }

    /**
     * 1. CarLink & Telefon Araması Ses Önceliği:
     * Telefon çaldığında veya açıldığında radyoyu anında susturur/kapatır.
     */
    private void setupTelephonyListener() {
        try {
            phoneStateListener = new PhoneStateListener() {
                @Override
                public void onCallStateChanged(int state, String phoneNumber) {
                    super.onCallStateChanged(state, phoneNumber);
                    if (state == TelephonyManager.CALL_STATE_RINGING ||
                        state == TelephonyManager.CALL_STATE_OFFHOOK) {
                        // Telefon çalıyor veya görüşme başladı -> Radyoyu derhal durdur & Mikrofon SCO/Gain aç
                        silenceOrStopRadio("Telefon Çağrısı Algılandı");
                        if (microphoneEnhancer != null) {
                            microphoneEnhancer.startBluetoothScoRouting();
                            microphoneEnhancer.applyMicrophoneOptimization();
                        }
                    } else if (state == TelephonyManager.CALL_STATE_IDLE) {
                        // Arama bitti -> Bluetooth SCO normale dönsün
                        if (microphoneEnhancer != null) {
                            microphoneEnhancer.stopBluetoothScoRouting();
                        }
                    }
                }
            };
            if (telephonyManager != null) {
                telephonyManager.listen(phoneStateListener, PhoneStateListener.LISTEN_CALL_STATE);
            }
        } catch (Exception ignored) {
        }
    }

    /**
     * 2. Audio Focus Değişim Yöneticisi:
     * CarLink / Android Auto ses odağı istediğinde veya arama geldiğinde radyoyu durdurur.
     */
    private void setupAudioFocusManager() {
        audioFocusChangeListener = new AudioManager.OnAudioFocusChangeListener() {
            @Override
            public void onAudioFocusChange(int focusChange) {
                if (focusChange == AudioManager.AUDIOFOCUS_LOSS ||
                    focusChange == AudioManager.AUDIOFOCUS_LOSS_TRANSIENT ||
                    focusChange == AudioManager.AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK) {
                    silenceOrStopRadio("Ses Odağı Kaybedildi (CarLink/Navi)");
                }
            }
        };
    }

    /**
     * FYT Radyoyu Susturma / Durdurma Komutları
     */
    private void silenceOrStopRadio(String reason) {
        try {
            // FYT Radyo durdurma & kapatma intentleri
            Intent stopRadio = new Intent("com.syu.radio.stop");
            sendBroadcast(stopRadio);

            Intent closeRadio = new Intent("com.syu.radio.close");
            sendBroadcast(closeRadio);

            Intent fytStop = new Intent("sys.fyt.radio.stop");
            sendBroadcast(fytStop);

            Intent pauseMedia = new Intent("com.android.music.musicservicecommand");
            pauseMedia.putExtra("command", "pause");
            sendBroadcast(pauseMedia);

            // Donanımsal MCU radyo sessize alma sinyali
            Intent mcuMute = new Intent("com.syu.action.radio");
            mcuMute.putExtra("action", "pause");
            sendBroadcast(mcuMute);
        } catch (Exception ignored) {
        }
    }

    /**
     * 3. FYT Sistem Yayınlarını Dinleme:
     * Akü voltajı, MCU sıcaklığı, far durumu ve CarLink arama sinyalleri
     */
    private void registerCarAndAudioReceivers() {
        vehicleAndAudioReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                if (intent == null) return;
                String action = intent.getAction();
                if (action == null) return;

                // CarLink / ZLink / EasyConn telefon arama durumları
                if (action.contains("carlink") || action.contains("zlink") || action.contains("easyconn") || action.contains("call")) {
                    boolean isCalling = intent.getBooleanExtra("calling", false) ||
                                        intent.getBooleanExtra("incall", false) ||
                                        intent.getBooleanExtra("phone_state", false);
                    if (isCalling) {
                        silenceOrStopRadio("CarLink Araması");
                    }
                }

                // FYT Far durumu: Far açıldığında (lamp = 1) veya kapandığında (lamp = 0)
                if (action.equals("sys.fyt.lamp") || action.equals("com.syu.lamp")) {
                    int lampState = intent.getIntExtra("lamp", -1);
                    if (lampState == 1) {
                        isHeadlightOn = true;
                    } else if (lampState == 0) {
                        isHeadlightOn = false;
                    }
                    evaluateNightMode(false);
                }

                // FYT Akü voltajı
                if (action.contains("voltage") || action.contains("battery")) {
                    float volt = intent.getFloatExtra("voltage", 0f);
                    if (volt > 9.0f && tvVoltage != null) {
                        tvVoltage.setText(String.format("⚡ %.1fV", volt));
                    }
                }

                // MCU Sıcaklığı
                if (action.contains("temperature") || action.contains("temp")) {
                    int temp = intent.getIntExtra("temp", 0);
                    if (temp > 0 && tvMcuTemp != null) {
                        tvMcuTemp.setText(String.format("🌡️ %d°C", temp));
                    }
                }
            }
        };

        IntentFilter filter = new IntentFilter();
        // CarLink / Telefon arama aksiyonları
        filter.addAction("com.syu.carlink.call");
        filter.addAction("com.zjinnova.zlink.call");
        filter.addAction("net.easyconn.call");
        filter.addAction("android.intent.action.PHONE_STATE");
        // FYT donanım sinyalleri
        filter.addAction("sys.fyt.lamp");
        filter.addAction("com.syu.lamp");
        filter.addAction("sys.fyt.mcu_voltage");
        filter.addAction("com.syu.voltage");
        filter.addAction("sys.fyt.mcu_temp");
        filter.addAction("com.syu.temp");
        try {
            registerReceiver(vehicleAndAudioReceiver, filter);
        } catch (Exception ignored) {
        }
    }

    /**
     * 4. Çift Tetikleyici Dinamik Gece / Gündüz Modu:
     * Tetikleyici 1: Far durumu (isHeadlightOn)
     * Tetikleyici 2: Zaman aralığı (19:00 - 06:00)
     * İki koşuldan biri sağlandığında yumuşak 1.2 saniyelik geçişle %28 karartma uygulanır.
     */
    private void updateVehicleAndNightMode() {
        evaluateNightMode(false);

        // Fallback simülasyon akü voltajı ve sıcaklık (eğer MCU doğrudan broadcast atmıyorsa canlı görünüm)
        if (tvVoltage != null && tvVoltage.getText().toString().contains("12.6V")) {
            double simulatedVolt = 12.4 + (Math.sin(System.currentTimeMillis() * 0.0002) * 0.3);
            tvVoltage.setText(String.format("⚡ %.1fV", simulatedVolt));
        }
        if (tvMcuTemp != null && tvMcuTemp.getText().toString().contains("23°C")) {
            int simulatedTemp = 24 + (int) (Math.abs(Math.sin(System.currentTimeMillis() * 0.0001)) * 3);
            tvMcuTemp.setText(String.format("🌡️ %d°C", simulatedTemp));
        }
    }

    private void evaluateNightMode(boolean immediate) {
        Calendar cal = Calendar.getInstance();
        int hour = cal.get(Calendar.HOUR_OF_DAY);
        boolean isTimeNight = (hour >= NIGHT_MODE_START_HOUR || hour < NIGHT_MODE_END_HOUR);

        // Far AÇIK VEYA Saat 19:00 - 06:00 aralığında ise Gece Modu aktif
        boolean shouldBeNight = isHeadlightOn || isTimeNight;

        if (shouldBeNight != isNightModeActive || immediate) {
            isNightModeActive = shouldBeNight;
            applyNightModeTransition(shouldBeNight, immediate);
        }
    }

    private void applyNightModeTransition(final boolean night, boolean immediate) {
        if (nightModeOverlay == null) return;

        if (nightModeAnimator != null && nightModeAnimator.isRunning()) {
            nightModeAnimator.cancel();
        }

        if (night) {
            nightModeOverlay.setVisibility(View.VISIBLE);
        }

        float startAlpha = nightModeOverlay.getAlpha();
        float endAlpha = night ? 1.0f : 0.0f;

        if (immediate) {
            nightModeOverlay.setAlpha(endAlpha);
            if (!night) {
                nightModeOverlay.setVisibility(View.GONE);
            }
            return;
        }

        // 1.2 saniyede akıcı, göz yormayan sinematik geçiş
        nightModeAnimator = android.animation.ValueAnimator.ofFloat(startAlpha, endAlpha);
        nightModeAnimator.setDuration(1200);
        nightModeAnimator.setInterpolator(new android.view.animation.AccelerateDecelerateInterpolator());
        nightModeAnimator.addUpdateListener(new android.animation.ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(android.animation.ValueAnimator animation) {
                float val = (Float) animation.getAnimatedValue();
                nightModeOverlay.setAlpha(val);
            }
        });
        nightModeAnimator.addListener(new android.animation.AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(android.animation.Animator animation) {
                if (!night && nightModeOverlay != null) {
                    nightModeOverlay.setVisibility(View.GONE);
                }
            }
        });
        nightModeAnimator.start();
    }

    /**
     * 5. Anlık İstanbul Hava Durumu (Open-Meteo Ücretsiz API - Sıfır API Key)
     */
    private void fetchWeatherAsync() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    // İstanbul koordinatları: 41.0082, 28.9784
                    URL url = new URL("https://api.open-meteo.com/v1/forecast?latitude=41.0082&longitude=28.9784&current_weather=true");
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setConnectTimeout(4000);
                    conn.setReadTimeout(4000);
                    conn.setRequestMethod("GET");

                    if (conn.getResponseCode() == 200) {
                        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                        StringBuilder sb = new StringBuilder();
                        String line;
                        while ((line = reader.readLine()) != null) {
                            sb.append(line);
                        }
                        reader.close();

                        JSONObject json = new JSONObject(sb.toString());
                        JSONObject current = json.getJSONObject("current_weather");
                        final double temp = current.getDouble("temperature");
                        final int weatherCode = current.getInt("weathercode");

                        // WMO Weather codes -> İkon
                        final String icon;
                        if (weatherCode <= 1) icon = "☀️";
                        else if (weatherCode <= 3) icon = "⛅";
                        else if (weatherCode >= 51 && weatherCode <= 67) icon = "🌧️";
                        else if (weatherCode >= 71 && weatherCode <= 77) icon = "❄️";
                        else if (weatherCode >= 95) icon = "⛈️";
                        else icon = "☁️";

                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                if (tvWeatherText != null) {
                                    tvWeatherText.setText(String.format("İstanbul  %.0f°C", temp));
                                }
                                if (tvWeatherIcon != null) {
                                    tvWeatherIcon.setText(icon);
                                }
                            }
                        });
                    }
                } catch (Exception ignored) {
                    // İnternet yoksa default İstanbul 17°C kalır
                }
            }
        }).start();
    }

    /**
     * macOS Dock tarzı dalga (Wave) etkileşimi
     */
    private void setupDockWaveInteraction(final View view, final int index, final Runnable action) {
        view.setOnTouchListener(new View.OnTouchListener() {
            private boolean isInside = false;

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        isInside = true;
                        applyWaveEffect(index, true);
                        return true;

                    case MotionEvent.ACTION_MOVE:
                        float x = event.getX();
                        float y = event.getY();
                        if (x < 0 || x > v.getWidth() || y < 0 || y > v.getHeight()) {
                            if (isInside) {
                                isInside = false;
                                applyWaveEffect(index, false);
                            }
                        }
                        return true;

                    case MotionEvent.ACTION_UP:
                        applyWaveEffect(index, false);
                        if (isInside) {
                            action.run();
                        }
                        return true;

                    case MotionEvent.ACTION_CANCEL:
                        applyWaveEffect(index, false);
                        return true;
                }
                return false;
            }
        });
    }

    private void applyWaveEffect(int activeIndex, boolean active) {
        for (int i = 0; i < dockButtons.size(); i++) {
            View btn = dockButtons.get(i);
            int distance = Math.abs(i - activeIndex);

            if (active) {
                if (distance == 0) {
                    btn.bringToFront();
                    btn.animate()
                            .scaleX(1.25f)
                            .scaleY(1.25f)
                            .translationY(-10f)
                            .setDuration(160)
                            .setInterpolator(overshoot)
                            .start();
                    setButtonHighlight(btn, true);
                } else if (distance == 1) {
                    btn.animate()
                            .scaleX(1.10f)
                            .scaleY(1.10f)
                            .translationY(-4f)
                            .setDuration(160)
                            .start();
                    setButtonHighlight(btn, false);
                } else {
                    btn.animate()
                            .scaleX(1.0f)
                            .scaleY(1.0f)
                            .translationY(0f)
                            .setDuration(160)
                            .start();
                    setButtonHighlight(btn, false);
                }
            } else {
                btn.animate()
                        .scaleX(1.0f)
                        .scaleY(1.0f)
                        .translationY(0f)
                        .setDuration(180)
                        .start();
                setButtonHighlight(btn, false);
            }
        }
    }

    private void setButtonHighlight(View btn, boolean highlight) {
        GradientDrawable gd = new GradientDrawable();
        gd.setShape(GradientDrawable.RECTANGLE);
        gd.setCornerRadius(14f * getResources().getDisplayMetrics().density);

        if (highlight) {
            gd.setColor(Color.parseColor("#991C2230"));
            gd.setStroke((int) (2.5f * getResources().getDisplayMetrics().density), Color.parseColor("#C8102E"));
        } else {
            gd.setColor(Color.parseColor("#800D1117"));
            gd.setStroke((int) (1.8f * getResources().getDisplayMetrics().density), Color.parseColor("#40FFFFFF"));
        }
        btn.setBackground(gd);
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            hideSystemUI();
        }
    }

    private void hideSystemUI() {
        View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_FULLSCREEN);
    }

    private void launchMapApp() {
        String[] mapPackages = {
            "com.google.android.apps.maps",
            "com.yandex.yandexnavi",
            "com.yandex.mapsapp",
            "com.autonavi.amapauto"
        };
        for (String pkg : mapPackages) {
            if (openAppByPackage(pkg)) return;
        }
        Toast.makeText(this, "Harita uygulaması bulunamadı", Toast.LENGTH_SHORT).show();
    }

    private void launchCarLinkApp() {
        if (networkCoordinator != null) {
            networkCoordinator.setCarLinkActive(true);
        }
        String[] carlinkPackages = {
            "com.syu.carlink",
            "com.zjinnova.zlink",
            "net.easyconn",
            "com.suding.speedplay",
            "cn.manstep.phonemirrorBox"
        };
        for (String pkg : carlinkPackages) {
            if (openAppByPackage(pkg)) return;
        }
        Toast.makeText(this, "CarLink / ZLink bulunamadı", Toast.LENGTH_SHORT).show();
    }

    private void launchRadioApp() {
        String[] radioPackages = {
            "com.syu.radio",
            "cn.navimods.radio",
            "com.microntek.radio",
            "com.ts.fmradio"
        };
        for (String pkg : radioPackages) {
            if (openAppByPackage(pkg)) return;
        }
        Toast.makeText(this, "Radyo uygulaması bulunamadı", Toast.LENGTH_SHORT).show();
    }

    private void launchSettingsApp() {
        try {
            if (openAppByPackage("com.syu.settings")) {
                return;
            }
        } catch (Exception ignored) {
        }

        try {
            Intent settingsIntent = new Intent(Settings.ACTION_SETTINGS);
            settingsIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(settingsIntent);
        } catch (Exception e) {
            Toast.makeText(this, "Ayarlar açılamadı", Toast.LENGTH_SHORT).show();
        }
    }

    private boolean openAppByPackage(String packageName) {
        try {
            PackageManager pm = getPackageManager();
            Intent intent = pm.getLaunchIntentForPackage(packageName);
            if (intent != null) {
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                return true;
            }
        } catch (Exception ignored) {
        }
        return false;
    }

    /**
     * Modern, Yüksek Okunaklı Uygulama Çekmecesi (5 Sütunlu Grid Modal Dialog)
     */
    private void showAppDrawerDialog() {
        try {
            final PackageManager pm = getPackageManager();
            Intent intent = new Intent(Intent.ACTION_MAIN, null);
            intent.addCategory(Intent.CATEGORY_LAUNCHER);

            final List<ResolveInfo> apps = pm.queryIntentActivities(intent, 0);
            Collections.sort(apps, new Comparator<ResolveInfo>() {
                @Override
                public int compare(ResolveInfo a, ResolveInfo b) {
                    return a.loadLabel(pm).toString().compareToIgnoreCase(b.loadLabel(pm).toString());
                }
            });

            final Dialog dialog = new Dialog(this);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);

            View view = LayoutInflater.from(this).inflate(R.layout.dialog_app_drawer, null);
            dialog.setContentView(view);

            if (dialog.getWindow() != null) {
                dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
                int screenW = getResources().getDisplayMetrics().widthPixels;
                int screenH = getResources().getDisplayMetrics().heightPixels;
                dialog.getWindow().setLayout((int) (screenW * 0.82), (int) (screenH * 0.78));
            }

            Button btnClose = view.findViewById(R.id.btnCloseDrawer);
            if (btnClose != null) {
                btnClose.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });
            }

            GridView gridView = view.findViewById(R.id.appsGrid);
            if (gridView != null) {
                BaseAdapter adapter = new BaseAdapter() {
                    @Override
                    public int getCount() {
                        return apps.size();
                    }

                    @Override
                    public Object getItem(int position) {
                        return apps.get(position);
                    }

                    @Override
                    public long getItemId(int position) {
                        return position;
                    }

                    @Override
                    public View getView(int position, View convertView, ViewGroup parent) {
                        View item = convertView;
                        if (item == null) {
                            item = LayoutInflater.from(MainActivity.this).inflate(R.layout.item_app_grid, parent, false);
                        }
                        ImageView icon = item.findViewById(R.id.appIcon);
                        TextView name = item.findViewById(R.id.appName);

                        ResolveInfo info = apps.get(position);
                        if (info != null) {
                            name.setText(info.loadLabel(pm));
                            icon.setImageDrawable(info.loadIcon(pm));
                        }
                        return item;
                    }
                };

                gridView.setAdapter(adapter);
                gridView.setOnItemClickListener((parent, v, position, id) -> {
                    ResolveInfo info = apps.get(position);
                    Intent launchIntent = new Intent();
                    launchIntent.setComponent(new ComponentName(
                            info.activityInfo.packageName,
                            info.activityInfo.name));
                    launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(launchIntent);
                    dialog.dismiss();
                });
            }

            dialog.show();
        } catch (Exception e) {
            launchSettingsApp();
        }
    }

    @Override
    public void onBackPressed() {
        // As a launcher, do nothing on back press
    }
}
