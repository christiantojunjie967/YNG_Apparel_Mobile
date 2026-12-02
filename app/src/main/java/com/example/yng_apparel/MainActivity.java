package com.example.yng_apparel;

import android.os.Bundle;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

import com.example.yng_apparel.fragments.HomeFragment;
import com.example.yng_apparel.fragments.ProductsFragment;

import com.example.yng_apparel.fragments.ProfileFragment;

public class MainActivity extends FragmentActivity {

    TextView home, products, categories, cart, profile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Find navigation buttons
        home = findViewById(R.id.nav_home);
        products = findViewById(R.id.nav_products);
        profile = findViewById(R.id.nav_profile);

        // Open Home by default
        if (savedInstanceState == null) {
            loadFragment(new HomeFragment());
        }

        // Navigation listeners
        home.setOnClickListener(v ->
                loadFragment(new HomeFragment()));

        products.setOnClickListener(v ->
                loadFragment(new ProductsFragment()));

        profile.setOnClickListener(v ->
                loadFragment(new ProfileFragment()));
    }

    private void loadFragment(Fragment fragment) {

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}
