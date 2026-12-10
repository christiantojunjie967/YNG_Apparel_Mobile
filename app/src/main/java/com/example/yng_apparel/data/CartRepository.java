package com.example.yng_apparel.data;

import android.content.Context;

import com.example.yng_apparel.model.CartLine;
import com.example.yng_apparel.model.Product;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class CartRepository {
    private static final String KEY = "cart_lines"; // isi: "idProduk:jumlah"

    private CartRepository() {}

    public static void add(Context context, String productId) {
        Map<String, Integer> quantities = load(context);
        Integer current = quantities.get(productId);
        quantities.put(productId, current == null ? 1 : current + 1);
        save(context, quantities);
    }

    /** Jumlah 0 atau kurang = hapus dari keranjang. */
    public static void setQuantity(Context context, String productId, int quantity) {
        Map<String, Integer> quantities = load(context);
        if (quantity <= 0) quantities.remove(productId);
        else quantities.put(productId, quantity);
        save(context, quantities);
    }

    public static List<CartLine> getLines(Context context) {
        Map<String, Integer> quantities = load(context);
        List<CartLine> lines = new ArrayList<>();
        for (Product product : ProductRepository.getAll()) {
            Integer quantity = quantities.get(product.getId());
            if (quantity != null) lines.add(new CartLine(product, quantity));
        }
        return lines;
    }

    public static void clear(Context context) {
        Prefs.get(context).edit().remove(KEY).apply();
    }

    private static Map<String, Integer> load(Context context) {
        Map<String, Integer> quantities = new HashMap<>();
        Set<String> raw = Prefs.get(context).getStringSet(KEY, Collections.<String>emptySet());
        for (String entry : raw) {
            String[] parts = entry.split(":");
            if (parts.length != 2) continue;
            try {
                quantities.put(parts[0], Integer.parseInt(parts[1]));
            } catch (NumberFormatException ignored) {
                // entri rusak dilewati
            }
        }
        return quantities;
    }

    private static void save(Context context, Map<String, Integer> quantities) {
        Set<String> raw = new HashSet<>();
        for (Map.Entry<String, Integer> entry : quantities.entrySet()) {
            raw.add(entry.getKey() + ":" + entry.getValue());
        }
        Prefs.get(context).edit().putStringSet(KEY, raw).apply();
    }
}