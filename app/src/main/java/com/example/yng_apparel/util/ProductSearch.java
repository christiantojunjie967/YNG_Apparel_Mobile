
package com.example.yng_apparel.util;

import android.content.Context;

import com.example.yng_apparel.data.CategoryRepository;
import com.example.yng_apparel.data.ProductRepository;
import com.example.yng_apparel.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProductSearch {

    private ProductSearch() {}

    /**
     * Semua kata yang diketik harus cocok dengan nama produk
     * atau nama kategorinya.
     */
    public static List<Product> search(Context context, String query) {
        List<Product> results = new ArrayList<>();

        String trimmed = query.trim();
        if (trimmed.isEmpty()) return results;

        String[] tokens = trimmed.toLowerCase(Locale.ROOT).split("\\s+");

        for (Product product : ProductRepository.getAll(context)) {

            String label = CategoryRepository
                    .getById(context, product.getCategoryId())
                    .getLabel();

            String haystack = (product.getName() + " " + label)
                    .toLowerCase(Locale.ROOT);

            boolean matchesAll = true;

            for (String token : tokens) {
                if (!haystack.contains(token)) {
                    matchesAll = false;
                    break;
                }
            }

            if (matchesAll) {
                results.add(product);
            }
        }

        return results;
    }
}
