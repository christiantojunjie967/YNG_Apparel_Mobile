package com.example.yng_apparel.util;

import android.view.View;

import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.function.IntConsumer;

public final class WindowInsetsUtil {
    private WindowInsetsUtil() {}

    /** Memberi tahu tinggi status bar (px) ke view, supaya konten tidak tertimpa. */
    public static void doOnStatusBarInset(View view, IntConsumer onInset) {
        ViewCompat.setOnApplyWindowInsetsListener(view, (v, insets) -> {
            int types = WindowInsetsCompat.Type.statusBars() | WindowInsetsCompat.Type.displayCutout();
            onInset.accept(insets.getInsets(types).top);
            return insets;
        });
        ViewCompat.requestApplyInsets(view);
    }
}
