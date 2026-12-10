package com.example.yng_apparel.data;

import android.content.Context;

import com.example.yng_apparel.model.Product;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class WishlistRepository {
    private static final String KEY = "wishlist_ids";

    private WishlistRepository() {}

    public static boolean contains(Context context, String productId) {
        return load(context).contains(productId);
    }

    /** Mengembalikan true kalau produk sekarang ada di wishlist. */
    public static boolean toggle(Context context, String productId) {
        Set<String> ids = load(context);
        boolean added = ids.add(productId);
        if (!added) ids.remove(productId);
        Prefs.get(context).edit().putStringSet(KEY, ids).apply();
        return added;
    }

    public static List<Product> getProducts(Context context) {
        Set<String> ids = load(context);
        List<Product> products = new ArrayList<>();
        for (Product product : ProductRepository.getAll()) {
            if (ids.contains(product.getId())) products.add(product);
        }
        return products;
    }

    private static Set<String> load(Context context) {
        // Salinan baru, karena set bawaan SharedPreferences tidak boleh diubah langsung.
        return new HashSet<>(Prefs.get(context).getStringSet(KEY, Collections.<String>emptySet()));
    }
}