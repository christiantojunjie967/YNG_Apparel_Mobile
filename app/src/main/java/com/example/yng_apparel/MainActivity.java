package com.example.yng_apparel;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.example.yng_apparel.data.DatabaseHelper;
import android.database.Cursor;

import com.example.yng_apparel.databinding.ActivityMainBinding;
import com.example.yng_apparel.ui.account.AccountFragment;
import com.example.yng_apparel.ui.common.TabNavigator;
import com.example.yng_apparel.ui.home.HomeFragment;
import com.example.yng_apparel.ui.search.SearchFragment;

public class MainActivity extends AppCompatActivity implements TabNavigator {
    private static final String TAG_HOME = "home";
    private static final String TAG_SEARCH = "search";
    private static final String TAG_ACCOUNT = "account";
    private static final String[] ALL_TAGS = {TAG_HOME, TAG_SEARCH, TAG_ACCOUNT};

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Konten digambar sampai ke bawah status bar (hero hitam menyatu dengan status bar).
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (savedInstanceState == null) addTabFragments();

        binding.bottomNav.setOnItemSelectedListener(item -> {
            showTab(tagFor(item.getItemId()));
            return true;
        });

        DatabaseHelper databaseHelper = new DatabaseHelper(this);
        databaseHelper.getWritableDatabase();
        SQLiteDatabase db = databaseHelper.getWritableDatabase();

        Log.d("YNG_DATABASE", "Open: " + db.isOpen());

        Cursor cursor = db.rawQuery(
                "SELECT name FROM sqlite_master WHERE type='table'",
                null
        );

        while (cursor.moveToNext()) {
            Log.d("YNG_DATABASE", "TABLE: " + cursor.getString(0));
        }

        cursor.close();
    }

    @Override
    public void openTab(int menuItemId) {
        binding.bottomNav.setSelectedItemId(menuItemId); // memicu listener di atas
    }

    // Ketiga tab dibuat sekali lalu disembunyikan/ditampilkan, jadi hasil pencarian tidak hilang saat pindah tab.
    private void addTabFragments() {
        Fragment search = new SearchFragment();
        Fragment account = new AccountFragment();
        getSupportFragmentManager().beginTransaction()
                .setReorderingAllowed(true)
                .add(R.id.fragment_container, new HomeFragment(), TAG_HOME)
                .add(R.id.fragment_container, search, TAG_SEARCH)
                .hide(search)
                .add(R.id.fragment_container, account, TAG_ACCOUNT)
                .hide(account)
                .commit();
    }

    private void showTab(String tagToShow) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction().setReorderingAllowed(true);
        for (String tag : ALL_TAGS) {
            Fragment fragment = fragmentManager.findFragmentByTag(tag);
            if (fragment == null) continue;
            if (tag.equals(tagToShow)) transaction.show(fragment);
            else transaction.hide(fragment);
        }
        transaction.commit();
    }

    private String tagFor(int menuItemId) {
        if (menuItemId == R.id.nav_search) return TAG_SEARCH;
        if (menuItemId == R.id.nav_account) return TAG_ACCOUNT;
        return TAG_HOME;
    }
}