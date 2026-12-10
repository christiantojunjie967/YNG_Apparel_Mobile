
## `app\src\androidTest\java\com\example\yng_apparel\ExampleInstrumentedTest.kt`

```kt
package com.example.yng_apparel

import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4

import org.junit.Test
import org.junit.runner.RunWith

import org.junit.Assert.*

/**
 * Instrumented test, which will execute on an Android device.
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {
    @Test
    fun useAppContext() {
        // Context of the app under test.
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        assertEquals("com.example.yng_apparel", appContext.packageName)
    }
}
```

## `app\src\main\AndroidManifest.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android">

    <application
        android:allowBackup="true"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.YNGApparel">

        <activity
            android:name=".MainActivity"
            android:exported="true">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>

    </application>

</manifest>

```

## `app\src\main\java\com\example\yng_apparel\data\AssetResources.java`

```java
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

```

## `app\src\main\java\com\example\yng_apparel\data\CategoryRepository.java`

```java
package com.example.yng_apparel.data;

import com.example.yng_apparel.R;
import com.example.yng_apparel.model.Category;
import com.example.yng_apparel.model.CategoryId;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class CategoryRepository {
    private CategoryRepository() {}

    private static final List<Category> ALL = Collections.unmodifiableList(Arrays.asList(
            new Category(CategoryId.TSHIRT, "T-Shirt", R.color.tile_tshirt, 0),
            new Category(CategoryId.PERFUMES, "Perfumes", R.color.tile_perfumes, 0),
            new Category(CategoryId.PANTS, "Pants", R.color.tile_pants, 0),
            new Category(CategoryId.JACKET, "Jacket", R.color.tile_jacket, 0),
            new Category(CategoryId.ACCESSORIES, "Accessories", R.color.tile_accessories, 0)
    ));

    public static List<Category> getAll() {
        return ALL;
    }

    public static Category getById(CategoryId id) {
        for (Category category : ALL) {
            if (category.getId() == id) return category;
        }
        throw new IllegalArgumentException("Kategori tidak ditemukan: " + id);
    }
}

```

## `app\src\main\java\com\example\yng_apparel\data\ProductRepository.java`

```java
package com.example.yng_apparel.data;

import com.example.yng_apparel.model.CategoryId;
import com.example.yng_apparel.model.Product;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class ProductRepository {
    private ProductRepository() {}

    private static final List<Product> ALL = Collections.unmodifiableList(Arrays.asList(
            new Product("p01", "Oversize Tee Black", CategoryId.TSHIRT, 189000, 0),
            new Product("p02", "Boxy Tee White", CategoryId.TSHIRT, 175000, 0),
            new Product("p03", "Graphic Tee Doodle", CategoryId.TSHIRT, 199000, 0),
            new Product("p04", "Cargo Pants Olive", CategoryId.PANTS, 359000, 0),
            new Product("p05", "Straight Jeans Washed", CategoryId.PANTS, 389000, 0),
            new Product("p06", "Jogger Pants Black", CategoryId.PANTS, 299000, 0),
            new Product("p07", "Bomber Jacket Black", CategoryId.JACKET, 549000, 0),
            new Product("p08", "Coach Jacket Navy", CategoryId.JACKET, 479000, 0),
            new Product("p09", "Eau de Parfum Noir", CategoryId.PERFUMES, 259000, 0),
            new Product("p10", "Eau de Parfum Ember", CategoryId.PERFUMES, 259000, 0),
            new Product("p11", "Bucket Hat Classic", CategoryId.ACCESSORIES, 129000, 0),
            new Product("p12", "Leather Belt Matte", CategoryId.ACCESSORIES, 149000, 0)
    ));

    public static List<Product> getAll() {
        return ALL;
    }
}

```

## `app\src\main\java\com\example\yng_apparel\fragments\CartFragment.java`

```java
package com.example.yng_apparel.fragments;

import androidx.fragment.app.Fragment;

import com.example.yng_apparel.R;

public class CartFragment extends Fragment {

    public CartFragment() {
        super(R.layout.fragment_cart);
    }
}

```

## `app\src\main\java\com\example\yng_apparel\fragments\CategoriesFragment.java`

```java
package com.example.yng_apparel.fragments;

import androidx.fragment.app.Fragment;

import com.example.yng_apparel.R;

public class CategoriesFragment extends Fragment {

    public CategoriesFragment() {
        super(R.layout.fragment_categories);
    }
}

```

## `app\src\main\java\com\example\yng_apparel\fragments\HomeFragment.java`

```java
package com.example.yng_apparel.fragments;

import androidx.fragment.app.Fragment;

import com.example.yng_apparel.R;

public class HomeFragment extends Fragment {

    public HomeFragment() {
        super(R.layout.fragment_home);
    }
}

```

## `app\src\main\java\com\example\yng_apparel\fragments\ProductsFragment.java`

```java

package com.example.yng_apparel.fragments;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.yng_apparel.R;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ProductsFragment extends Fragment {

    private TextView categoryTitle;
    private LinearLayout productList;

    private final List<Product> products = Arrays.asList(
            new Product("Oversized T-Shirt", "T-Shirt", 150000),
            new Product("Basic T-Shirt", "T-Shirt", 100000),
            new Product("Classic Hoodie", "Hoodie", 250000),
            new Product("Oversized Hoodie", "Hoodie", 300000),
            new Product("Cargo Pants", "Pants", 200000),
            new Product("Jogger Pants", "Pants", 180000)
    );

    public ProductsFragment() {
        super(R.layout.fragment_products);
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState
    ) {
        super.onViewCreated(view, savedInstanceState);

        categoryTitle = view.findViewById(R.id.txt_category_title);
        productList = view.findViewById(R.id.product_list);

        filterProducts("All");
    }

    private void filterProducts(String category) {

        productList.removeAllViews();

        categoryTitle.setText(
                category.equals("All") ? "All Products" : category
        );

        for (Product product : products) {

            if (category.equals("All") ||
                    product.category.equals(category)) {

                TextView item = new TextView(requireContext());

                item.setText(
                        product.name + " - Rp" + product.price
                );

                item.setTextSize(16);
                item.setTextColor(Color.BLACK);
                item.setPadding(16, 20, 16, 20);

                productList.addView(item);
            }
        }
    }

    private void showCategoryPopup(View anchor) {

        View popupView = LayoutInflater.from(requireContext())
                .inflate(R.layout.layout_category_popup, null);

        PopupWindow popupWindow = new PopupWindow(
                popupView,
                dpToPx(200),
                ViewGroup.LayoutParams.WRAP_CONTENT,
                true
        );

        popupWindow.setBackgroundDrawable(
                new ColorDrawable(Color.WHITE)
        );

        popupWindow.setOutsideTouchable(true);

        popupView.findViewById(R.id.category_all)
                .setOnClickListener(v -> {
                    filterProducts("All");
                    popupWindow.dismiss();
                });

        popupView.findViewById(R.id.category_tshirt)
                .setOnClickListener(v -> {
                    filterProducts("T-Shirt");
                    popupWindow.dismiss();
                });

        popupView.findViewById(R.id.category_hoodie)
                .setOnClickListener(v -> {
                    filterProducts("Hoodie");
                    popupWindow.dismiss();
                });

        popupView.findViewById(R.id.category_pants)
                .setOnClickListener(v -> {
                    filterProducts("Pants");
                    popupWindow.dismiss();
                });

        popupWindow.showAsDropDown(anchor);
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources()
                .getDisplayMetrics().density);
    }

    public void openCategoryPopup(View anchor) {
        showCategoryPopup(anchor);
    }

    private static class Product {

        String name;
        String category;
        int price;

        Product(String name, String category, int price) {
            this.name = name;
            this.category = category;
            this.price = price;
        }
    }
}

```

## `app\src\main\java\com\example\yng_apparel\fragments\ProfileFragment.java`

```java
package com.example.yng_apparel.fragments;

import androidx.fragment.app.Fragment;

import com.example.yng_apparel.R;

public class ProfileFragment extends Fragment {

    public ProfileFragment() {
        super(R.layout.fragment_profile);
    }
}

```

## `app\src\main\java\com\example\yng_apparel\MainActivity.java`

```java
package com.example.yng_apparel;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.yng_apparel.databinding.ActivityMainBinding;
import com.example.yng_apparel.ui.account.AccountFragment;
import com.example.yng_apparel.ui.home.HomeFragment;
import com.example.yng_apparel.ui.search.SearchFragment;

public class MainActivity extends AppCompatActivity {
    private static final String TAG_HOME = "home";
    private static final String TAG_SEARCH = "search";
    private static final String TAG_ACCOUNT = "account";
    private static final String[] ALL_TAGS = {TAG_HOME, TAG_SEARCH, TAG_ACCOUNT};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Konten digambar sampai ke bawah status bar (hero hitam menyatu dengan status bar).
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);

        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (savedInstanceState == null) addTabFragments();

        binding.bottomNav.setOnItemSelectedListener(item -> {
            showTab(tagFor(item.getItemId()));
            return true;
        });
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

```

## `app\src\main\java\com\example\yng_apparel\model\Category.java`

```java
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

```

## `app\src\main\java\com\example\yng_apparel\model\CategoryId.java`

```java
package com.example.yng_apparel.model;

public enum CategoryId {
    TSHIRT,
    PERFUMES,
    PANTS,
    JACKET,
    ACCESSORIES
}

```

## `app\src\main\java\com\example\yng_apparel\model\Product.java`

```java
package com.example.yng_apparel.model;

import androidx.annotation.DrawableRes;

public final class Product {
    private final String id;
    private final String name;
    private final CategoryId categoryId;
    private final int price; // dalam rupiah
    @DrawableRes private final int imageRes; // 0 = belum ada gambar

    public Product(String id, String name, CategoryId categoryId, int price, @DrawableRes int imageRes) {
        this.id = id;
        this.name = name;
        this.categoryId = categoryId;
        this.price = price;
        this.imageRes = imageRes;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public CategoryId getCategoryId() { return categoryId; }
    public int getPrice() { return price; }
    @DrawableRes public int getImageRes() { return imageRes; }
}

```

## `app\src\main\java\com\example\yng_apparel\ui\account\AccountFragment.java`

```java

package com.example.yng_apparel.ui.account;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.ImageViewCompat;

import com.example.yng_apparel.data.AssetResources;
import com.example.yng_apparel.databinding.FragmentAccountBinding;
import com.example.yng_apparel.ui.common.TabFragment;
import com.example.yng_apparel.util.WindowInsetsUtil;

public class AccountFragment extends TabFragment {

    private FragmentAccountBinding binding;

    @Override
    protected boolean hasDarkStatusBarIcons() {
        return true; // White status bar background, dark icons
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        binding = FragmentAccountBinding.inflate(
                inflater, container, false
        );

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        setupAvatar();
        setupTopBar();
        setupAccountMenu();

        // Apply status bar inset ONLY to the top bar.
        WindowInsetsUtil.doOnStatusBarInset(
                view,
                this::applyTopInset
        );
    }

    private void setupAvatar() {

        if (AssetResources.AVATAR_IMAGE != 0) {

            binding.avatarImage.setImageResource(
                    AssetResources.AVATAR_IMAGE
            );

            ImageViewCompat.setImageTintList(
                    binding.avatarImage, null
            );

            binding.avatarImage.setPadding(0, 0, 0, 0);

            binding.avatarImage.setScaleType(
                    ImageView.ScaleType.CENTER_CROP
            );
        }
    }

    private void setupTopBar() {

        // Hamburger menu
        binding.topBar.btnTopSidebar.setOnClickListener(v ->
                Toast.makeText(
                        requireContext(),
                        "Sidebar clicked",
                        Toast.LENGTH_SHORT
                ).show()
        );

        // Wishlist
        binding.topBar.btnTopWishlist.setOnClickListener(v ->
                Toast.makeText(
                        requireContext(),
                        "Wishlist clicked",
                        Toast.LENGTH_SHORT
                ).show()
        );

        // Shopping cart
        binding.topBar.btnTopCart.setOnClickListener(v ->
                Toast.makeText(
                        requireContext(),
                        "Cart clicked",
                        Toast.LENGTH_SHORT
                ).show()
        );
    }

    private void setupAccountMenu() {

        binding.menuPersonalInfo.setOnClickListener(v ->
                showMessage("Personal Information")
        );

        binding.menuAddresses.setOnClickListener(v ->
                showMessage("My Addresses")
        );

        binding.menuWishlist.setOnClickListener(v ->
                showMessage("My Wishlist")
        );

        binding.menuPayment.setOnClickListener(v ->
                showMessage("Payment Methods")
        );

        binding.menuHelp.setOnClickListener(v ->
                showMessage("Help Center")
        );

        binding.btnLogout.setOnClickListener(v ->
                showMessage("Logout clicked")
        );
    }

    private void showMessage(String message) {

        Toast.makeText(
                requireContext(),
                message,
                Toast.LENGTH_SHORT
        ).show();
    }

    private void applyTopInset(int statusBarHeight) {

        if (binding == null) return;

        View topBar = binding.topBar.getRoot();

        topBar.setPadding(
                topBar.getPaddingLeft(),
                statusBarHeight,
                topBar.getPaddingRight(),
                topBar.getPaddingBottom()
        );
    }

    @Override
    public void onDestroyView() {

        super.onDestroyView();

        binding = null;
    }
}

```

## `app\src\main\java\com\example\yng_apparel\ui\common\GridSpacingDecoration.java`

```java
package com.example.yng_apparel.ui.common;

import android.graphics.Rect;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/** Jarak antar kartu di grid: tepi layar = edge, antar kolom = gap, antar baris = gap. */
public class GridSpacingDecoration extends RecyclerView.ItemDecoration {
    private final int spanCount;
    private final int gap;
    private final int edge;

    public GridSpacingDecoration(int spanCount, int gap, int edge) {
        this.spanCount = spanCount;
        this.gap = gap;
        this.edge = edge;
    }

    @Override
    public void getItemOffsets(@NonNull Rect outRect, @NonNull View view,
                               @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
        int position = parent.getChildAdapterPosition(view);
        if (position == RecyclerView.NO_POSITION) return;

        int column = position % spanCount;
        outRect.left = column == 0 ? edge : gap / 2;
        outRect.right = column == spanCount - 1 ? edge : gap / 2;
        outRect.bottom = gap;
    }
}

```

## `app\src\main\java\com\example\yng_apparel\ui\common\TabFragment.java`

```java
package com.example.yng_apparel.ui.common;

import android.view.View;

import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;

import com.example.yng_apparel.util.StatusBarUtil;

/**
 * Dasar untuk tiap tab. Karena tab disembunyikan (hide/show) dan tidak dibuat ulang,
 * warna ikon status bar dan inset harus diterapkan lagi tiap tab ditampilkan.
 */
public abstract class TabFragment extends Fragment {

    /** true kalau latar atas tab ini terang (ikon status bar jadi gelap). */
    protected abstract boolean hasDarkStatusBarIcons();

    @Override
    public void onResume() {
        super.onResume();
        applyStatusBarStyle();
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) return;
        applyStatusBarStyle();
        View view = getView();
        if (view != null) ViewCompat.requestApplyInsets(view);
    }

    private void applyStatusBarStyle() {
        if (isHidden() || getActivity() == null) return;
        StatusBarUtil.setDarkIcons(getActivity(), hasDarkStatusBarIcons());
    }
}

```

## `app\src\main\java\com\example\yng_apparel\ui\home\CategoryAdapter.java`

```java
package com.example.yng_apparel.ui.home;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.yng_apparel.databinding.ItemCategoryTileBinding;
import com.example.yng_apparel.model.Category;

