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
