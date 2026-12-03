package com.example.yng_apparel;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.content.res.ColorStateList;
import android.graphics.Color;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

import com.example.yng_apparel.fragments.HomeFragment;
import com.example.yng_apparel.fragments.ProductsFragment;
import com.example.yng_apparel.fragments.ProfileFragment;

public class MainActivity extends FragmentActivity {

    ImageView home, search, account, categoriesButton;

    private final int ACTIVE_COLOR = Color.parseColor("#FF8C00");
    private final int INACTIVE_COLOR = Color.parseColor("#808080");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bottom navigation
        home = findViewById(R.id.btn_bottom_home);
        search = findViewById(R.id.btn_bottom_search);
        account = findViewById(R.id.btn_bottom_account);

        // Top bar category button
        categoriesButton = findViewById(R.id.btn_top_sidebar);

        // Open Home by default
        if (savedInstanceState == null) {
            loadFragment(new HomeFragment());
            updateNavigation(home);
        }

        // Home navigation
        home.setOnClickListener(v -> {
            loadFragment(new HomeFragment());
            updateNavigation(home);
        });

        // Products navigation
        search.setOnClickListener(v -> {
            loadFragment(new ProductsFragment());
            updateNavigation(search);
        });

        // Profile navigation
        account.setOnClickListener(v -> {
            loadFragment(new ProfileFragment());
            updateNavigation(account);
        });

        // Category popup
        categoriesButton.setOnClickListener(v -> openCategories());
    }

    private void openCategories() {

        Fragment currentFragment = getSupportFragmentManager()
                .findFragmentById(R.id.fragment_container);

        if (currentFragment instanceof ProductsFragment) {

            ((ProductsFragment) currentFragment)
                    .openCategoryPopup(categoriesButton);

        } else {

            ProductsFragment productsFragment = new ProductsFragment();

            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, productsFragment)
                    .runOnCommit(() -> {
                        updateNavigation(search);
                        productsFragment.openCategoryPopup(categoriesButton);
                    })
                    .commit();
        }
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

    // Switch fragments
    private void loadFragment(Fragment fragment) {

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}
