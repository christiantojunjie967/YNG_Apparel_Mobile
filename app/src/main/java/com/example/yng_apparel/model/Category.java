package com.example.yng_apparel.model;

import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;

public final class Category {
    private final CategoryId id;
    private final String label;
    @ColorRes private final int tintRes; // warna cadangan selama gambar belum ada
    @DrawableRes private final int imageRes; // 0 = belum ada gambar

    public Category(CategoryId id, String label, @ColorRes int tintRes, @DrawableRes int imageRes) {
        this.id = id;
        this.label = label;
        this.tintRes = tintRes;
        this.imageRes = imageRes;
    }

    public CategoryId getId() { return id; }
    public String getLabel() { return label; }
    @ColorRes public int getTintRes() { return tintRes; }
    @DrawableRes public int getImageRes() { return imageRes; }
}
