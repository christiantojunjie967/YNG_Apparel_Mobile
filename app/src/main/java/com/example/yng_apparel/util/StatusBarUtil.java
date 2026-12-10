package com.example.yng_apparel.util;

import android.app.Activity;
import android.view.Window;

import androidx.core.view.WindowCompat;

public final class StatusBarUtil {
    private StatusBarUtil() {}

    /** darkIcons = true untuk latar terang (ikon gelap), false untuk latar gelap (ikon terang). */
    public static void setDarkIcons(Activity activity, boolean darkIcons) {
        Window window = activity.getWindow();
        WindowCompat.getInsetsController(window, window.getDecorView())
                .setAppearanceLightStatusBars(darkIcons);
    }
}
