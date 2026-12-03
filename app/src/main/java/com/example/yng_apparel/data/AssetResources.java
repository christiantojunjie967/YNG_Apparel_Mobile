package com.example.yng_apparel.data;

import androidx.annotation.DrawableRes;

/**
 * Semua gambar dikumpulkan di sini. Nilai 0 = belum ada, UI memakai warna cadangan.
 * Untuk memakai gambar: taruh file di res/drawable lalu ganti angkanya,
 * contoh: HERO_IMAGE = R.drawable.hero_doodle
 */
public final class AssetResources {
    private AssetResources() {}

    @DrawableRes public static final int HERO_IMAGE = 0;
    @DrawableRes public static final int COLLECTION_IMAGE = 0;
    @DrawableRes public static final int AVATAR_IMAGE = 0;
}
