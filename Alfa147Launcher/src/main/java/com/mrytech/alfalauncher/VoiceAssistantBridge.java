package com.mrytech.alfalauncher;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.util.Log;
import android.widget.Toast;

/**
 * Voice Assistant & Google Gemini Integration Bridge:
 * 1. Bypasses restricted system assistant locks.
 * 2. Redirects steering wheel voice buttons and voice triggers directly to Google Gemini.
 * 3. Gracefully falls back to Google Voice Search or Assistant if Gemini app isn't installed.
 */
public class VoiceAssistantBridge {

    private static final String TAG = "Alfa147_VoiceBridge";

    // Known Gemini & Google Assistant packages
    public static final String PKG_GEMINI = "com.google.android.apps.bard";
    public static final String PKG_GOOGLE_SEARCH = "com.google.android.googlequicksearchbox";
    public static final String PKG_GOOGLE_ASSISTANT = "com.google.android.apps.googleassistant";

    /**
     * Launches Google Gemini in voice listening / conversational mode
     */
    public static boolean launchGeminiOrAssistant(Context context) {
        if (context == null) return false;

        PackageManager pm = context.getPackageManager();

        // 1. Try launching Google Gemini explicitly
        try {
            Intent geminiIntent = pm.getLaunchIntentForPackage(PKG_GEMINI);
            if (geminiIntent != null) {
                geminiIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED);
                geminiIntent.putExtra("android.speech.extra.PROMPT", "Google Gemini Dinliyor...");
                context.startActivity(geminiIntent);
                Log.i(TAG, "Google Gemini launched successfully.");
                return true;
            }
        } catch (Exception e) {
            Log.w(TAG, "Gemini direct launch fallback: " + e.getMessage());
        }

        // 2. Try Standard Voice Search Intent targeting Google Search / Gemini Bridge
        try {
            Intent voiceSearch = new Intent(Intent.ACTION_VOICE_COMMAND);
            voiceSearch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            voiceSearch.setPackage(PKG_GOOGLE_SEARCH);
            if (voiceSearch.resolveActivity(pm) != null) {
                context.startActivity(voiceSearch);
                Log.i(TAG, "Google Voice Command launched with search package.");
                return true;
            }
        } catch (Exception ignored) {
        }

        // 3. Try Generic Assist Intent
        try {
            Intent assistIntent = new Intent(Intent.ACTION_ASSIST);
            assistIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            if (assistIntent.resolveActivity(pm) != null) {
                context.startActivity(assistIntent);
                Log.i(TAG, "Generic Assist launched.");
                return true;
            }
        } catch (Exception ignored) {
        }

        // 4. Try Google Assistant standalone
        try {
            Intent assistantIntent = pm.getLaunchIntentForPackage(PKG_GOOGLE_ASSISTANT);
            if (assistantIntent != null) {
                assistantIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(assistantIntent);
                Log.i(TAG, "Google Assistant launched.");
                return true;
            }
        } catch (Exception ignored) {
        }

        // 5. Fallback Web Gemini if no app is installed
        try {
            Intent webGemini = new Intent(Intent.ACTION_VIEW, Uri.parse("https://gemini.google.com"));
            webGemini.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(webGemini);
            return true;
        } catch (Exception e) {
            Toast.makeText(context, "Google Gemini veya Asistan bulunamadı", Toast.LENGTH_SHORT).show();
            return false;
        }
    }
}