import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.ViewHolder> {
    private final List<Category> categories;
    private final int tileWidthPx;

    public CategoryAdapter(List<Category> categories, int tileWidthPx) {
        this.categories = categories;
        this.tileWidthPx = tileWidthPx;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCategoryTileBinding binding = ItemCategoryTileBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        ViewGroup.LayoutParams params = binding.getRoot().getLayoutParams();
        params.width = tileWidthPx; // tinggi mengikuti rasio di item_category_tile.xml
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Category category = categories.get(position);
        ItemCategoryTileBinding binding = holder.binding;
        Context context = binding.getRoot().getContext();

        binding.tileContent.setBackgroundColor(ContextCompat.getColor(context, category.getTintRes()));
        binding.tileContent.setContentDescription(category.getLabel());
        binding.tileLabel.setText(category.getLabel());

        boolean hasImage = category.getImageRes() != 0;
        if (hasImage) binding.tileImage.setImageResource(category.getImageRes());
        binding.tileImage.setVisibility(hasImage ? View.VISIBLE : View.GONE);
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final ItemCategoryTileBinding binding;

        ViewHolder(ItemCategoryTileBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}

```

## `app\src\main\java\com\example\yng_apparel\ui\home\HomeFragment.java`

```java
package com.example.yng_apparel.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.yng_apparel.R;
import com.example.yng_apparel.data.AssetResources;
import com.example.yng_apparel.data.CategoryRepository;
import com.example.yng_apparel.databinding.FragmentHomeBinding;
import com.example.yng_apparel.ui.common.TabFragment;
import com.example.yng_apparel.util.WindowInsetsUtil;

public class HomeFragment extends TabFragment {
    private FragmentHomeBinding binding;
    private int lastPageHeight = -1;

    @Override
    protected boolean hasDarkStatusBarIcons() {
        return false; // top bar hitam -> ikon status bar terang
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        setupImages();
        setupCategoryRow();
        setupSnapScroll();
        setupSidebar();
        WindowInsetsUtil.doOnStatusBarInset(view, this::applyTopInset);
    }

    private void setupImages() {
        if (AssetResources.HERO_IMAGE != 0) {
            binding.heroImage.setImageResource(AssetResources.HERO_IMAGE);
            binding.heroImage.setVisibility(View.VISIBLE);
        }
        if (AssetResources.COLLECTION_IMAGE != 0) {
            binding.collectionBanner.collectionImage.setImageResource(AssetResources.COLLECTION_IMAGE);
            binding.collectionBanner.collectionImage.setVisibility(View.VISIBLE);
        }
    }

    private void setupCategoryRow() {
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        int tileWidth = (int) getResources().getFraction(R.fraction.tile_width_ratio, screenWidth, screenWidth);

        binding.categoryRow.setLayoutManager(
                new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        binding.categoryRow.setAdapter(new CategoryAdapter(CategoryRepository.getAll(), tileWidth));
    }

    private void setupSnapScroll() {
        // Tinggi satu "layar" = tinggi area scroll (di atas navbar). Hero dibuat setinggi itu.
        binding.scrollView.addOnLayoutChangeListener((v, left, top, right, bottom,
                                                      oldLeft, oldTop, oldRight, oldBottom) -> {
            int pageHeight = bottom - top;
            if (pageHeight <= 0 || pageHeight == lastPageHeight) return;
            lastPageHeight = pageHeight;
            applyPageHeight(pageHeight);
        });
        binding.scrollHint.setOnClickListener(v -> binding.scrollView.scrollToSecondPage());
    }

    private void applyPageHeight(int pageHeight) {
        ViewGroup.LayoutParams params = binding.hero.getLayoutParams();
        params.height = pageHeight;
        binding.hero.setLayoutParams(params);
        binding.section.setMinimumHeight(pageHeight);
        binding.scrollView.setSnapOffset(pageHeight);
    }

    private void applyTopInset(int statusBarHeight) {

        if (binding == null) return;

        View topBar = binding.topBar.getRoot();

        topBar.setPadding(
                topBar.getPaddingLeft(),
                statusBarHeight,
                topBar.getPaddingRight(),
                topBar.getPaddingBottom()
        );
    }

    private void setupSidebar() {

        binding.sidebar.getRoot().setVisibility(View.GONE);

        binding.topBar.btnTopSidebar.setOnClickListener(v -> {

            binding.sidebar.getRoot().setVisibility(View.VISIBLE);

        });

        binding.sidebar.categoryAll.setOnClickListener(v -> {
            binding.sidebar.getRoot().setVisibility(View.GONE);
        });

        binding.sidebar.categoryTshirt.setOnClickListener(v -> {
            binding.sidebar.getRoot().setVisibility(View.GONE);
        });

        binding.sidebar.categoryHoodie.setOnClickListener(v -> {
            binding.sidebar.getRoot().setVisibility(View.GONE);
        });

        binding.sidebar.categoryPants.setOnClickListener(v -> {
            binding.sidebar.getRoot().setVisibility(View.GONE);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
        lastPageHeight = -1;
    }
}

```

## `app\src\main\java\com\example\yng_apparel\ui\search\ProductAdapter.java`

```java
package com.example.yng_apparel.ui.search;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.yng_apparel.data.CategoryRepository;
import com.example.yng_apparel.databinding.ItemProductBinding;
import com.example.yng_apparel.model.Category;
import com.example.yng_apparel.model.Product;
import com.example.yng_apparel.util.PriceFormatter;

public class ProductAdapter extends ListAdapter<Product, ProductAdapter.ViewHolder> {

    private static final DiffUtil.ItemCallback<Product> DIFF = new DiffUtil.ItemCallback<Product>() {
        @Override
        public boolean areItemsTheSame(@NonNull Product oldItem, @NonNull Product newItem) {
            return oldItem.getId().equals(newItem.getId());
        }

        @Override
        public boolean areContentsTheSame(@NonNull Product oldItem, @NonNull Product newItem) {
            return oldItem.getId().equals(newItem.getId()); // data produk tidak berubah
        }
    };

    public ProductAdapter() {
        super(DIFF);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(ItemProductBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product product = getItem(position);
        Category category = CategoryRepository.getById(product.getCategoryId());
        ItemProductBinding binding = holder.binding;
        Context context = binding.getRoot().getContext();

        binding.thumb.setBackgroundColor(ContextCompat.getColor(context, category.getTintRes()));
        binding.name.setText(product.getName());
        binding.category.setText(category.getLabel());
        binding.price.setText(PriceFormatter.format(product.getPrice()));

        boolean hasImage = product.getImageRes() != 0;
        if (hasImage) binding.thumbImage.setImageResource(product.getImageRes());
        binding.thumbImage.setVisibility(hasImage ? View.VISIBLE : View.GONE);
        binding.thumbPlaceholder.setVisibility(hasImage ? View.GONE : View.VISIBLE);
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final ItemProductBinding binding;

        ViewHolder(ItemProductBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}

```

## `app\src\main\java\com\example\yng_apparel\ui\search\SearchFragment.java`

```java
package com.example.yng_apparel.ui.search;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;

import com.example.yng_apparel.R;
import com.example.yng_apparel.data.ProductRepository;
import com.example.yng_apparel.databinding.FragmentSearchBinding;
import com.example.yng_apparel.model.Product;
import com.example.yng_apparel.ui.common.GridSpacingDecoration;
import com.example.yng_apparel.ui.common.TabFragment;
import com.example.yng_apparel.util.ProductSearch;
import com.example.yng_apparel.util.WindowInsetsUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SearchFragment extends TabFragment {
    private static final int SPAN_COUNT = 2;

    private FragmentSearchBinding binding;
    private ProductAdapter adapter;
    private List<Product> randomProducts;
    @Nullable private String submittedQuery; // null = belum mencari

    @Override
    protected boolean hasDarkStatusBarIcons() {
        return true; // latar putih -> ikon status bar gelap
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentSearchBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (randomProducts == null) randomProducts = shuffledProducts();

        setupList();
        setupSearchBar();
        WindowInsetsUtil.doOnStatusBarInset(view, this::applyTopInset);
        render();
    }

    private void setupList() {
        int gap = getResources().getDimensionPixelSize(R.dimen.grid_gap);
        int edge = getResources().getDimensionPixelSize(R.dimen.screen_padding);

        adapter = new ProductAdapter();
        binding.productList.setLayoutManager(new GridLayoutManager(requireContext(), SPAN_COUNT));
        binding.productList.addItemDecoration(new GridSpacingDecoration(SPAN_COUNT, gap, edge));
        binding.productList.setAdapter(adapter);
    }

    private void setupSearchBar() {
        binding.searchInput.setOnEditorActionListener((textView, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                submit();
                return true;
            }
            return false;
        });
        binding.searchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (binding == null) return;
                binding.clearButton.setVisibility(s.length() > 0 ? View.VISIBLE : View.GONE);
            }
        });
        binding.searchButton.setOnClickListener(v -> submit());
        binding.clearButton.setOnClickListener(v -> binding.searchInput.setText(""));
        binding.backButton.setOnClickListener(v -> reset());
    }

    private void submit() {
        String trimmed = binding.searchInput.getText().toString().trim();
        hideKeyboard();
        if (trimmed.isEmpty()) {
            reset();
            return;
        }
        submittedQuery = trimmed;
        render();
    }

    // Kembali ke tampilan awal: kotak kosong, produk diacak ulang.
    private void reset() {
        binding.searchInput.setText("");
        submittedQuery = null;
        randomProducts = shuffledProducts();
        render();
    }

    private void render() {
        boolean hasSearched = submittedQuery != null;
        List<Product> products = hasSearched
                ? ProductSearch.search(submittedQuery)
                : randomProducts;

        adapter.submitList(new ArrayList<>(products));

        binding.listTitle.setText(hasSearched
                ? getString(R.string.search_results_title, products.size())
                : getString(R.string.search_random_title));
        binding.backButton.setVisibility(hasSearched ? View.VISIBLE : View.GONE);

        boolean showEmpty = hasSearched && products.isEmpty();
        binding.emptyMessage.setVisibility(showEmpty ? View.VISIBLE : View.GONE);
        if (showEmpty) binding.emptyMessage.setText(getString(R.string.search_empty, submittedQuery));
    }

    private void applyTopInset(int statusBarHeight) {
        if (binding == null) return;
        binding.searchRow.setPadding(
                binding.searchRow.getPaddingLeft(),
                statusBarHeight + getResources().getDimensionPixelSize(R.dimen.search_row_top_gap),
                binding.searchRow.getPaddingRight(),
                binding.searchRow.getPaddingBottom());
    }

    private List<Product> shuffledProducts() {
        List<Product> copy = new ArrayList<>(ProductRepository.getAll());
        Collections.shuffle(copy);
        return copy;
    }

    private void hideKeyboard() {
        InputMethodManager imm = requireContext().getSystemService(InputMethodManager.class);
        if (imm != null) imm.hideSoftInputFromWindow(binding.searchInput.getWindowToken(), 0);
        binding.searchInput.clearFocus();
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden && binding != null) hideKeyboard();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

```

## `app\src\main\java\com\example\yng_apparel\ui\theme\Color.kt`

```kt
package com.example.yng_apparel.ui.theme

import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)
```

## `app\src\main\java\com\example\yng_apparel\ui\theme\Theme.kt`

```kt
package com.example.yng_apparel.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun YNG_ApparelTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
```

## `app\src\main\java\com\example\yng_apparel\ui\theme\Type.kt`

```kt
package com.example.yng_apparel.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Set of Material typography styles to start with
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
    /* Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */
)
```

## `app\src\main\java\com\example\yng_apparel\ui\view\SnapScrollView.java`

```java
package com.example.yng_apparel.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ScrollView;

/**
 * ScrollView dengan "snap" antara halaman 1 (hero) dan halaman 2:
 * geser sedikit saja dari hero -> langsung meluncur ke halaman 2 (dan sebaliknya).
 * Di bawah halaman 2 scroll tetap bebas.
 */
public class SnapScrollView extends ScrollView {
    private static final long IDLE_DELAY_MS = 90;

    private int snapOffset = 0;
    private int touchStartY = 0;
    private boolean touching = false;
    private final Runnable settleRunnable = this::settle;

    public SnapScrollView(Context context) {
        super(context);
    }

    public SnapScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public SnapScrollView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    /** Posisi scroll (px) tempat halaman 2 berada. */
    public void setSnapOffset(int px) {
        snapOffset = px;
    }

    public void scrollToSecondPage() {
        smoothScrollTo(0, snapOffset);
    }

    @Override
    public boolean onTouchEvent(MotionEvent ev) {
        switch (ev.getActionMasked()) {
            case MotionEvent.ACTION_DOWN:
                touching = true;
                touchStartY = getScrollY();
                removeCallbacks(settleRunnable);
                break;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                touching = false;
                postDelayed(settleRunnable, IDLE_DELAY_MS);
                break;
            default:
                break;
        }
        return super.onTouchEvent(ev);
    }

    @Override
    protected void onScrollChanged(int l, int t, int oldl, int oldt) {
        super.onScrollChanged(l, t, oldl, oldt);
        removeCallbacks(settleRunnable);
        if (!touching) postDelayed(settleRunnable, IDLE_DELAY_MS);
    }

    // Dipanggil saat scroll sudah diam: kalau berhenti di antara dua halaman, pilih salah satu.
    private void settle() {
        int y = getScrollY();
        if (touching || snapOffset <= 0 || y <= 0 || y >= snapOffset) return;

        int target;
        if (y > touchStartY) target = snapOffset;
        else if (y < touchStartY) target = 0;
        else target = y > snapOffset / 2 ? snapOffset : 0;

        smoothScrollTo(0, target);
    }
}

```

## `app\src\main\java\com\example\yng_apparel\util\PriceFormatter.java`

```java
package com.example.yng_apparel.util;

import java.util.Locale;

public final class PriceFormatter {
    private PriceFormatter() {}

    /** 189000 -> "Rp189.000" */
    public static String format(int amount) {
        return "Rp" + String.format(Locale.US, "%,d", amount).replace(',', '.');
    }
}

```

## `app\src\main\java\com\example\yng_apparel\util\ProductSearch.java`

```java
package com.example.yng_apparel.util;

import com.example.yng_apparel.data.CategoryRepository;
import com.example.yng_apparel.data.ProductRepository;
import com.example.yng_apparel.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProductSearch {
    private ProductSearch() {}

    /** Semua kata yang diketik harus cocok dengan nama produk atau nama kategorinya. */
    public static List<Product> search(String query) {
        List<Product> results = new ArrayList<>();
        String trimmed = query.trim();
        if (trimmed.isEmpty()) return results;

        String[] tokens = trimmed.toLowerCase(Locale.ROOT).split("\\s+");
        for (Product product : ProductRepository.getAll()) {
            String label = CategoryRepository.getById(product.getCategoryId()).getLabel();
            String haystack = (product.getName() + " " + label).toLowerCase(Locale.ROOT);

            boolean matchesAll = true;
            for (String token : tokens) {
                if (!haystack.contains(token)) {
                    matchesAll = false;
                    break;
                }
            }
            if (matchesAll) results.add(product);
        }
        return results;
    }
}

```

## `app\src\main\java\com\example\yng_apparel\util\StatusBarUtil.java`

```java
package com.example.yng_apparel.util;

import android.app.Activity;
import android.view.Window;

import androidx.core.view.WindowCompat;

public final class StatusBarUtil {
    private StatusBarUtil() {}

    /** darkIcons = true untuk latar terang (ikon gelap), false untuk latar gelap (ikon terang). */
    public static void setDarkIcons(Activity activity, boolean darkIcons) {
        Window window = activity.getWindow();
        WindowCompat.getInsetsController(window, window.getDecorView())
                .setAppearanceLightStatusBars(darkIcons);
    }
}

```

## `app\src\main\java\com\example\yng_apparel\util\WindowInsetsUtil.java`

```java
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

```

## `app\src\main\keepRules\rules.keep`

```keep
# Add project specific R8 rules here.
# AGP will combine all keep rule files in src/main/keepRules to pass to R8
#
# For more details, see
#   https://d.android.com/r/tools/r8/keep-rules

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}
```

## `app\src\main\res\color\nav_item_color.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
    <item android:color="@color/accent" android:state_checked="true" />
    <item android:color="@color/muted" />
</selector>

```

## `app\src\main\res\drawable\bg_bottom_nav.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Garis tipis hanya di sisi atas navbar. -->
<layer-list xmlns:android="http://schemas.android.com/apk/res/android">
    <item
        android:bottom="-2dp"
        android:left="-2dp"
        android:right="-2dp">
        <shape android:shape="rectangle">
            <solid android:color="@color/white" />
            <stroke android:width="1dp" android:color="@color/border" />
        </shape>
    </item>
</layer-list>

```

## `app\src\main\res\drawable\bg_logo_box.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="rectangle">
    <solid android:color="@color/black" />
    <stroke android:width="3dp" android:color="@color/white" />
</shape>

```

## `app\src\main\res\drawable\bg_search_box.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="rectangle">
    <solid android:color="@color/white" />
    <stroke android:width="2dp" android:color="@color/accent" />
    <corners android:radius="12dp" />
</shape>

```

## `app\src\main\res\drawable\bg_search_button.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="rectangle">
    <solid android:color="@color/accent" />
    <corners android:radius="12dp" />
</shape>

```

## `app\src\main\res\drawable\bg_section_header.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Garis hanya di atas dan bawah: garis kiri/kanan sengaja didorong keluar layar. -->
<layer-list xmlns:android="http://schemas.android.com/apk/res/android">
    <item android:left="-2dp" android:right="-2dp">
        <shape android:shape="rectangle">
            <solid android:color="@color/white" />
            <stroke android:width="1dp" android:color="@color/ink" />
        </shape>
    </item>
</layer-list>

```

## `app\src\main\res\drawable\heart.xml`

```xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="512dp"
    android:height="512dp"
    android:viewportWidth="512"
    android:viewportHeight="512">
  <path
      android:pathData="M241.3,81.42c4.71,4.38 9.23,8.96 13.7,13.58c2.84,-1.29 4.82,-2.6 6.96,-4.87c0.55,-0.57 1.09,-1.14 1.66,-1.73c0.58,-0.6 1.16,-1.21 1.76,-1.84c27.71,-28.31 64.32,-43.89 103.9,-44.57c20.83,0.06 41.84,4.1 60.72,13.01c0.67,0.31 1.34,0.63 2.03,0.95C452.02,65.52 469.53,79.37 483,97c0.67,0.85 1.33,1.7 2.02,2.58c23.35,30.76 31.28,69.69 26.3,107.69c-0.82,4.99 -1.96,9.86 -3.32,14.73c-0.11,0.39 -0.11,0.39 -0.65,2.35C504.16,235.54 499.56,245.8 494,256c-0.57,1.06 -1.13,2.12 -1.71,3.21C485.72,270.99 477.16,281.15 468,291c-1.05,1.15 -2.1,2.31 -3.15,3.46c-7.18,7.86 -14.66,15.25 -22.5,22.45c-2.67,2.44 -5.25,4.95 -7.79,7.53c-2.91,2.95 -5.95,5.68 -9.1,8.38c-3.38,2.99 -6.67,6.09 -9.96,9.18c-4.48,4.2 -8.97,8.37 -13.62,12.37c-2.27,1.97 -4.48,3.99 -6.69,6.01c-3.44,3.11 -6.95,6.08 -10.56,9c-4.02,3.24 -7.85,6.61 -11.63,10.12c-4.53,4.21 -9.21,8.18 -14.03,12.07c-3.48,2.85 -6.89,5.79 -10.28,8.74c-0.64,0.55 -1.27,1.1 -1.92,1.67c-1.29,1.12 -2.57,2.24 -3.86,3.36c-7.95,6.91 -15.95,13.74 -24.13,20.38c-3.12,2.56 -6.2,5.17 -9.28,7.78c-4.76,4.04 -9.56,8.04 -14.41,11.98c-2.43,1.98 -4.84,3.97 -7.24,5.98c-0.74,0.62 -1.48,1.23 -2.24,1.86c-1.44,1.21 -2.89,2.42 -4.33,3.63c-8.7,7.22 -16.43,13.51 -28.15,13.05c-8.9,-1.18 -15.41,-6.97 -21.79,-12.87c-4.28,-3.9 -8.84,-7.48 -13.34,-11.13c-6.69,-5.42 -13.28,-10.94 -19.81,-16.56c-3.52,-3.03 -7.08,-6.01 -10.69,-8.94c-4.84,-3.93 -9.58,-7.98 -14.3,-12.05c-3.61,-3.1 -7.25,-6.14 -10.95,-9.14c-4.38,-3.55 -8.56,-7.27 -12.73,-11.07c-2.57,-2.29 -5.21,-4.46 -7.89,-6.61c-5.15,-4.17 -10,-8.57 -14.85,-13.07c-2.89,-2.66 -5.82,-5.25 -8.79,-7.82c-3.22,-2.81 -6.38,-5.69 -9.56,-8.56c-2.09,-1.87 -4.19,-3.72 -6.3,-5.55c-4.92,-4.29 -9.71,-8.71 -14.5,-13.13c-1.66,-1.53 -3.32,-3.04 -4.97,-4.56c-5.67,-5.19 -11.21,-10.45 -16.61,-15.92c-2.61,-2.57 -5.37,-4.95 -8.15,-7.34c-5.08,-4.48 -9.63,-9.41 -14.04,-14.55c-1.26,-1.45 -2.56,-2.87 -3.88,-4.26c-10.87,-11.56 -19.57,-24.57 -26.13,-38.99c-0.81,-1.79 -1.65,-3.56 -2.49,-5.33C2.91,224.13 -0.42,204.47 -0.31,184.31c0,-0.75 0,-1.51 0.01,-2.28C-0.25,171.11 -0.05,160.56 3,150c0.23,-0.81 0.46,-1.62 0.7,-2.46C9.94,126.25 19.52,107.88 34,91c0.68,-0.81 1.37,-1.61 2.07,-2.45C40.38,83.57 44.85,79.11 50,75c1.02,-0.82 2.05,-1.64 3.1,-2.49C68.31,60.66 85.41,52.08 104,47c1.14,-0.31 2.28,-0.63 3.46,-0.95c48.23,-11.68 97.49,2.33 133.84,35.37ZM80,111c-0.8,0.66 -1.6,1.31 -2.43,1.99C62.45,125.87 52.78,142.8 48,162c-0.22,0.83 -0.45,1.66 -0.68,2.51C41.56,189.64 48.58,216.09 61,238c4.28,6.66 9.25,12.62 14.63,18.42c1.92,2.1 3.79,4.22 5.65,6.38c3.72,4.26 7.65,8.28 11.66,12.26c0.66,0.67 1.33,1.34 2.01,2.03c3.95,3.94 8,7.69 12.24,11.32c1.85,1.63 3.58,3.33 5.31,5.09c2.9,2.95 5.94,5.66 9.08,8.36c2.52,2.22 4.97,4.51 7.42,6.81c5.56,5.22 11.2,10.19 17.16,14.96c3.4,2.83 6.62,5.83 9.84,8.87c4.96,4.67 10.04,9.07 15.36,13.32c2.8,2.31 5.47,4.72 8.14,7.18c4.37,4.02 8.87,7.79 13.48,11.52c3.57,2.93 7.04,5.95 10.52,8.98c5.16,4.5 10.38,8.89 15.69,13.19c3.31,2.72 6.56,5.51 9.81,8.31c5.13,4.42 10.32,8.77 15.6,13.02c2.17,1.79 4.22,3.68 6.28,5.61C254,416 254,416 256.25,416.02c4.04,-1.5 6.72,-4.14 9.88,-7.02c1.34,-1.2 2.68,-2.39 4.03,-3.59c0.65,-0.58 1.31,-1.17 1.98,-1.77c2.45,-2.16 4.95,-4.22 7.49,-6.26c5.64,-4.58 11.18,-9.27 16.71,-13.97c2.72,-2.31 5.44,-4.61 8.16,-6.91c1.08,-0.92 2.17,-1.84 3.25,-2.75c2.16,-1.83 4.31,-3.65 6.46,-5.46C322.18,361.56 330.1,354.8 338,348c0.31,-0.27 0.31,-0.27 1.9,-1.63c6.35,-5.47 12.68,-10.95 18.85,-16.62c3.57,-3.28 7.22,-6.4 11,-9.44c3.77,-3.04 7.24,-6.18 10.61,-9.66c1.65,-1.66 3.36,-3.19 5.14,-4.71c6,-5.18 11.73,-10.65 17.5,-16.07c1.95,-1.82 3.9,-3.63 5.85,-5.43c28.24,-26.14 55.51,-54.65 57.43,-95.32c0.77,-27.18 -7.79,-50.91 -26.28,-71.12c-17.27,-17.72 -41.07,-28.88 -65.91,-29.29c-11.93,-0.07 -22.75,0.46 -34.09,4.29c-0.66,0.22 -1.31,0.44 -1.99,0.67c-17.01,5.88 -30.29,16.35 -42.77,29.07c-0.68,0.69 -1.36,1.38 -2.06,2.1c-2.82,2.88 -5.63,5.78 -8.43,8.68c-2.08,2.15 -4.17,4.28 -6.26,6.41c-0.31,0.32 -0.31,0.32 -1.87,1.97c-5.04,5.09 -10.44,8.34 -17.55,9.63c-0.83,-0.01 -1.66,-0.02 -2.51,-0.03c-0.82,0.01 -1.64,0.02 -2.49,0.03c-9.08,-1.57 -15.01,-5.62 -21.21,-12.23c-0.73,-0.74 -1.46,-1.49 -2.21,-2.26c-2.32,-2.37 -4.61,-4.77 -6.9,-7.16c-20.35,-21.22 -43.41,-40.46 -74.43,-41.12C123.29,88.33 100.36,93.8 80,111Z"
      android:fillColor="#000000"/>
</vector>

```

## `app\src\main\res\drawable\home.xml`

```xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="512dp"
    android:height="512dp"
    android:viewportWidth="512"
    android:viewportHeight="512">
  <path
      android:pathData="M255,134c3.9,1.69 7.07,4.25 10.38,6.88c0.3,0.24 0.3,0.24 1.85,1.46c5.61,4.47 11.05,9.14 16.48,13.83c3.7,3.2 7.48,6.29 11.27,9.37c3.73,3.04 7.44,6.09 11.15,9.15c1.47,1.21 2.94,2.42 4.41,3.63c0.74,0.61 1.48,1.22 2.24,1.85c3.57,2.94 7.15,5.89 10.72,8.83c1.42,1.17 2.83,2.33 4.25,3.5c0.35,0.29 0.35,0.29 2.13,1.75c2.12,1.75 4.25,3.5 6.37,5.25c0.7,0.58 1.4,1.16 2.13,1.75c1.41,1.16 2.82,2.33 4.24,3.49c3.59,2.96 7.18,5.91 10.77,8.87c6.55,5.38 13.09,10.77 19.55,16.27c4.35,3.69 8.76,7.3 13.23,10.85c5.91,4.74 11.73,9.59 17.57,14.41c2.23,1.83 4.45,3.66 6.68,5.49c7.23,5.94 14.45,11.9 21.56,18c2.28,1.94 4.52,3.7 7.02,5.37c0.38,2.75 0.38,2.75 0.39,6.34c0.01,0.65 0.02,1.31 0.02,1.99c0.02,2.21 0.01,4.43 0.01,6.64c0.01,1.58 0.02,3.17 0.03,4.75c0.02,4.31 0.02,8.62 0.02,12.93c0,3.6 0.01,7.2 0.02,10.8c0.01,8.49 0.02,16.98 0.01,25.48c-0.01,8.75 0.02,17.51 0.05,26.26c0.04,7.52 0.05,15.04 0.04,22.56c0,4.48 0.01,8.97 0.03,13.46c0.02,4.23 0.02,8.46 0,12.68c0,1.55 0,3.1 0.02,4.65C439.77,448 439.77,448 434,454c-4.8,4.18 -8.86,6.13 -15.22,6.12c-1.08,0 -2.16,0 -3.28,0c-1.18,0 -2.37,0 -3.59,-0.01c-1.25,0 -2.5,0 -3.79,0c-3.42,0 -6.85,0 -10.27,-0.01c-3.58,0 -7.16,-0.01 -10.74,-0.01c-6.78,0 -13.56,-0.01 -20.34,-0.02c-9.15,-0.01 -18.31,-0.02 -27.47,-0.02c-14.44,-0.01 -28.87,-0.03 -43.3,-0.05c0,-40.67 0,-81.33 0,-122c-26.67,0 -53.33,0 -80,0c0,40.67 0,81.33 0,122c-31.78,0.16 -31.78,0.16 -45.11,0.2c-9.2,0.02 -18.4,0.05 -27.6,0.1c-6.7,0.04 -13.4,0.07 -20.1,0.08c-3.55,0 -7.09,0.01 -10.64,0.04c-3.96,0.04 -7.93,0.04 -11.89,0.03c-0.59,0.01 -0.59,0.01 -3.54,0.05c-7.26,-0.04 -13.16,-0.81 -18.64,-5.91c-4.51,-5.07 -5.72,-9.57 -5.81,-16.23c-0.01,-0.65 -0.02,-1.31 -0.03,-1.98c-0.03,-2.18 -0.05,-4.37 -0.07,-6.55c-0.02,-1.57 -0.05,-3.14 -0.07,-4.71c-0.07,-5.15 -0.11,-10.29 -0.15,-15.44c-0.01,-0.44 -0.01,-0.44 -0.02,-2.66c-0.07,-8.28 -0.13,-16.56 -0.17,-24.84c-0.05,-10.57 -0.14,-21.14 -0.29,-31.7c-0.1,-7.45 -0.16,-14.89 -0.17,-22.33c-0.02,-4.44 -0.05,-8.88 -0.14,-13.32c-0.08,-4.19 -0.09,-8.36 -0.07,-12.55c0,-1.52 -0.02,-3.05 -0.07,-4.58c-0.32,-11.19 -0.32,-11.19 2.87,-15.4c3.52,-3.64 7.53,-6.47 11.71,-9.3c1.29,-1.01 2.57,-2.02 3.84,-3.06c1.02,-0.78 2.04,-1.57 3.1,-2.38c5.48,-4.25 10.77,-8.68 16.01,-13.21c5.27,-4.56 10.64,-8.97 16.05,-13.35c5.9,-4.8 11.77,-9.63 17.56,-14.56c4.48,-3.81 9.01,-7.52 13.61,-11.17c5.92,-4.74 11.74,-9.6 17.59,-14.42c2.88,-2.38 5.75,-4.74 8.63,-7.11c1.41,-1.16 2.82,-2.32 4.22,-3.48c3.59,-2.96 7.19,-5.91 10.78,-8.87c6.55,-5.38 13.09,-10.77 19.55,-16.26c4.33,-3.69 8.72,-7.29 13.18,-10.82c4.67,-3.75 9.29,-7.57 13.9,-11.39c3.64,-3 7.29,-5.99 10.98,-8.92Z"
      android:fillColor="#000000"/>
  <path
      android:pathData="M277.59,57.59c7.02,4.87 13.37,10.61 19.78,16.24c3.88,3.41 7.87,6.68 11.89,9.93c3.11,2.54 6.18,5.14 9.24,7.74c3.95,3.35 7.92,6.67 11.94,9.94c4.94,4.02 9.79,8.15 14.61,12.31c0.56,0.48 1.12,0.96 1.69,1.45c0.48,0.42 0.97,0.84 1.47,1.27c2.58,2.2 5.18,4.36 7.79,6.53c0.01,-0.76 0.01,-1.53 0.02,-2.31c0.06,-7.21 0.13,-14.42 0.22,-21.63c0.04,-3.71 0.08,-7.41 0.11,-11.12c0.02,-3.58 0.06,-7.16 0.11,-10.74c0.02,-1.36 0.03,-2.72 0.04,-4.08c0.01,-1.92 0.04,-3.83 0.07,-5.75c0.01,-1.09 0.02,-2.17 0.03,-3.29c0.47,-3.59 1.52,-6 3.4,-9.08c3.63,-2.42 5.36,-2.26 9.69,-2.29c0.67,-0.01 1.35,-0.01 2.04,-0.02c2.24,-0.02 4.47,-0.02 6.7,-0.03c1.55,0 3.11,-0.01 4.66,-0.02c3.26,-0.01 6.51,-0.01 9.77,-0.01c4.17,0 8.34,-0.03 12.5,-0.06c3.21,-0.02 6.42,-0.03 9.63,-0.03c1.54,0 3.07,-0.01 4.61,-0.02c2.15,-0.02 4.3,-0.02 6.45,-0.01c1.23,0 2.45,0 3.71,0c3.85,0.58 5.49,1.79 8.24,4.49c1.29,2.58 1.12,4.43 1.12,7.33c0,0.56 0,0.56 0,3.42c0,1.25 0,2.49 -0.01,3.78c0,1.31 0,2.61 0,3.96c0,3.59 0,7.18 -0.01,10.77c0,3.75 -0.01,7.5 -0.01,11.25c0,7.11 -0.01,14.21 -0.02,21.32c-0.01,8.08 -0.01,16.17 -0.02,24.26c-0.01,16.63 -0.03,33.27 -0.05,49.91c0.6,0.28 1.19,0.56 1.81,0.84c3.31,1.75 5.96,4.26 8.75,6.72c1.26,1.1 2.52,2.19 3.78,3.28c0.63,0.54 1.25,1.08 1.89,1.64c2.41,2.07 4.86,4.08 7.33,6.08c4.05,3.29 8.04,6.63 12,10c3.77,3.21 7.56,6.37 11.44,9.44c5.09,4.04 10.05,8.23 15,12.44c1.77,1.52 3.56,3.03 5.35,4.52c5.41,4.55 5.41,4.55 5.96,7.92c0.32,5.56 -0.63,8.52 -4.2,12.75c-0.69,0.78 -1.39,1.56 -2.11,2.37c-0.97,1.13 -1.93,2.27 -2.89,3.4c-2.55,2.99 -5.11,5.97 -7.68,8.93c-0.95,1.11 -1.88,2.24 -2.79,3.38c-3.25,4.08 -5.38,5.55 -10.64,6.29c-4.57,-1.14 -7.51,-2.9 -11.06,-5.94c-0.95,-0.8 -1.9,-1.6 -2.88,-2.43c-1.02,-0.88 -2.04,-1.75 -3.06,-2.63c-1.62,-1.37 -3.23,-2.74 -4.85,-4.11c-1.11,-0.93 -2.21,-1.87 -3.31,-2.8c-3.42,-2.9 -6.86,-5.76 -10.34,-8.59c-4.6,-3.75 -9.14,-7.57 -13.66,-11.41c-3.42,-2.9 -6.87,-5.76 -10.34,-8.59c-4.6,-3.75 -9.14,-7.57 -13.66,-11.41c-3.42,-2.9 -6.87,-5.76 -10.34,-8.59c-4.6,-3.75 -9.14,-7.57 -13.66,-11.41c-3.42,-2.9 -6.87,-5.76 -10.34,-8.59c-4.6,-3.75 -9.14,-7.57 -13.66,-11.41c-3.42,-2.9 -6.87,-5.76 -10.34,-8.59c-4.6,-3.75 -9.14,-7.57 -13.66,-11.41c-3.42,-2.9 -6.87,-5.76 -10.34,-8.59c-4.6,-3.75 -9.14,-7.57 -13.66,-11.41c-3.42,-2.9 -6.87,-5.76 -10.34,-8.59c-4.6,-3.75 -9.14,-7.57 -13.66,-11.41c-4.29,-3.64 -8.64,-7.21 -13,-10.75c-2.11,-1.74 -4.18,-3.49 -6.24,-5.27c-0.58,-0.5 -1.15,-1 -1.75,-1.52c-1.12,-0.97 -2.24,-1.94 -3.35,-2.92c-3.01,-2.6 -5.7,-4.4 -9.5,-5.63c-0.81,0.69 -1.62,1.38 -2.46,2.09c-5.31,4.51 -10.63,9.01 -16.04,13.41c-4.04,3.29 -8.03,6.63 -12,10c-4.85,4.12 -9.75,8.17 -14.69,12.19c-3.13,2.57 -6.22,5.19 -9.31,7.81c-4.85,4.12 -9.75,8.17 -14.69,12.19c-3.13,2.57 -6.22,5.19 -9.31,7.81c-4.85,4.12 -9.75,8.17 -14.69,12.19c-3.13,2.57 -6.22,5.19 -9.31,7.81c-4.85,4.12 -9.75,8.17 -14.69,12.19c-3.13,2.57 -6.22,5.19 -9.31,7.81c-4.85,4.12 -9.75,8.17 -14.69,12.19c-3.13,2.57 -6.22,5.19 -9.31,7.81c-4.85,4.12 -9.75,8.17 -14.69,12.19c-3.13,2.57 -6.22,5.19 -9.31,7.81c-4.85,4.12 -9.75,8.17 -14.69,12.19c-3.13,2.57 -6.22,5.19 -9.31,7.81c-4.15,3.52 -8.31,7.03 -12.5,10.5c-0.85,0.7 -1.69,1.4 -2.56,2.13c-4.31,3.31 -7.91,5.64 -13.44,5.87c-5.63,-2.12 -8.65,-5.56 -12.37,-10.06c-0.57,-0.67 -1.13,-1.34 -1.71,-2.02c-1.65,-1.96 -3.29,-3.94 -4.92,-5.92c-0.22,-0.27 -0.22,-0.27 -1.36,-1.65c-8.17,-9.94 -8.17,-9.94 -8.03,-16.99c1.18,-7.12 9.07,-11.71 14.33,-15.91c3.24,-2.59 6.4,-5.26 9.56,-7.95c4.85,-4.12 9.75,-8.17 14.69,-12.19c3.13,-2.57 6.22,-5.19 9.31,-7.81c4.85,-4.12 9.75,-8.17 14.69,-12.19c3.13,-2.57 6.22,-5.19 9.31,-7.81c4.85,-4.12 9.75,-8.17 14.69,-12.19c3.13,-2.57 6.22,-5.19 9.31,-7.81c4.85,-4.12 9.75,-8.17 14.69,-12.19c3.13,-2.57 6.22,-5.19 9.31,-7.81c4.85,-4.12 9.75,-8.17 14.69,-12.19c3.13,-2.57 6.22,-5.19 9.31,-7.81c4.85,-4.12 9.75,-8.17 14.69,-12.19c3.13,-2.57 6.22,-5.19 9.31,-7.81c4.85,-4.12 9.76,-8.18 14.7,-12.2c3.07,-2.52 6.09,-5.09 9.11,-7.67c5,-4.27 10.12,-8.34 15.31,-12.36c4.51,-3.52 8.83,-7.24 13.13,-11.02c16.91,-14.78 36.47,-24.78 57.84,-11.66Z"
      android:fillColor="#000000"/>
</vector>

```

## `app\src\main\res\drawable\ic_arrow_back.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="@color/white"
        android:pathData="M20,11H7.83l5.59,-5.59L12,4l-8,8 8,8 1.41,-1.41L7.83,13H20v-2z" />
</vector>

```

## `app\src\main\res\drawable\ic_cart.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="@color/white"
        android:pathData="M7,18c-1.1,0 -1.99,0.9 -1.99,2S5.9,22 7,22s2,-0.9 2,-2 -0.9,-2 -2,-2zM1,2v2h2l3.6,7.59 -1.35,2.45c-0.16,0.28 -0.25,0.61 -0.25,0.96 0,1.1 0.9,2 2,2h12v-2L7.42,15c-0.14,0 -0.25,-0.11 -0.25,-0.25l0.03,-0.12 0.9,-1.63h7.45c0.75,0 1.41,-0.41 1.75,-1.03l3.58,-6.49c0.08,-0.14 0.12,-0.31 0.12,-0.48 0,-0.55 -0.45,-1 -1,-1L5.21,4l-0.94,-2L1,2zM17,18c-1.1,0 -1.99,0.9 -1.99,2s0.89,2 1.99,2 2,-0.9 2,-2 -0.9,-2 -2,-2z" />
</vector>

```

## `app\src\main\res\drawable\ic_chevron_right.xml`

```xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">

    <path
        android:fillColor="@android:color/transparent"
        android:strokeColor="#777777"
        android:strokeWidth="2"
        android:strokeLineCap="round"
        android:strokeLineJoin="round"
        android:pathData="M9,18 L15,12 L9,6"/>

</vector>

```

## `app\src\main\res\drawable\ic_close.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="@color/white"
        android:pathData="M19,6.41L17.59,5 12,10.59 6.41,5 5,6.41 10.59,12 5,17.59 6.41,19 12,13.41 17.59,19 19,17.59 13.41,12z" />
</vector>

```

## `app\src\main\res\drawable\ic_delivery.xml`

```xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="32dp"
    android:height="32dp"
    android:viewportWidth="24"
    android:viewportHeight="24">

    <path
        android:fillColor="@android:color/transparent"
        android:strokeColor="#E65B36"
        android:strokeWidth="1.8"
        android:strokeLineCap="round"
        android:strokeLineJoin="round"
        android:pathData="M3,5 L16,5 L16,16 L3,16 Z M16,9 L20,9 L22,13 L22,16 L16,16 M7,19 A2,2 0,1 0,7,15 A2,2 0,1 0,7,19 M19,19 A2,2 0,1 0,19,15 A2,2 0,1 0,19,19"/>

</vector>

```

## `app\src\main\res\drawable\ic_expand_more.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="@color/white"
        android:pathData="M16.59,8.59L12,13.17 7.41,8.59 6,10l6,6 6,-6z" />
</vector>

```

## `app\src\main\res\drawable\ic_favorite_border.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="@color/white"
        android:pathData="M16.5,3c-1.74,0 -3.41,0.81 -4.5,2.09C10.91,3.81 9.24,3 7.5,3 4.42,3 2,5.42 2,8.5c0,3.78 3.4,6.86 8.55,11.54L12,21.35l1.45,-1.32C18.6,15.36 22,12.28 22,8.5 22,5.42 19.58,3 16.5,3zM12.1,18.55l-0.1,0.1 -0.1,-0.1C7.14,14.24 4,11.39 4,8.5 4,6.5 5.5,5 7.5,5c1.54,0 3.04,0.99 3.57,2.36h1.87C13.46,5.99 14.96,5 16.5,5c2,0 3.5,1.5 3.5,3.5 0,2.89 -3.14,5.74 -7.9,10.05z" />
</vector>

```

## `app\src\main\res\drawable\ic_home.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="@color/white"
        android:pathData="M10,20v-6h4v6h5v-8h3L12,3 2,12h3v8z" />
</vector>

```

## `app\src\main\res\drawable\ic_launcher_background.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="108dp"
    android:height="108dp"
    android:viewportWidth="108"
    android:viewportHeight="108">
    <path
        android:fillColor="#3DDC84"
        android:pathData="M0,0h108v108h-108z" />
    <path
        android:fillColor="#00000000"
        android:pathData="M9,0L9,108"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M19,0L19,108"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M29,0L29,108"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M39,0L39,108"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M49,0L49,108"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M59,0L59,108"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M69,0L69,108"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M79,0L79,108"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M89,0L89,108"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M99,0L99,108"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M0,9L108,9"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M0,19L108,19"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M0,29L108,29"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M0,39L108,39"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M0,49L108,49"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M0,59L108,59"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M0,69L108,69"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M0,79L108,79"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M0,89L108,89"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M0,99L108,99"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M19,29L89,29"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M19,39L89,39"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M19,49L89,49"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M19,59L89,59"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M19,69L89,69"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M19,79L89,79"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M29,19L29,89"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M39,19L39,89"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M49,19L49,89"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M59,19L59,89"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M69,19L69,89"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
    <path
        android:fillColor="#00000000"
        android:pathData="M79,19L79,89"
        android:strokeWidth="0.8"
        android:strokeColor="#33FFFFFF" />
</vector>

```

## `app\src\main\res\drawable\ic_launcher_foreground.xml`

```xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:aapt="http://schemas.android.com/aapt"
    android:width="108dp"
    android:height="108dp"
    android:viewportWidth="108"
    android:viewportHeight="108">
    <path android:pathData="M31,63.928c0,0 6.4,-11 12.1,-13.1c7.2,-2.6 26,-1.4 26,-1.4l38.1,38.1L107,108.928l-32,-1L31,63.928z">
        <aapt:attr name="android:fillColor">
            <gradient
                android:endX="85.84757"
                android:endY="92.4963"
                android:startX="42.9492"
                android:startY="49.59793"
                android:type="linear">
                <item
                    android:color="#44000000"
                    android:offset="0.0" />
                <item
                    android:color="#00000000"
                    android:offset="1.0" />
            </gradient>
        </aapt:attr>
    </path>
    <path
        android:fillColor="#FFFFFF"
        android:fillType="nonZero"
        android:pathData="M65.3,45.828l3.8,-6.6c0.2,-0.4 0.1,-0.9 -0.3,-1.1c-0.4,-0.2 -0.9,-0.1 -1.1,0.3l-3.9,6.7c-6.3,-2.8 -13.4,-2.8 -19.7,0l-3.9,-6.7c-0.2,-0.4 -0.7,-0.5 -1.1,-0.3C38.8,38.328 38.7,38.828 38.9,39.228l3.8,6.6C36.2,49.428 31.7,56.028 31,63.928h46C76.3,56.028 71.8,49.428 65.3,45.828zM43.4,57.328c-0.8,0 -1.5,-0.5 -1.8,-1.2c-0.3,-0.7 -0.1,-1.5 0.4,-2.1c0.5,-0.5 1.4,-0.7 2.1,-0.4c0.7,0.3 1.2,1 1.2,1.8C45.3,56.528 44.5,57.328 43.4,57.328L43.4,57.328zM64.6,57.328c-0.8,0 -1.5,-0.5 -1.8,-1.2s-0.1,-1.5 0.4,-2.1c0.5,-0.5 1.4,-0.7 2.1,-0.4c0.7,0.3 1.2,1 1.2,1.8C66.5,56.528 65.6,57.328 64.6,57.328L64.6,57.328z"
        android:strokeWidth="1"
        android:strokeColor="#00000000" />
</vector>
```

## `app\src\main\res\drawable\ic_menu.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="@color/white"
        android:pathData="M3,18h18v-2H3v2zM3,13h18v-2H3v2zM3,6v2h18V6H3z" />
</vector>

```

## `app\src\main\res\drawable\ic_package.xml`

```xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="32dp"
    android:height="32dp"
    android:viewportWidth="24"
    android:viewportHeight="24">

    <path
        android:fillColor="@android:color/transparent"
        android:strokeColor="#E65B36"
        android:strokeWidth="1.8"
        android:strokeLineCap="round"
        android:strokeLineJoin="round"
        android:pathData="M3,7 L12,2.5 L21,7 L21,17 L12,21.5 L3,17 Z M3,7 L12,12 L21,7 M12,12 L12,21.5 M7.5,4.75 L16.5,9.25"/>

</vector>

```

## `app\src\main\res\drawable\ic_payment.xml`

```xml

<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="32dp"
    android:height="32dp"
    android:viewportWidth="24"
    android:viewportHeight="24">

    <path
        android:fillColor="@android:color/transparent"
        android:strokeColor="#E65B36"
        android:strokeWidth="1.8"
        android:strokeLineCap="round"
        android:strokeLineJoin="round"
        android:pathData="M3,6 L21,6 L21,18 L3,18 Z M3,10 L21,10 M7,14 L11,14"/>

</vector>

```

## `app\src\main\res\drawable\ic_person.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="@color/white"
        android:pathData="M12,12c2.21,0 4,-1.79 4,-4s-1.79,-4 -4,-4 -4,1.79 -4,4 1.79,4 4,4zM12,14c-2.67,0 -8,1.34 -8,4v2h16v-2c0,-2.66 -5.33,-4 -8,-4z" />
</vector>

```

## `app\src\main\res\drawable\ic_search.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="@color/white"
        android:pathData="M15.5,14h-0.79l-0.28,-0.27C15.41,12.59 16,11.11 16,9.5 16,5.91 13.09,3 9.5,3S3,5.91 3,9.5 5.91,16 9.5,16c1.61,0 3.09,-0.59 4.23,-1.57l0.27,0.28v0.79l5,4.99L20.49,19l-4.99,-5zM9.5,14C7.01,14 5,11.99 5,9.5S7.01,5 9.5,5 14,7.01 14,9.5 11.99,14 9.5,14z" />
</vector>

```

## `app\src\main\res\drawable\ic_shirt.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="@color/white"
        android:pathData="M8.5,3L3,6l2,5l3,-1.5V21h8V9.5l3,1.5l2,-5l-5.5,-3c0,1.4 -1.6,2.5 -3.5,2.5S8.5,4.4 8.5,3z" />
</vector>

```

## `app\src\main\res\drawable\ic_shopping_bag.xml`

```xml
<!--
  ~ Copyright (C) 2026 The Android Open Source Project
  ~
  ~ Licensed under the Apache License, Version 2.0 (the "License");
  ~ you may not use this file except in compliance with the License.
  ~ You may obtain a copy of the License at
  ~
  ~      http://www.apache.org/licenses/LICENSE-2.0
  ~
  ~ Unless required by applicable law or agreed to in writing, software
  ~ distributed under the License is distributed on an "AS IS" BASIS,
  ~ WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  ~ See the License for the specific language governing permissions and
  ~ limitations under the License.
  -->
<vector xmlns:android="http://schemas.android.com/apk/res/android" android:height="24dp" android:tint="#000000" android:viewportHeight="24" android:viewportWidth="24" android:width="24dp">
      
    <path android:fillColor="@android:color/white" android:pathData="M18,6h-2c0,-2.21 -1.79,-4 -4,-4S8,3.79 8,6H6C4.9,6 4,6.9 4,8v12c0,1.1 0.9,2 2,2h12c1.1,0 2,-0.9 2,-2V8C20,6.9 19.1,6 18,6zM10,10c0,0.55 -0.45,1 -1,1s-1,-0.45 -1,-1V8h2V10zM12,4c1.1,0 2,0.9 2,2h-4C10,4.9 10.9,4 12,4zM16,10c0,0.55 -0.45,1 -1,1s-1,-0.45 -1,-1V8h2V10z"/>
    
</vector>

```

## `app\src\main\res\drawable\menu.xml`

```xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="512dp"
    android:height="512dp"
    android:viewportWidth="512"
    android:viewportHeight="512">
  <path
      android:pathData="M103.29,367.49c1.37,0 2.74,-0.01 4.11,-0.02c3.76,-0.01 7.52,-0.01 11.28,0.01c4.05,0.01 8.11,-0.01 12.17,-0.02c7.94,-0.02 15.89,-0.01 23.84,0c6.45,0.01 12.91,0.01 19.37,0c0.46,0 0.46,0 2.78,0c1.87,0 3.74,0 5.6,0c17.51,-0.01 35.02,0 52.52,0.02c15.03,0.02 30.05,0.02 45.07,0c17.44,-0.02 34.89,-0.03 52.33,-0.02c1.86,0 3.72,0 5.58,0c0.92,0.01 1.83,0.01 2.77,0.01c6.45,0 12.9,-0.01 19.35,-0.02c7.86,-0.01 15.72,0 23.58,0.02c4.02,0.01 8.03,0.01 12.04,0c3.67,-0.01 7.34,-0.01 11.01,0.02c1.96,0 3.92,-0.01 5.87,-0.02c6.43,0.05 10.61,0.1 15.44,4.53c3.63,3.82 4.31,6.88 4.5,12c-0.19,5.12 -0.87,8.18 -4.5,12c-5.74,5.26 -11.81,4.56 -19.29,4.51c-1.37,0 -2.74,0.01 -4.11,0.02c-3.76,0.01 -7.52,0.01 -11.28,-0.01c-4.05,-0.01 -8.11,0.01 -12.17,0.02c-7.94,0.02 -15.89,0.01 -23.84,0c-6.45,-0.01 -12.91,-0.01 -19.37,0c-0.92,0 -1.84,0 -2.78,0c-1.87,0 -3.74,0 -5.6,0c-17.51,0.01 -35.02,0 -52.52,-0.02c-15.03,-0.02 -30.05,-0.02 -45.07,0c-17.44,0.02 -34.89,0.03 -52.33,0.02c-1.86,0 -3.72,0 -5.58,0c-0.92,-0.01 -1.83,-0.01 -2.77,-0.01c-6.45,0 -12.9,0.01 -19.35,0.02c-7.86,0.01 -15.72,0 -23.58,-0.02c-4.02,-0.01 -8.03,-0.01 -12.04,0c-3.67,0.01 -7.34,0.01 -11.01,-0.02c-1.96,0 -3.92,0.01 -5.87,0.02c-6.43,-0.05 -10.61,-0.1 -15.44,-4.53c-3.63,-3.82 -4.31,-6.88 -4.5,-12c0.19,-5.12 0.87,-8.18 4.5,-12c5.74,-5.26 11.81,-4.56 19.29,-4.51Z"
      android:fillColor="#000000"/>
  <path
      android:pathData="M103.29,239.49c1.37,0 2.74,-0.01 4.11,-0.02c3.76,-0.01 7.52,-0.01 11.28,0.01c4.05,0.01 8.11,-0.01 12.17,-0.02c7.94,-0.02 15.89,-0.01 23.84,0c6.45,0.01 12.91,0.01 19.37,0c0.46,0 0.46,0 2.78,0c1.87,0 3.74,0 5.6,0c17.51,-0.01 35.02,0 52.52,0.02c15.03,0.02 30.05,0.02 45.07,0c17.44,-0.02 34.89,-0.03 52.33,-0.02c1.86,0 3.72,0 5.58,0c0.92,0.01 1.83,0.01 2.77,0.01c6.45,0 12.9,-0.01 19.35,-0.02c7.86,-0.01 15.72,0 23.58,0.02c4.02,0.01 8.03,0.01 12.04,0c3.67,-0.01 7.34,-0.01 11.01,0.02c1.96,0 3.92,-0.01 5.87,-0.02c6.43,0.05 10.61,0.1 15.44,4.53c3.63,3.82 4.31,6.88 4.5,12c-0.19,5.12 -0.87,8.18 -4.5,12c-5.74,5.26 -11.81,4.56 -19.29,4.51c-1.37,0 -2.74,0.01 -4.11,0.02c-3.76,0.01 -7.52,0.01 -11.28,-0.01c-4.05,-0.01 -8.11,0.01 -12.17,0.02c-7.94,0.02 -15.89,0.01 -23.84,0c-6.45,-0.01 -12.91,-0.01 -19.37,0c-0.92,0 -1.84,0 -2.78,0c-1.87,0 -3.74,0 -5.6,0c-17.51,0.01 -35.02,0 -52.52,-0.02c-15.03,-0.02 -30.05,-0.02 -45.07,0c-17.44,0.02 -34.89,0.03 -52.33,0.02c-1.86,0 -3.72,0 -5.58,0c-0.92,-0.01 -1.83,-0.01 -2.77,-0.01c-6.45,0 -12.9,0.01 -19.35,0.02c-7.86,0.01 -15.72,0 -23.58,-0.02c-4.02,-0.01 -8.03,-0.01 -12.04,0c-3.67,0.01 -7.34,0.01 -11.01,-0.02c-1.96,0 -3.92,0.01 -5.87,0.02c-6.43,-0.05 -10.61,-0.1 -15.44,-4.53c-3.63,-3.82 -4.31,-6.88 -4.5,-12c0.19,-5.12 0.87,-8.18 4.5,-12c5.74,-5.26 11.81,-4.56 19.29,-4.51Z"
      android:fillColor="#000000"/>
  <path
      android:pathData="M103.29,111.49c1.37,0 2.74,-0.01 4.11,-0.02c3.76,-0.01 7.52,-0.01 11.28,0.01c4.05,0.01 8.11,-0.01 12.17,-0.02c7.94,-0.02 15.89,-0.01 23.84,0c6.45,0.01 12.91,0.01 19.37,0c0.46,0 0.46,0 2.78,0c1.87,0 3.74,0 5.6,0c17.51,-0.01 35.02,0 52.52,0.02c15.03,0.02 30.05,0.02 45.07,0c17.44,-0.02 34.89,-0.03 52.33,-0.02c1.86,0 3.72,0 5.58,0c0.92,0.01 1.83,0.01 2.77,0.01c6.45,0 12.9,-0.01 19.35,-0.02c7.86,-0.01 15.72,0 23.58,0.02c4.02,0.01 8.03,0.01 12.04,0c3.67,-0.01 7.34,-0.01 11.01,0.02c1.96,0 3.92,-0.01 5.87,-0.02c6.43,0.05 10.61,0.1 15.44,4.53c3.63,3.82 4.31,6.88 4.5,12c-0.19,5.12 -0.87,8.18 -4.5,12c-5.74,5.26 -11.81,4.56 -19.29,4.51c-1.37,0 -2.74,0.01 -4.11,0.02c-3.76,0.01 -7.52,0.01 -11.28,-0.01c-4.05,-0.01 -8.11,0.01 -12.17,0.02c-7.94,0.02 -15.89,0.01 -23.84,0c-6.45,-0.01 -12.91,-0.01 -19.37,0c-0.92,0 -1.84,0 -2.78,0c-1.87,0 -3.74,0 -5.6,0c-17.51,0.01 -35.02,0 -52.52,-0.02c-15.03,-0.02 -30.05,-0.02 -45.07,0c-17.44,0.02 -34.89,0.03 -52.33,0.02c-1.86,0 -3.72,0 -5.58,0c-0.92,-0.01 -1.83,-0.01 -2.77,-0.01c-6.45,0 -12.9,0.01 -19.35,0.02c-7.86,0.01 -15.72,0 -23.58,-0.02c-4.02,-0.01 -8.03,-0.01 -12.04,0c-3.67,0.01 -7.34,0.01 -11.01,-0.02c-1.96,0 -3.92,0.01 -5.87,0.02c-6.43,-0.05 -10.61,-0.1 -15.44,-4.53c-3.63,-3.82 -4.31,-6.88 -4.5,-12c0.19,-5.12 0.87,-8.18 4.5,-12c5.74,-5.26 11.81,-4.56 19.29,-4.51Z"
      android:fillColor="#000000"/>
</vector>

```

## `app\src\main\res\drawable\user.xml`

```xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="512dp"
    android:height="512dp"
    android:viewportWidth="512"
    android:viewportHeight="512">
  <path
      android:pathData="M228.4,299.66c2.16,0 4.33,-0.01 6.49,-0.02c4.53,-0.01 9.05,-0.01 13.57,-0.01c5.73,0 11.45,-0.03 17.18,-0.06c4.47,-0.02 8.94,-0.03 13.41,-0.03c2.11,0 4.21,-0.01 6.32,-0.02c53.87,-0.37 101.97,21.26 140.19,58.67C437.06,369.7 446.78,382.98 455,397c0.2,0.34 0.2,0.34 1.21,2.05C467.72,418.96 474.7,440.48 479,463c0.12,0.59 0.12,0.59 0.74,3.57c1.42,7.92 1.52,15.89 1.64,23.93c0.02,1.14 0.05,2.27 0.07,3.44c0.02,6.13 -0.01,10.39 -4.45,15.06c-4.15,3.09 -7.22,3.38 -12.35,3.38c-0.73,0 -1.46,0.01 -2.22,0.01c-2.46,0.02 -4.93,0.01 -7.39,0c-1.78,0 -3.57,0.01 -5.35,0.01c-4.9,0.02 -9.8,0.01 -14.7,0.01c-5.29,-0.01 -10.57,0 -15.86,0.01c-10.36,0.02 -20.71,0.02 -31.07,0.02c-8.41,-0.01 -16.83,0 -25.24,0c-0.6,0 -0.6,0 -3.63,0c-2.43,0 -4.86,0.01 -7.29,0.01c-22.81,0.01 -45.61,0.01 -68.42,-0.01c-20.88,-0.01 -41.75,0.01 -62.63,0.03c-21.42,0.03 -42.84,0.04 -64.27,0.03c-12.03,-0.01 -24.06,0 -36.09,0.01c-10.25,0.02 -20.49,0.02 -30.73,0c-5.23,-0.01 -10.46,-0.01 -15.69,0.01c-4.78,0.01 -9.56,0.01 -14.35,-0.01c-1.73,-0.01 -3.46,0 -5.19,0.01c-2.36,0.01 -4.71,0 -7.06,-0.02c-0.65,0 -0.65,0 -3.96,0c-5.09,-0.72 -8.26,-2.86 -11.36,-6.92c-1.26,-2.83 -1.55,-4.78 -1.58,-7.88c-0.02,-1.02 -0.03,-2.05 -0.04,-3.11c0.01,-1.1 0.02,-2.21 0.03,-3.34c0.01,-1.15 0.02,-2.31 0.03,-3.49C31.13,460.04 38.52,432.72 51,408c0.36,-0.73 0.73,-1.45 1.1,-2.2c8.71,-17.15 20.03,-32.64 33.49,-46.36c1.38,-1.41 2.75,-2.85 4.11,-4.29c36.35,-37.68 87.14,-55.45 138.7,-55.49ZM197.25,332.63c-0.92,0.17 -1.83,0.34 -2.78,0.52c-42.9,8.56 -80.51,34.42 -104.96,70.49C74.79,425.95 62,454.74 62,482c129.33,0 258.67,0 388,0c-3.5,-24.52 -3.5,-24.52 -5.69,-31.69c-0.25,-0.86 -0.51,-1.71 -0.77,-2.6c-8.15,-26.4 -22.6,-48.85 -41.54,-68.71c-0.74,-0.79 -1.48,-1.58 -2.24,-2.4c-22.24,-23.18 -53.69,-38.13 -85.01,-43.97c-0.83,-0.16 -1.65,-0.32 -2.5,-0.48c-17.16,-2.91 -34.75,-2.31 -52.09,-2.28c-3.46,0.01 -6.93,0 -10.39,0c-37.62,-0.06 -37.62,-0.06 -52.52,2.76Z"
      android:fillColor="#000000"/>
  <path
      android:pathData="M289,3c0.8,0.22 1.6,0.44 2.42,0.67C314.58,10.27 333.51,21.5 351,38c0.74,0.67 1.47,1.35 2.23,2.04C370.86,56.73 381.61,78.86 388,102c0.1,0.34 0.1,0.34 0.58,2.06c5.13,19.22 4.81,44.84 -0.58,63.94c-0.22,0.8 -0.44,1.6 -0.67,2.42C380.73,193.58 369.5,212.51 353,230c-0.67,0.74 -1.35,1.47 -2.04,2.23C334.27,249.86 312.14,260.61 289,267c-0.34,0.1 -0.34,0.1 -2.06,0.58c-19.22,5.13 -44.84,4.81 -63.94,-0.58c-0.8,-0.22 -1.6,-0.44 -2.42,-0.67C197.42,259.73 178.49,248.5 161,232c-0.74,-0.67 -1.47,-1.35 -2.23,-2.04C141.14,213.27 130.39,191.14 124,168c-0.19,-0.68 -0.38,-1.36 -0.58,-2.06c-5.13,-19.22 -4.81,-44.84 0.58,-63.94c0.11,-0.4 0.11,-0.4 0.67,-2.42C131.27,76.42 142.5,57.49 159,40c0.67,-0.74 1.35,-1.47 2.04,-2.23C177.73,20.14 199.86,9.39 223,3c0.34,-0.1 0.34,-0.1 2.06,-0.58C244.28,-2.71 269.9,-2.39 289,3ZM179,64c-20.41,21.89 -28.13,48.91 -27.38,78.27c0.66,14.75 4.75,27.61 11.38,40.73c0.53,1.06 1.07,2.12 1.62,3.21c13.3,24.34 37.07,42.26 63.51,50.1c28.53,6.88 56.28,3.06 81.87,-11.31c4.28,-2.65 8.17,-5.74 12,-9c0.86,-0.71 1.71,-1.42 2.6,-2.14c18.96,-16.27 32.54,-39.87 35.4,-64.86c2.25,-29.5 -3.5,-57.1 -23,-80c-0.71,-0.86 -1.42,-1.71 -2.14,-2.6c-18.45,-21.5 -44.26,-33.65 -72.3,-36.27C230.22,28.71 201.56,41.14 179,64Z"
      android:fillColor="#000000"/>
</vector>

```

## `app\src\main\res\layout\activity_main.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/white"
    android:orientation="vertical">

    <FrameLayout
        android:id="@+id/fragment_container"
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:layout_weight="1" />

    <com.google.android.material.bottomnavigation.BottomNavigationView
        android:id="@+id/bottom_nav"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:background="@drawable/bg_bottom_nav"
        android:elevation="0dp"
        app:itemIconTint="@color/nav_item_color"
        app:itemTextColor="@color/nav_item_color"
        app:labelVisibilityMode="labeled"
        app:menu="@menu/bottom_nav" />

</LinearLayout>

```

## `app\src\main\res\layout\fragment_account.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:background="@color/white">

    <!-- TOP BAR -->
    <include
        android:id="@+id/top_bar"
        layout="@layout/layout_top_bar" />

    <!-- ACCOUNT CONTENT -->
    <ScrollView
        android:id="@+id/account_scroll"
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:layout_weight="1"
        android:fillViewport="true"
        android:clipToPadding="false"
        android:paddingBottom="24dp"
        android:scrollbars="none">

        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="vertical">

            <!-- PROFILE HEADER -->
            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:orientation="vertical"
                android:padding="24dp"
                android:background="#111111">

                <TextView
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:text="MY ACCOUNT"
                    android:textColor="#FFFFFF"
                    android:textSize="22sp"
                    android:textStyle="bold"
                    android:letterSpacing="0.05"
                    android:layout_marginBottom="25dp"/>

                <LinearLayout
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:gravity="center_vertical"
                    android:orientation="horizontal">

                    <com.google.android.material.card.MaterialCardView
                        android:layout_width="80dp"
                        android:layout_height="80dp"
                        app:cardBackgroundColor="#FFFFFF"
                        app:cardCornerRadius="40dp"
                        app:cardElevation="0dp">

                        <ImageView
                            android:id="@+id/avatar_image"
                            android:layout_width="match_parent"
                            android:layout_height="match_parent"
                            android:padding="16dp"
                            android:src="@drawable/ic_person"
                            android:scaleType="centerInside"
                            app:tint="#777777"/>

                    </com.google.android.material.card.MaterialCardView>

                    <LinearLayout
                        android:layout_width="0dp"
                        android:layout_height="wrap_content"
                        android:layout_weight="1"
                        android:orientation="vertical"
                        android:paddingStart="16dp">

                        <TextView
                            android:id="@+id/account_name"
                            android:layout_width="match_parent"
                            android:layout_height="wrap_content"
                            android:text="@string/account_name"
                            android:textColor="#FFFFFF"
                            android:textSize="21sp"
                            android:textStyle="bold"/>

                        <TextView
                            android:id="@+id/account_email"
                            android:layout_width="match_parent"
                            android:layout_height="wrap_content"
                            android:text="email@example.com"
                            android:textColor="#BBBBBB"
                            android:textSize="13sp"
                            android:layout_marginTop="5dp"/>

                        <TextView
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:text="YNG MEMBER"
                            android:textColor="#F4A261"
                            android:textSize="10sp"
                            android:textStyle="bold"
                            android:layout_marginTop="8dp"/>

                    </LinearLayout>

                    <ImageView
                        android:layout_width="24dp"
                        android:layout_height="24dp"
                        android:src="@drawable/ic_chevron_right"
                        app:tint="#FFFFFF"/>

                </LinearLayout>

            </LinearLayout>

            <!-- MY SHOPPING -->
            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:orientation="vertical"
                android:padding="20dp">

                <TextView
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:text="MY SHOPPING"
                    android:textColor="#171717"
                    android:textStyle="bold"
                    android:textSize="18sp"
                    android:layout_marginBottom="20dp"/>

                <LinearLayout
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:orientation="horizontal"
                    android:weightSum="3">

                    <!-- TO PAY -->
                    <LinearLayout
                        android:id="@+id/menu_to_pay"
                        android:layout_width="0dp"
                        android:layout_height="wrap_content"
                        android:layout_weight="1"
                        android:gravity="center"
                        android:orientation="vertical"
                        android:padding="8dp">

                        <ImageView
                            android:layout_width="32dp"
                            android:layout_height="32dp"
                            android:src="@drawable/ic_payment"
                            app:tint="#E65B36"/>

                        <TextView
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:text="To Pay"
                            android:textColor="#333333"
                            android:textSize="12sp"
                            android:layout_marginTop="8dp"/>

                    </LinearLayout>

                    <!-- TO SHIP -->
                    <LinearLayout
                        android:id="@+id/menu_to_ship"
                        android:layout_width="0dp"
                        android:layout_height="wrap_content"
                        android:layout_weight="1"
                        android:gravity="center"
                        android:orientation="vertical"
                        android:padding="8dp">

                        <ImageView
                            android:layout_width="32dp"
                            android:layout_height="32dp"
                            android:src="@drawable/ic_package"
                            app:tint="#E65B36"/>

                        <TextView
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:text="To Ship"
                            android:textColor="#333333"
                            android:textSize="12sp"
                            android:layout_marginTop="8dp"/>

                    </LinearLayout>

                    <!-- TO RECEIVE -->
                    <LinearLayout
                        android:id="@+id/menu_to_receive"
                        android:layout_width="0dp"
                        android:layout_height="wrap_content"
                        android:layout_weight="1"
                        android:gravity="center"
                        android:orientation="vertical"
                        android:padding="8dp">

                        <ImageView
                            android:layout_width="32dp"
                            android:layout_height="32dp"
                            android:src="@drawable/ic_delivery"
                            app:tint="#E65B36"/>

                        <TextView
                            android:layout_width="wrap_content"
                            android:layout_height="wrap_content"
                            android:text="To Receive"
                            android:textColor="#333333"
                            android:textSize="12sp"
                            android:layout_marginTop="8dp"/>

                    </LinearLayout>

                </LinearLayout>

            </LinearLayout>

            <View
                android:layout_width="match_parent"
                android:layout_height="1dp"
                android:background="#EEEEEE"/>

            <!-- ACCOUNT SETTINGS -->
            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:orientation="vertical"
                android:padding="20dp">

                <TextView
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:text="ACCOUNT SETTINGS"
                    android:textColor="#171717"
                    android:textSize="18sp"
                    android:textStyle="bold"
                    android:layout_marginBottom="12dp"/>

                <TextView
                    android:id="@+id/menu_personal_info"
                    style="@style/AccountMenuItem"
                    android:text="Personal Information"/>

                <TextView
                    android:id="@+id/menu_addresses"
                    style="@style/AccountMenuItem"
                    android:text="My Addresses"/>

                <TextView
                    android:id="@+id/menu_wishlist"
                    style="@style/AccountMenuItem"
                    android:text="My Wishlist"/>

                <TextView
                    android:id="@+id/menu_payment"
                    style="@style/AccountMenuItem"
                    android:text="Payment Methods"/>

                <TextView
                    android:id="@+id/menu_help"
                    style="@style/AccountMenuItem"
                    android:text="Help Center"/>

            </LinearLayout>

            <!-- LOG OUT -->
            <TextView
                android:id="@+id/btn_logout"
                android:layout_width="match_parent"
                android:layout_height="60dp"
                android:gravity="center_vertical"
                android:paddingHorizontal="24dp"
                android:text="LOG OUT"
                android:textColor="#D94A35"
                android:textStyle="bold"
                android:textSize="14sp"/>

        </LinearLayout>

    </ScrollView>

</LinearLayout>

```

## `app\src\main\res\layout\fragment_cart.xml`

```xml
```

## `app\src\main\res\layout\fragment_categories.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:orientation="vertical"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

</LinearLayout>
```

## `app\src\main\res\layout\fragment_home.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/white">

    <!-- MAIN SCROLL VIEW -->
    <com.example.yng_apparel.ui.view.SnapScrollView
        android:id="@+id/scroll_view"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:overScrollMode="never"
        android:scrollbars="none">

        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="vertical">

            <!-- EXISTING TOP BAR -->
            <include
                android:id="@+id/top_bar"
                layout="@layout/layout_top_bar" />

            <!-- 1. HERO -->
            <androidx.constraintlayout.widget.ConstraintLayout
                android:id="@+id/hero"
                android:layout_width="match_parent"
                android:layout_height="match_parent"
                android:background="@color/black">

                <ImageView
                    android:id="@+id/hero_image"
                    android:layout_width="0dp"
                    android:layout_height="0dp"
                    android:importantForAccessibility="no"
                    android:scaleType="centerCrop"
                    android:visibility="gone"
                    app:layout_constraintBottom_toBottomOf="parent"
                    app:layout_constraintEnd_toEndOf="parent"
                    app:layout_constraintStart_toStartOf="parent"
                    app:layout_constraintTop_toTopOf="parent" />

                <TextView
                    android:id="@+id/logo"
                    android:layout_width="0dp"
                    android:layout_height="wrap_content"
                    android:background="@drawable/bg_logo_box"
                    android:gravity="center"
                    android:letterSpacing="-0.035"
                    android:maxLines="1"
                    android:paddingStart="14dp"
                    android:paddingTop="10dp"
                    android:paddingEnd="14dp"
                    android:paddingBottom="10dp"
                    android:text="@string/logo_text"
                    android:textColor="@color/white"
                    android:textSize="44sp"
                    android:textStyle="bold"
                    app:autoSizeMaxTextSize="44sp"
                    app:autoSizeMinTextSize="12sp"
                    app:autoSizeStepGranularity="1sp"
                    app:autoSizeTextType="uniform"
                    app:layout_constraintBottom_toBottomOf="parent"
                    app:layout_constraintEnd_toEndOf="parent"
                    app:layout_constraintStart_toStartOf="parent"
                    app:layout_constraintTop_toTopOf="parent"
                    app:layout_constraintWidth_percent="0.86" />

                <ImageButton
                    android:id="@+id/scroll_hint"
                    android:layout_width="48dp"
                    android:layout_height="48dp"
                    android:layout_marginBottom="18dp"
                    android:background="?attr/selectableItemBackgroundBorderless"
                    android:contentDescription="@string/cd_scroll_hint"
                    android:src="@drawable/ic_expand_more"
                    app:layout_constraintBottom_toBottomOf="parent"
                    app:layout_constraintEnd_toEndOf="parent"
                    app:layout_constraintStart_toStartOf="parent"
                    app:tint="@color/white" />

            </androidx.constraintlayout.widget.ConstraintLayout>

            <!-- 2. KATEGORI + KOLEKSI -->
            <LinearLayout
                android:id="@+id/section"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:background="@color/white"
                android:orientation="vertical">

                <TextView
                    style="@style/Widget.Yng.SectionHeader"
                    android:text="@string/category_title" />

                <androidx.recyclerview.widget.RecyclerView
                    android:id="@+id/category_row"
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:layout_marginTop="4dp"
                    android:overScrollMode="never" />

                <include
                    android:id="@+id/collection_banner"
                    layout="@layout/view_collection_banner" />

            </LinearLayout>

        </LinearLayout>
    </com.example.yng_apparel.ui.view.SnapScrollView>

    <include
        android:id="@+id/sidebar"
        layout="@layout/layout_sidebar"
        android:layout_width="120dp"
        android:layout_height="match_parent"
        android:layout_gravity="start"
        android:visibility="gone" />

</FrameLayout>

```

## `app\src\main\res\layout\fragment_products.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="horizontal"
    android:background="#FFFFFF">

    <!-- Category Sidebar -->
    <include
        layout="@layout/layout_sidebar"/>

    <!-- Product Display -->
    <LinearLayout
        android:layout_width="0dp"
        android:layout_height="match_parent"
        android:layout_weight="1"
        android:orientation="vertical"
        android:padding="12dp">

        <TextView
            android:id="@+id/txt_category_title"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="All Products"
            android:textSize="18sp"
            android:textStyle="bold"
            android:textColor="#171717"/>

        <LinearLayout
            android:id="@+id/product_list"
            android:layout_width="match_parent"
            android:layout_height="match_parent"
            android:orientation="vertical"
            android:paddingTop="12dp"/>

    </LinearLayout>

</LinearLayout>
```

## `app\src\main\res\layout\fragment_profile.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:orientation="vertical"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

</LinearLayout>
```

## `app\src\main\res\layout\fragment_search.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/white"
    android:orientation="vertical">

    <!-- paddingTop ditambah tinggi status bar di SearchFragment -->
    <LinearLayout
        android:id="@+id/search_row"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:background="@color/white"
        android:gravity="center_vertical"
        android:orientation="horizontal"
        android:paddingStart="@dimen/screen_padding"
        android:paddingEnd="@dimen/screen_padding"
        android:paddingBottom="12dp">

        <ImageButton
            android:id="@+id/back_button"
            android:layout_width="32dp"
            android:layout_height="@dimen/search_box_height"
            android:layout_marginEnd="10dp"
            android:background="?attr/selectableItemBackgroundBorderless"
            android:contentDescription="@string/cd_back"
            android:src="@drawable/ic_arrow_back"
            android:visibility="gone"
            app:tint="@color/accent" />

        <LinearLayout
            android:layout_width="0dp"
            android:layout_height="@dimen/search_box_height"
            android:layout_marginEnd="10dp"
            android:layout_weight="1"
            android:background="@drawable/bg_search_box"
            android:gravity="center_vertical"
            android:orientation="horizontal"
            android:paddingStart="12dp"
            android:paddingEnd="12dp">

            <EditText
                android:id="@+id/search_input"
                android:layout_width="0dp"
                android:layout_height="match_parent"
                android:layout_weight="1"
                android:background="@null"
                android:hint="@string/search_hint"
                android:imeOptions="actionSearch"
                android:importantForAutofill="no"
                android:inputType="text"
                android:maxLines="1"
                android:textColor="@color/ink"
                android:textColorHint="@color/placeholder"
                android:textSize="15sp" />

            <ImageButton
                android:id="@+id/clear_button"
                android:layout_width="28dp"
                android:layout_height="28dp"
                android:background="?attr/selectableItemBackgroundBorderless"
                android:contentDescription="@string/cd_clear"
                android:src="@drawable/ic_close"
                android:visibility="gone"
                app:tint="@color/placeholder" />
        </LinearLayout>

        <ImageButton
            android:id="@+id/search_button"
            android:layout_width="@dimen/search_box_height"
            android:layout_height="@dimen/search_box_height"
            android:background="@drawable/bg_search_button"
            android:contentDescription="@string/cd_search"
            android:src="@drawable/ic_search"
            app:tint="@color/white" />
    </LinearLayout>

    <TextView
        android:id="@+id/list_title"
        style="@style/Widget.Yng.SectionHeader" />

    <FrameLayout
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:layout_weight="1">

        <androidx.recyclerview.widget.RecyclerView
            android:id="@+id/product_list"
            android:layout_width="match_parent"
            android:layout_height="match_parent"
            android:clipToPadding="false"
            android:overScrollMode="never"
            android:paddingTop="@dimen/grid_gap" />

        <TextView
            android:id="@+id/empty_message"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="40dp"
            android:gravity="center"
            android:paddingStart="@dimen/screen_padding"
            android:paddingEnd="@dimen/screen_padding"
            android:textColor="@color/muted"
            android:textSize="14sp"
            android:visibility="gone" />
    </FrameLayout>
</LinearLayout>

```

## `app\src\main\res\layout\item_category_tile.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Lebar diatur di CategoryAdapter; tinggi mengikuti rasio 0.85 (lebar : tinggi). -->
<androidx.constraintlayout.widget.ConstraintLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_marginEnd="@dimen/tile_gap">

    <FrameLayout
        android:id="@+id/tile_content"
        android:layout_width="0dp"
        android:layout_height="0dp"
        android:clickable="true"
        android:focusable="true"
        android:foreground="?attr/selectableItemBackground"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintDimensionRatio="H,0.85:1"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent">

        <ImageView
            android:id="@+id/tile_image"
            android:layout_width="match_parent"
            android:layout_height="match_parent"
            android:importantForAccessibility="no"
            android:scaleType="centerCrop"
            android:visibility="gone" />

        <TextView
            android:id="@+id/tile_label"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_gravity="bottom"
            android:background="@color/overlay_dark"
            android:paddingStart="8dp"
            android:paddingTop="6dp"
            android:paddingEnd="8dp"
            android:paddingBottom="6dp"
            android:textColor="@color/white"
            android:textSize="12sp"
            android:textStyle="bold" />
    </FrameLayout>
</androidx.constraintlayout.widget.ConstraintLayout>

```

## `app\src\main\res\layout\item_product.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<com.google.android.material.card.MaterialCardView xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    app:cardBackgroundColor="@color/white"
    app:cardCornerRadius="12dp"
    app:cardElevation="0dp"
    app:strokeColor="@color/border"
    app:strokeWidth="1dp">

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical">

        <!-- kotak gambar persegi (rasio 1:1) -->
        <androidx.constraintlayout.widget.ConstraintLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content">

            <FrameLayout
                android:id="@+id/thumb"
                android:layout_width="0dp"
                android:layout_height="0dp"
                app:layout_constraintBottom_toBottomOf="parent"
                app:layout_constraintDimensionRatio="H,1:1"
                app:layout_constraintEnd_toEndOf="parent"
                app:layout_constraintStart_toStartOf="parent"
                app:layout_constraintTop_toTopOf="parent">

                <ImageView
                    android:id="@+id/thumb_image"
                    android:layout_width="match_parent"
                    android:layout_height="match_parent"
                    android:importantForAccessibility="no"
                    android:scaleType="centerCrop"
                    android:visibility="gone" />

                <ImageView
                    android:id="@+id/thumb_placeholder"
                    android:layout_width="40dp"
                    android:layout_height="40dp"
                    android:layout_gravity="center"
                    android:alpha="0.5"
                    android:importantForAccessibility="no"
                    android:src="@drawable/ic_shirt"
                    app:tint="@color/white" />
            </FrameLayout>
        </androidx.constraintlayout.widget.ConstraintLayout>

        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="vertical"
            android:padding="10dp">

            <TextView
                android:id="@+id/name"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:ellipsize="end"
                android:maxLines="2"
                android:textColor="@color/ink"
                android:textSize="14sp"
                android:textStyle="bold" />

            <TextView
                android:id="@+id/category"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="2dp"
                android:textColor="@color/muted"
                android:textSize="12sp" />

            <TextView
                android:id="@+id/price"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="4dp"
                android:textColor="@color/ink"
                android:textSize="14sp"
                android:textStyle="bold" />
        </LinearLayout>
    </LinearLayout>
</com.google.android.material.card.MaterialCardView>

```

## `app\src\main\res\layout\layout_bottom_navigation.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="65dp"
    android:orientation="horizontal"
    android:gravity="center"
    android:background="#FFFFFF"
    android:elevation="8dp">

    <!-- Home -->
    <ImageView
        android:id="@+id/btn_bottom_home"
        android:layout_width="0dp"
        android:layout_height="match_parent"
        android:layout_weight="1"
        android:padding="18dp"
        android:src="@drawable/home"
        android:tint="#000000"
        android:contentDescription="Home"
        android:clickable="true"
        android:focusable="true" />

    <!-- Search -->
    <ImageView
        android:id="@+id/btn_bottom_search"
        android:layout_width="0dp"
        android:layout_height="match_parent"
        android:layout_weight="1"
        android:padding="18dp"
        android:src="@drawable/ic_search"
        android:tint="#000000"
        android:contentDescription="Search"
        android:clickable="true"
        android:focusable="true" />

    <!-- Account -->
    <ImageView
        android:id="@+id/btn_bottom_account"
        android:layout_width="0dp"
        android:layout_height="match_parent"
        android:layout_weight="1"
        android:padding="18dp"
        android:src="@drawable/user"
        android:tint="#000000"
        android:contentDescription="Account"
        android:clickable="true"
        android:focusable="true" />

</LinearLayout>

```

## `app\src\main\res\layout\layout_category_popup.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="200dp"
    android:layout_height="wrap_content"
    android:orientation="vertical"
    android:padding="12dp"
    android:background="#FFFFFF"
    android:elevation="8dp">

    <TextView
        android:id="@+id/category_all"
        style="@style/CategoryItem"
        android:text="All Products"/>

    <TextView
        android:id="@+id/category_tshirt"
        style="@style/CategoryItem"
        android:text="T-Shirt"/>

    <TextView
        android:id="@+id/category_hoodie"
        style="@style/CategoryItem"
        android:text="Hoodie"/>

    <TextView
        android:id="@+id/category_pants"
        style="@style/CategoryItem"
        android:text="Pants"/>

</LinearLayout>
```

## `app\src\main\res\layout\layout_sidebar.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="120dp"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="12dp"
    android:background="#FFFFFF">

    <TextView
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Categories"
        android:textSize="16sp"
        android:textStyle="bold"
        android:textColor="#171717"
        android:layout_marginBottom="16dp"/>

    <TextView
        android:id="@+id/category_all"
        style="@style/CategoryItem"
        android:text="All"/>

    <TextView
        android:id="@+id/category_tshirt"
        style="@style/CategoryItem"
        android:text="T-Shirt"/>

    <TextView
        android:id="@+id/category_hoodie"
        style="@style/CategoryItem"
        android:text="Hoodie"/>

    <TextView
        android:id="@+id/category_pants"
        style="@style/CategoryItem"
        android:text="Pants"/>

</LinearLayout>

```

## `app\src\main\res\layout\layout_top_bar.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:minHeight="60dp"
    android:orientation="horizontal"
    android:gravity="center_vertical"
    android:paddingHorizontal="20dp"
    android:background="#000000"
    android:elevation="4dp">

    <ImageView
        android:id="@+id/btn_top_sidebar"
        android:layout_width="28dp"
        android:layout_height="28dp"
        android:src="@drawable/menu"
        android:tint="#FFFFFF"
        android:contentDescription="sidebar"
        android:clickable="true"
        android:focusable="true" />

    <!-- Brand Name -->
    <TextView
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_weight="1"
        android:text="YNG APPAREL"
        android:textSize="20sp"
        android:textStyle="bold"
        android:textColor="#FFFFFF"
        android:layout_marginLeft="15dp"/>

    <ImageView
        android:id="@+id/btn_top_wishlist"
        android:layout_width="28dp"
        android:layout_height="28dp"
        android:src="@drawable/heart"
        android:tint="#FFFFFF"
        android:contentDescription="Wishlist"
        android:clickable="true"
        android:focusable="true"
        android:layout_marginRight="10dp"/>

    <!-- Shopping Bag -->
    <ImageView
        android:id="@+id/btn_top_cart"
        android:layout_width="28dp"
        android:layout_height="28dp"
        android:src="@drawable/ic_shopping_bag"
        android:tint="#FFFFFF"
        android:contentDescription="Shopping Bag"
        android:layout_marginLeft="5dp"
        android:clickable="true"
        android:focusable="true" />

</LinearLayout>

```

## `app\src\main\res\layout\view_collection_banner.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="@dimen/collection_height"
    android:layout_marginTop="@dimen/tile_gap"
    android:background="@color/banner">

    <ImageView
        android:id="@+id/collection_image"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:importantForAccessibility="no"
        android:scaleType="centerCrop"
        android:visibility="gone" />

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_gravity="bottom"
        android:background="@color/overlay_light"
        android:orientation="vertical"
        android:padding="20dp">

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginBottom="2dp"
            android:alpha="0.8"
            android:text="@string/collection_small"
            android:textColor="@color/white"
            android:textSize="13sp" />

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginBottom="12dp"
            android:text="@string/collection_title"
            android:textColor="@color/white"
            android:textSize="24sp"
            android:textStyle="bold" />

        <com.google.android.material.button.MaterialButton
            style="@style/Widget.Yng.PrimaryButton"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="@string/collection_button" />
    </LinearLayout>
</FrameLayout>

```

## `app\src\main\res\menu\bottom_nav.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<menu xmlns:android="http://schemas.android.com/apk/res/android">
    <item
        android:id="@+id/nav_home"
        android:icon="@drawable/ic_home"
        android:title="@string/nav_home" />
    <item
        android:id="@+id/nav_search"
        android:icon="@drawable/ic_search"
        android:title="@string/nav_search" />
    <item
        android:id="@+id/nav_account"
        android:icon="@drawable/ic_person"
        android:title="@string/nav_account" />
</menu>

```

## `app\src\main\res\mipmap-anydpi-v26\ic_launcher.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android">
    <background android:drawable="@drawable/ic_launcher_background" />
    <foreground android:drawable="@drawable/ic_launcher_foreground" />
    <monochrome android:drawable="@drawable/ic_launcher_foreground" />
</adaptive-icon>
```

## `app\src\main\res\mipmap-anydpi-v26\ic_launcher_round.xml`

```xml
RIFFt  WEBPVP8X
      G  G  ALPH�   �c������=��M����,Jjz��6��T!c@�ӱ�}/�XŊ�	�߻$(�
Ru)�hm�o�z}�� ԡ�5��^h� w�Fi
	I`�ތ�����	�]�K��&�<g�������yx�=�<�%��D2D��G{����HBUf^��u��@xfx�y�i�ĺݹnNg��`}l<�c���x�d��?���$�*��KVP8 �  � �*H H >1�B�!!jnd ��1����\ɪl��?C[k��t'ޝ� ����2������j��Q�v�N���������L�L�������� �n��KmPX;5s����f~k��C��ܙ/;����J��j� 	�7aiC��=w���+��}���d����kI�W��w�꾜u-<zX?ݖ?  ��I���\t���x{��l��`o#��.U��?�����ܾ�8-�]k�� b�8%��r��W�������&|��SV����Dܑ���mRKv���e��B����M���D����\��������l� ?ڧ��?�Cb�z<�͞�8�Rā{m����P�
r5_�
��g�k�,��ᜑvq����t/!]|5QCegK �Wߟ���Ϗ�{��hs���{)��s��O�q/	Ű,�h`-�`�A�B���i$�N?���p&�h�J���%T�iHX������U�z^��TH�������E�u�}4j�{ﴵ}�=<�&�.�4(�IjV�r���-��]ro ����갴G�$��q���<%���$�P��"`n�l�?�4OC����.`��hEc85ǂ�1l3E�;L;|Ŏ?~�\�#a����/FX��6��o	�x��'؏q������j�u��t,o�d^~곱�|��K�TZJ.>P�~K�,�?ݎ߿R���Z�^]Jg��j�i��Gæ!��6F��<�D��aڐ!�+$_R�t2/7����U$3>q�s,��e���?�L~Ꞙ�~�n���A����`K������e���S��vZ�E���hQJ/_/�S�U�D�?7	���g���Wg5ڃ� Oo �4�W�������Ѵ#.��^um�f&A��2y�%r�� ]�a��i�������1V�ƣ�xT�Eg���0�\�L���o���o#Z�A�#�g�m�=o��RiB#���_���K*��s�/�G�����ᬟ���?����S��i�_"�x��뾏���
nĳZ�ӎ����ظqN����ua�1����@��X"��*9��X��Jty��I�P����Tn�'�I���u,U��mZ��=+y���tʑt���0@  
```

## `app\src\main\res\mipmap-hdpi\ic_launcher_round.webp`

```webp
```

## `app\src\main\res\mipmap-mdpi\ic_launcher_round.webp`

```webp
RIFF�  WEBPVP8X
      /  /  ALPH\  �k۶i��S{]�6#�m�Vf�l����u~�.7~��\c���5� "& %+�
