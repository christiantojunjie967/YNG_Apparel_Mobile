package com.example.yng_apparel.ui.common;

import androidx.annotation.IdRes;

/** Dipakai fragment untuk pindah tab tanpa mengenal MainActivity. */
public interface TabNavigator {
    void openTab(@IdRes int menuItemId);
}