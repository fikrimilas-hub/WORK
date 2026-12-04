package com.alfa147.launcher;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnRadio = (Button) findViewById(R.id.btnRadio);
        Button btnCarLink = (Button) findViewById(R.id.btnCarLink);
        Button btnApps = (Button) findViewById(R.id.btnApps);

        // 1. FM Radio Launcher
        btnRadio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                launchApp(new String[]{
                        "com.syu.radio",
                        "com.android.fmradio",
                        "com.ts.radio",
                        "com.microntek.radio"
                }, "Radyo");
            }
        });

        // 2. CarLink Launcher
        btnCarLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                launchApp(new String[]{
                        "com.syu.carlink",
                        "com.zjinnova.zlink",
                        "com.zjinnova.zlink.carlink"
                }, "CarLink");
            }
        });

        // 3. All Apps / Settings Launcher
        btnApps.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_SET_WALLPAPER);
                try {
                    // Try to launch Android Settings or default Apps action
                    Intent settingsIntent = new Intent(android.provider.Settings.ACTION_SETTINGS);
                    startActivity(settingsIntent);
                } catch (Exception e) {
                    Toast.makeText(MainActivity.this, "Ayarlar açılıyor...", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void launchApp(String[] packageNames, String appName) {
        for (String pkg : packageNames) {
            Intent intent = getPackageManager().getLaunchIntentForPackage(pkg);
            if (intent != null) {
                try {
                    startActivity(intent);
                    return;
                } catch (Exception e) {
                    // try next
                }
            }
        }
        Toast.makeText(this, appName + " uygulaması bulunamadı.", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onBackPressed() {
        // As a launcher, do not exit on back press
    }
}
