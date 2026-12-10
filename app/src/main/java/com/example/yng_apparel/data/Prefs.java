package com.example.yng_apparel.data;

import android.content.Context;
import android.content.SharedPreferences;

/** Satu pintu ke penyimpanan lokal, dipakai semua repository. */
public final class Prefs {
    private static final String NAME = "yng_prefs";

    private Prefs() {}

    public static SharedPreferences get(Context context) {
        return context.getApplicationContext().getSharedPreferences(NAME, Context.MODE_PRIVATE);
    }
}