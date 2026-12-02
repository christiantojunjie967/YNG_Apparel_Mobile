
package com.example.yng_apparel;

import android.os.Bundle;
import android.widget.ImageView;
import android.content.res.ColorStateList;
import android.graphics.Color;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

import com.example.yng_apparel.fragments.HomeFragment;
import com.example.yng_apparel.fragments.ProductsFragment;
import com.example.yng_apparel.fragments.ProfileFragment;

public class MainActivity extends FragmentActivity {

    ImageView home, search, account;

    private final int ACTIVE_COLOR = Color.parseColor("#FF8C00");
    private final int INACTIVE_COLOR = Color.parseColor("#808080");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Find navigation icons
        home = findViewById(R.id.btn_bottom_home);
        search = findViewById(R.id.btn_bottom_search);
        account = findViewById(R.id.btn_bottom_account);

        // Open Home by default
        if (savedInstanceState == null) {
            loadFragment(new HomeFragment());
            updateNavigation(home);
        }

        // Navigation listeners
        home.setOnClickListener(v -> {
            loadFragment(new HomeFragment());
            updateNavigation(home);
        });

        search.setOnClickListener(v -> {
            loadFragment(new ProductsFragment());
            updateNavigation(search);
        });

        account.setOnClickListener(v -> {
            loadFragment(new ProfileFragment());
            updateNavigation(account);
        });
    }

    // Change icon colors
    private void updateNavigation(ImageView selectedIcon) {

        home.setImageTintList(ColorStateList.valueOf(INACTIVE_COLOR));
        search.setImageTintList(ColorStateList.valueOf(INACTIVE_COLOR));
        account.setImageTintList(ColorStateList.valueOf(INACTIVE_COLOR));

        selectedIcon.setImageTintList(
                ColorStateList.valueOf(ACTIVE_COLOR)
        );
    }

    private void loadFragment(Fragment fragment) {

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}