g2���Ѵmۦ5�_���@�E'�����/��O,���9�Ƽ?��̫��(���d�"Ɋ�
V�� �^��E��E?��d��)%eSa�0%���<y0Ei�*EXv^S0E(�8E��O*�B(�LE���Cߔ��@����zf��JC��b%d�kahT�`�SVւ,�Q�p	,�>��ʠ�ϔ8�?w�qX��HW����"���G1}j������ӗm�����}�c\݁V_��U{�n>������^T���c��SkB!p�r=~��!��?�B���qx~P
֮c1��-�-+�Ɛ2�����!dwU� ���}v��Z��6��'ӬR�9-q�[� �d#�G�XT��U�d!�͌*���$����vΠX���F�P�����m���>�|�G�$��\�Yo��%��͜f9��U�n׽�$)E�d�nus
euI�[?��E����M�r+W�q�1;n����7��_��1�K�N#Cm]��m��6|��^]�4��F���r�j��5�Wu9gJVP8 b  � �*0 0 >-�B��5� b[ 'L����ߊ��)�i�Mݢ��>`?V���n���=��W�7ZO��W�G�����W�����<��"$�]�_����/��~����������2_D���[�����_���B/�dbY+�,��~�91m:�l�h_�ߑ��43�������e�,�&c���I�E֠ ��{1��UB�}X��w�as�&��4Wj�3Ps}�=�H������`ԟ1�W�� ���岵���'���,����U���w)7����Σ����EW��[�B@FT����)�0�����K�v�!%鹻r��T��Qc.~��73q�����
n�Xz\��`6_ �kT<c^סe�a3���������� ����ھ9#Ahv�Q�=�'5��_S��T���)�"�����<��x��P4���^�j�*G�����������F����|���Q�0燖�s���}f�4¹g�v���͞�{�{D&ix��'J����+Ҳ�o�!|B���6)
�@��W���p�O�x����� S��adh5���5q0���^�S��=��g9��c4�J�3��ʈ�c�~J;݂\�V��J���G��O�o�'~�B Z^v�򩓳�O�9��x<k_]��m��\�F�4��,��2���a|��5�c�dx��&�ܲ�5���A�D�wm��*��8�g�)�F��×�ܔ�� ����#'B!���&%��7C��p3S#����l� `��u��dOP<��U$��[�|���:�s�Ŭ�� [���}�%�k��壶?��f��{R�.lri�ѣ�*l��� '>)��L[�)��C�L"{�;c��O���ث�h玠(��z��� ����JE����������΢DxG���@���/?s<^%��(����TK_-���]#�"��	�V9���}�.��g��5{<�K]+�M�q\J"��C?H��{5M���t��N�0��^��W}���NWr|��vϜ�z 0+`���QӕP_�-�[Yцn�~׎�h��.8�>�Bj�u(��sAD7H  
```

## `app\src\main\res\mipmap-xhdpi\ic_launcher.webp`

```webp
RIFFd  WEBPVP8X
      _  _  ALPH0  �c[�"���qwww���\V3����V�n����2X��?B#b��D�g ����URU��@B��ݽ������n-�hDA�!1y�� B�}8.����X ;F,�lZ4 !~�\bҥ��:��q��c��hy�$�+�d++�}R�Y	��~�x7��Jp�D�#'O�zsw��¥�b=�җȎ��i9����3��AǦ���8=�R<}AL^��
=P95�+�/�`�������XM��"���mx|f��3�#m5E��Ȅ����&�7�V�'H0+����"�d'[�T��
�Z
VP8   � �*` ` >1�B�!U� �Z��OT�-����5����w�G��/��H�Y��S-�e�ٟ��h��y���]���\Wy�;��%�K�^Y���� �n���=�brM��ӵkI�ª�j���`x ��p�JB�B��v�M!�,��1�0��)$ʐ�vR�p�C2�X�o2�����rq�'d@��_j���fSv����	�iB����� t^o�)�JA|�*�c�^\����^���z;�"�  ��3_�h�~L���E��\�_�=�bf]�Ѫ�j���ǐ�T5 /�M�����ϻ�L�eԟ��$���'���F�S��2���݃�M���ѓ@g�E�O�L�㔻ݻ_����Z�YF��4�y]5��V
{~Q���m�(���z�X��XV�w�ܩY�$���^���fzLC�R宏�2偃�<.����V#�}h�%�̕Ә}�������?�m��0�E����]�AUrFH.���n7_v@� 4<�αc9Xܜ^��}o@+KF��e�f����{��b�%���.�����6G)���K
���?�G��6ؽ�2�,����bꎠ������o��#�i����1��$�<��T$]��JI�ߺoF ΧMg7�H�a��|z�.r{�IEz��G��Ϥ�uK��_�� �%�-%�1P�6K1���{{�N����+�L����Ӄ�h݂~��0��`�30s�{2�0��@������d���k���䲽����)�j��y��U@��+�YCshn#G*��wR���#�u2�����wY�m%��|��	�t���-����R��V$MP����taIǇ���O�;`9Jt�k�6������|�6wE�ԙN�����+wP2�e�1��j+��ͣQb�M]���t�|	�<���l�k%3h� �����2�[]H3���8��~S���"�������[o��zǰ[����4v�N�.2����ͺm����#-�(9h�c���=����4��>�>��ro�Dk��<E���/��-gEyC�5����.��W2�Lr���&�+"Z�$�@��2+�&���KTq�HFʴ�j��O��c����������T dC'�o�Ԓ��q���vXF��d�E�K
H2,0�K/�.Eh7	��!�.�tv�+���6vu��Hx���m���<�-�"=嵐��N�J�f�M헨B�$iK�l�=�����ظ�m�G�w��K�N��α=���p�NB�q�_؏Y���Ox��++�3��D~=��ĕl�}(C���ڎ?����Y܅U������%�P	�׊���С ق��=�L�-���~��M>h���� ]��lL�9��S�/�u�/���g�<_w�_'r�ȡ��/����{�6x�
:�0rb�s���a��Tݭ�ރ�d:M��4}H�$���1�P-�ͤ�4��dA�D�)��c�'L���\=|����B�k_�y4��Ag���$���2��շ��{�H��  
```

## `app\src\main\res\mipmap-xhdpi\ic_launcher_round.webp`

```webp
RIFF<  WEBPVP8X
      �  �  ALPH�  �#ٶj7�\�C�1333Af�1���sQ9Tn�ٹ����I����"b�/��x�3�!���  ���.��m 9�A]{���|��r� �f�1���� �RQƀ�RD��k0G�1�Z�
Ƞ=w u<N����$J��1Ϻ��_Sd��ާ��x�&e̒��^γ'D�2�R��4.5H��D�V��~M}S�f��������W�e�i���4�ք-���w�%�OM��s��%��I�i���s5�k@���)�(��^l���>A�̡��T'��W�\&
�(c�(�n�T�B0;��y�#����Ƅ�@#J���{�֣�ۡ��p����me�D�������������ga������b��]T�����g������"��@n���[ۻb����*U`s���܂D����"����҉B7�#�G��r\��c��\ǒr�1n@�!�р�RVP8 @	  / �*� � >1�B�!t�r�X�R�����Q~��s�ų{h�_��V�W�����g���/�?��<��R������v���} ?P:���� �=���C��������/�:�O�e��0xw5�"[�����}z�����).%�T�e1m�@�k0o�z��V�k�@���w��������ҭ�t�,�9�Qk˭x������}�������& �@Y����@�9L#�����R�6�i��lPE$!�z����D�<!��K���yT��F�W���S�<�Cw���^K:�㋀t��JYp>�E��t+q�V��nB��3�;k���4��\��y�Z���,����·���.�n��������Y^~\�n?��X�  ��`������K�_�_�LF���ٞ_���ޫ	Y����c��MU���UI�P��̐1�]�<k��BE
�c���J�.Z���-<��ä����5�*�$�W3�ߚ�Mȥf��F�c[Q������};������9����&�o�N������ )~�?K����K��@n�p�q��<���x����df�:��Ѱ�jN��G��_�~3c%�_� �{�G`��6�IT�q��h�~͈C -_LC��k���2���HE���ҳq81� �m�F��/�`�#UР{��5�d���{yL�oy�:���Mc���6�e�|'����]�ub�j�V<�:Z�-��pQ4%K�ʃ?Q/�(�q!��w�'���E�����{�h��pe�zwH�㶢P��	Gl�,�C�����ɾ���Og�?j��C�ޥj������7��{K׎e['�\��F�V����C�'���(lG����[S�x��xB(��w��~����9�6!6���>�ֲ2�|��-�?"��F��i<~�AmI'BW��meZ�Z��5wDU> "�u �S,�X�m>Wt�����Y}|�d��Y�QO1@��d�m���sa	�#�c^%��{�V&�)���hWSw�ɡs*�8�R_>�Q^�J�	�h��\Ƨ׵S��߃8a���D����w����T������TVd� ��˃G7����@�x�D|E�6���F�[��������~�t_��A����t��٤�Tu#A�MͭVQ���.̈́ׯ�K)���e2��X����A՞��cB��G��g$H�atSuD~���^�l_��Zpn��Ƭ�,��(�,�~�[s�]06�����Ĉ����I�N�FV�F�t��u��89�ޫN�Ԑc�mh"m���$ں9�6��F��2���k�V��iIb�k���:����h�� �~�>���@�TC�H���J����m��{E|�p�>��e���;�6����vy2�3��>A�����#zBQ�BǼ;�9V�}xz��sT}7�:�<�-��qU�/^�����ʻ����)��w���YQ8�Rԉio����<橯����A�Xth_
�*�r?@K�\1��C[ �ԛu*���\_O2֕.�e ���C*W#ƥAw��aM�Hr`,�|{��:#	i�RB������s��8>Z�6�#R~ճ&��(��7�m�+�f#���*�����wb��ECr$�'x>��ݨ�?�L٬�K�A5Cl��(��r�d��d�8*�ٳ�s�H���Q� _
W]�ys�$nrr�"��{�J�(�]Z4��<����ڗG��}���q��#�Ļ�
߭1r#��AY<�cd����>���S�Ї����`px"���6X�I�~�|/��n�6Ofz�3�.;S�*T,{��b�{����Z0C��!�&�N��W�y�xƷ�T$������r�m�Iۊ���n-?����>��g����F��E:#,����pyd�#u�.Z�+d+*�~Ëѹ�0s@5�o3�w�ΚYU0آ�ϋ�P1C-Dņ�+�]顮�B�,� �W\����c��E����Dz$K��Qu����i>����R�W�����!m�UN_��7�
F���Q!n����j�S�"��ֆz����]1�)��6%��\�b���&���|�	k�wA�m����{r8�My@�O��g��+�{Z�k"�X�qen�wB|f�WZ_��B�8�M �.�D����U�05��fT� U~�;�ʅN�<�+/�GYͰ��ȃ�
�^�����t����z,���/�Ǭ�կ�z���>l��2�78�<ǯ��PuF6e|穃��r��W:�hW�	�c	�m�T��sBl�LU���f�y/�!A��q=��7��fB��i��=;ZwIe�����KW���6�X�u����U��;�p    
```

## `app\src\main\res\mipmap-xxhdpi\ic_launcher_round.webp`

```webp
RIFF  WEBPVP8X
      �  �  ALPH#  �m۶1Hvw#���C�%���#H�_|��HmG�m-��]� ��/@0���@g0��m;&I����"Q�l۶m۶m��昕����6�]���ʌ�����񽹎�	 Nwl"H9#Iȅ�i�$e�4%��)���{R}hx�Va�@��AC���?�}��i�����qh�ƵK͝�` �r@C�SN?�]����>��g;�Ug��g\zΑ} ��`A� `x�_��-@�
�!�8���D�h�$1 ������\���ۏ�h�x�|�ʾHnU\8��&���^�7�r&�j.z�b 2��S��߽B����ߺ����"p�sg ��QD����P*Н,�p�c�!�j`�|����..�����p��NDDw[����#ZיJ|�6���q�e�u������h ���.2�������Ǟ�Į1 �b�
%0x�.1�U��P���X?�j-a��`R9�La�A���`�&����`G	nް��P	f#,���P�nfX�-[�|��+�PG�=ր���N0I6Y�P�ax�������C��1����ȣ0s8^��E�C>��a�B����M�e*ƅѾ�X�>*"�#�ӈ}����`�>�ÐU/^>(Y���{���=�m�<�hdV��/�%{��D{ռM!���j�n��.W���p�Ϛ�%ēw�!Æ��Q��A�"GLx�j��=��e��<�A�"��di�.ژ�[��z"�b:�\�>�al�"�b�u�XN9D���#[3�X�����y!R�.1��X;�?�������pء�V�� 9�O9���� ����-���������n`ވ�wlŴw���dhF�Y�TD6� 1o24'�������p�������;p4C1�	��fĤ)�IS`����'}��f=�`^�X+0,z��l"�6@L��BJ���h@�P��bY���h&M���h����m����4��Z�NX��ܴ��nj"-sG,ZԂ���V\��������fɗ�D�v��&���o�f�F���@�g�&4w��7�'�h��>_Oϙs������_ �s)��\�_���W3��?�)_���B+1~>9���Ʋ%$�@����Z�b���)W��e�Z�i�G���?Յ�&��~�[����C��z���A��C��S����n�rD��{�&���[;�.��Yb�V��{�'1?��� ���_;�
X�l�uB;j�}������U�����W;�RXn��\C[�Z�͓��T��-����_��`�iN�ˊ���{���|׭C��Z����9q\<͓�Ǣ�v�I�|�>BA��諝���k!	��P0��B81�ƕ��C6���\+z��vs@�zT�[�K��G�X}�B��ؾpV���� wFw�������ڄ�@t @��������fDg�f�+���c0�JD	VQ�"��I4��"_�A�$�6�T=2l"ItA�u��Fĺ$D�˥�	����\�Jy2�Xzu8�r�G��I	�9�UᆹӝQ��'��[?������h�F�K%�S���	(�6����2�u )����A�dI����HI���BX������.����p����"�؃r����`�
����ͮᘒ�u ��jڼj�5��%G��?�pab#���} A�`��-��4	�	,�ŷ�9���.T&A���/����r��$�l�����O��7brU1���8k���`A��"A4 ó���Y[ʡF��.T� 	����9k��ɠ�r�-	�a��9��wzthxh�ވ�U9��fҚ��7c�T�h��5K�L�����ۆ�2��*���)�m�?��??�|�N;L����Fch���+�-YU��zY��z#������=F�i�4Њ��Q����xو�,S,�K�pI�R*��PI �H��SL1���.��%����X����fBpw��SJ���� !��{J)�ei�Fuw��$AȨ ��I�HA#!A2,A�   t5 VP8 �  �? �*� � >1�B�!!ꅤ � f��f���L��#�G�+����7��.}C������>q���K��y�k��?���d=����� �����O��������������|%�����
����� �u����������K�7�/^�w�&��<��ߡ��|���������>f����|����c�K���~����������w�O��ڲύ��Y��l8����m��0��� ���s�f]��I��>�1ʩpO�Qq���v�TR����6A��ڹ�r'�~ �+l!y�lM8�m�4;&O��d�ˡ�3Sy��G*��Qa�B��:��E Y�t����XJ��)��M��'p�9@{���և�7��[�N�6y�u�|H;��Ir�'IՊcCinV�9��d�Rk����v�6��-Y	2�`&�����!m�4t�����;��7U�:T��ռ�e����N����^�o��>~�f	���l��B�Z��do��D���� ����_��N�1�ժiQuF����?X��q X�v���P��a �+x�x������W�ꦈ�=�I�PCd�xFe��f�J�vQJ4c]��7���JKӹ6s�u�ú���:x�e�Wf���Y�P0�أMg!��W��<���~��܉7~Y�� �.�o	�'��n�������~5l��<v[��l�5m7>S>ve4�)�q5pZ��[
W��>V-�}����3��ץW4�{ݎ�y���=&�x�3�W�o��o�%D���p1��'5�y������'r�SvB�ua�Yl�"�W�.U�y���U!�1T�߂V�x��K��*Йϗ�b|�m( )?�	���ݼ�zP��q�?�T�c�,�%O�_rw]�y�������v@&Yn�ka�*���_�wMf7�I
^�r���^��Ƴ������׵���\	P=n���������Mhu�pZ����P�P]�?�� ���
���>���̒=�O/��^}�4ꭔ��+APa��X���Ы�44��PU?�����ee1Z�b���4�CR�%Itc9G��Z�I�uĶ�o[1&�����z%��Ґ���<���an2�l�ϸXaz��
p�dd���;*KZ�2��7�w�'?���h�>0��N|\K�j�)Ö��q���:`�[�DC��8�+����:e�����t��<0�p����-�s���ܙ������a��a��}�"K�T;J{S�;8�cEW��-��6S\\�	T���ʶhV�J��e?����twGbW洃T�K~��U5�T�B�\ek��K�	�"%������lkM
�99{	�l��O���F�P|�XI`��8~��1�5��̂�����D_�v}RծW��]��>]��3�lW�2�͂��M��A�w6��0�(5:�!�xi-^ā��)<}�<r�nw��n�p���s����q-���OkN�N8���,���&rQ��C���yN1�Fe�CFVeHxiʇ#�Q'�^�,*<�)��e� <b�ݟ���/�ZM�;2t�����4\�;��Q|9�ݫt7�C�=��%�~Q�Cy�v�c�dGm�����y��|�����*Ō+��z1�����D��J�Ct���͛53+Ezq��e����)EE�ޫ�Y��Wc,~��wi��ܸ��5I��{�%�O����f7Y��޻Zf�P��im��[?��8Ȋ�/Ĕ�3�m ���0~lA�O��S�U)�"8�Kah�`�?�cdOkyZ
�����������Xf���s?~�V��`͊Kp&z�B��.e;9��p�W���r����BO ~�8E���:q��(�Y�&b{���v@�9}ͨߝ��U*&���:.t|�4�^�Ā��j7�)�1m��^�&6(����ʂ�qeĨ"7*O���7,
�5,�����Y�:V(�%���+��=�D�߃���o,��q�L��Ki���Ǜ�#7�3<}l;�Y%��-�ҕΉA@���=荇��N5�bcpE�:�۲{���]�Q��E���5;9.���x�3��%;'T�nW���ԉG������ ǥ���K��g�#�]*`��_�7+�Л��s
�vH�ڷPih�rwYp �Pxś�^*/v�O1�����Pg����o^��m�/5�Mݡ��>����;1��3��g;IXR��
�9�瘱��W�ʲI��?:q�|>�zJ����0z���&\6���rd@| {�H�[����4r���_��y������o���<��dj��#�/���Xpm�K��t��e�7�.1.dgG$#N�C���#�y9�@�Q'[��Ç��(�|��|h
/b�3-���D�bҀ�#�a_�4�xC�G�t�-�����a��_A(�`�x�Q��4�MQ�ݼ���^���\�+ժ��J���tX���5'ϗ���-�^ 1$.���E���̚�`�撦V�?�Ps�t[r�G�PP`z����/3É!�A�X	qcw9��#���+��"(TAġ2-���T�b؜ӄ�p��^�ɇJ���Zƍ��$�3<��Me~�eJ����� �Y6>:��u#}����d-��N��ݐם�6��A$�.0�>��T����,l�p�N�Ȍ)��h&^���N���k����l�W���'9�]d�!$���񥂶��_{�1_�v���t�y秖Xr�;i"4���ڧ�P�����9������릣1M���웘*�=w�`@�h�Dᬥ�ď�(4U9fDJآ���1b8�~6��z�֔'��0�	�����a� �o��E��}���=ZԈ��Y���4��p�yY��<��_��$��DH�����|)g� ԛm`>s��̍��U'TWp�+�u&5�-�u�q'+��'P��k*��r[��d�YY-�8�������`���O�#�?[���[[�H��,}�!51p\Zw1�p��f�n�Ѿˋ�0��6����4QZ�BfD�اH������y����/k7a���ʈA�<c|�阋 \[v�w�]J�P�2@.�xI���W;�\#p�Ŋ_Ef��	�n��c�T�N��l�nŐs,׎�56��&L�Jb9�Jϻ�}���M��0Q�s"8ܠ�k��.�K�$.�ǫ![�y������w�f]S�I$�CLqa��T��m��7[��?c��2C�;��=־˥�x�w�?�m6�nu��j
0�1�R�:`m&�t\Uk�d�VS�X�*SP~�I��7�a�oPx�V ���F`���ϥV���{\��Q�C��m�Zq��}�qKx{F]4��.ۚ̀5MN���~�;3F��)9��L$��
C��{������Q��$2�ǟN��ť���~R�H��mȮIQE,v�U���Vc���p��d��eCE	z�`��8h��3C݋��w���_�=j�'�)\d-~��;�$��Gb��c.y�As��&��{�DV)\Y�Y!�	TIf�������J_N�!��xHp��{��^C@p��9@��deG�ߒ�V��ѫ�	 ��������$�<g�w3��,��JVá�'������n%����;����{��t��Fk�u�ד��R��]z &��x1'Eծ��@����`/�t��kmǛ��Y���Q ]3g��Ӭ�?��}T\��N��ظ�]!U��49��'WXpà-�8     
```

## `app\src\main\res\mipmap-xxxhdpi\ic_launcher.webp`

```webp
```

## `app\src\main\res\values\colors.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Single source of truth untuk ukuran yang dipakai berulang. -->
<resources>
    <dimen name="screen_padding">16dp</dimen>
    <dimen name="grid_gap">12dp</dimen>
    <dimen name="tile_gap">2dp</dimen>
    <dimen name="top_bar_content_height">52dp</dimen>
    <dimen name="top_bar_padding_horizontal">20dp</dimen>
    <dimen name="search_row_top_gap">10dp</dimen>
    <dimen name="search_box_height">46dp</dimen>
    <dimen name="collection_height">300dp</dimen>
    <dimen name="account_top_offset">64dp</dimen>
    <dimen name="avatar_size">140dp</dimen>
    <dimen name="avatar_radius">70dp</dimen>
    <dimen name="avatar_placeholder_padding">35dp</dimen>

    <!-- lebar tile kategori = 34% lebar layar -->
    <fraction name="tile_width_ratio">34%</fraction>
</resources>

```

## `app\src\main\res\values\strings.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <!-- Judul bagian: dipakai di Home (CATEGORY) dan Search (FOR YOU / RESULTS) -->
    <style name="Widget.Yng.SectionHeader" parent="">
        <item name="android:layout_width">match_parent</item>
        <item name="android:layout_height">wrap_content</item>
        <item name="android:background">@drawable/bg_section_header</item>
        <item name="android:paddingTop">10dp</item>
        <item name="android:paddingBottom">10dp</item>
        <item name="android:paddingStart">14dp</item>
        <item name="android:paddingEnd">14dp</item>
        <item name="android:textColor">@color/ink</item>
        <item name="android:textSize">13sp</item>
        <item name="android:textStyle">bold</item>
        <item name="android:letterSpacing">0.115</item>
    </style>

    <style name="Widget.Yng.PrimaryButton" parent="Widget.MaterialComponents.Button">
        <item name="backgroundTint">@color/accent</item>
        <item name="cornerRadius">24dp</item>
        <item name="android:textColor">@color/white</item>
        <item name="android:textAllCaps">false</item>
        <item name="android:textStyle">bold</item>
        <item name="android:insetTop">0dp</item>
        <item name="android:insetBottom">0dp</item>
        <item name="android:paddingTop">10dp</item>
        <item name="android:paddingBottom">10dp</item>
        <item name="android:paddingStart">18dp</item>
        <item name="android:paddingEnd">18dp</item>
    </style>
    <style name="CategoryItem">
        <item name="android:layout_width">match_parent</item>
        <item name="android:layout_height">48dp</item>
        <item name="android:gravity">center_vertical</item>
        <item name="android:paddingStart">12dp</item>
        <item name="android:paddingEnd">12dp</item>
        <item name="android:textSize">14sp</item>
        <item name="android:textColor">#555555</item>
        <item name="android:background">?android:attr/selectableItemBackground</item>
        <item name="android:clickable">true</item>
        <item name="android:focusable">true</item>
    </style>

    <style name="AccountMenuItem">
        <item name="android:layout_width">match_parent</item>
        <item name="android:layout_height">55dp</item>
        <item name="android:gravity">center_vertical</item>
        <item name="android:textColor">#333333</item>
        <item name="android:textSize">14sp</item>
        <item name="android:paddingStart">4dp</item>
        <item name="android:paddingEnd">4dp</item>
        <item name="android:drawableEnd">@drawable/ic_chevron_right</item>
    </style>
</resources>

```

## `app\src\main\res\values\themes.xml`

```xml
<?xml version="1.0" encoding="utf-8"?><!--
   Sample backup rules file; uncomment and customize as necessary.
   See https://developer.android.com/guide/topics/data/autobackup
   for details.
   Note: This file is ignored for devices older than API 31
   See https://developer.android.com/about/versions/12/backup-restore
-->
<full-backup-content>
    <!--
   <include domain="sharedpref" path="."/>
   <exclude domain="sharedpref" path="device.xml"/>
-->
</full-backup-content>
```

## `app\src\main\res\xml\data_extraction_rules.xml`

```xml
<?xml version="1.0" encoding="utf-8"?><!--
   Sample data extraction rules file; uncomment and customize as necessary.
   See https://developer.android.com/about/versions/12/backup-restore#xml-changes
   for details.
-->
<data-extraction-rules>
    <cloud-backup>
        <!-- TODO: Use <include> and <exclude> to control what is backed up.
        <include .../>
        <exclude .../>
        -->
    </cloud-backup>
    <!--
    <device-transfer>
        <include .../>
        <exclude .../>
    </device-transfer>
    -->
</data-extraction-rules>
```

## `app\src\test\java\com\example\yng_apparel\ExampleUnitTest.kt`

```kt
