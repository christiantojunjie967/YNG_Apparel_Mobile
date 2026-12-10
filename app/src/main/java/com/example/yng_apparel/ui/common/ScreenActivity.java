package com.example.yng_apparel.ui.common;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.yng_apparel.databinding.ActivityScreenBinding;
import com.example.yng_apparel.util.StatusBarUtil;

public abstract class ScreenActivity extends AppCompatActivity {

    @StringRes
    protected abstract int titleRes();

    protected abstract View onCreateContent(@NonNull LayoutInflater inflater, @NonNull ViewGroup parent);

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);

        ActivityScreenBinding screen = ActivityScreenBinding.inflate(getLayoutInflater());
        setContentView(screen.getRoot());
        StatusBarUtil.setDarkIcons(this, true);

        // Jarak aman: status bar di atas, navigasi atau keyboard di bawah.
        ViewCompat.setOnApplyWindowInsetsListener(screen.getRoot(), (view, insets) -> {
            Insets bars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            int ime = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
            view.setPadding(0, bars.top, 0, Math.max(bars.bottom, ime));
            return WindowInsetsCompat.CONSUMED;
        });

        screen.screenTitle.setText(titleRes());
        screen.btnBack.setOnClickListener(v -> finish());
        screen.content.addView(onCreateContent(getLayoutInflater(), screen.content));
    }

    protected void showToast(@StringRes int messageRes) {
        Toast.makeText(this, messageRes, Toast.LENGTH_SHORT).show();
    }
}