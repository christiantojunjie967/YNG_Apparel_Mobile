package com.example.yng_apparel.data;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.yng_apparel.R;
import com.example.yng_apparel.model.Category;
import com.example.yng_apparel.model.CategoryId;

import java.util.ArrayList;
import java.util.List;

public final class CategoryRepository {

    private CategoryRepository() {}

    public static List<Category> getAll(Context context) {
        List<Category> categories = new ArrayList<>();

        DatabaseHelper helper = new DatabaseHelper(
                context.getApplicationContext()
        );

        SQLiteDatabase db = helper.getReadableDatabase();

        try (Cursor cursor = db.query(
                "categories",
                new String[]{"id", "category_name"},
                null,
                null,
                null,
                null,
                "category_name ASC"
        )) {
            while (cursor.moveToNext()) {
                categories.add(readCategory(cursor));
            }
        }

        return categories;
    }

    public static Category getById(Context context, CategoryId id) {
        DatabaseHelper helper = new DatabaseHelper(
                context.getApplicationContext()
        );

        SQLiteDatabase db = helper.getReadableDatabase();

        try (Cursor cursor = db.query(
                "categories",
                new String[]{"id", "category_name"},
                "id = ?",
                new String[]{id.name()},
                null,
                null,
                null
        )) {
            if (cursor.moveToFirst()) {
                return readCategory(cursor);
            }
        }

        throw new IllegalArgumentException(
                "Category not found: " + id
        );
    }

    private static Category readCategory(Cursor cursor) {
        CategoryId id = CategoryId.valueOf(
                cursor.getString(
                        cursor.getColumnIndexOrThrow("id")
                )
        );

        String label = cursor.getString(
                cursor.getColumnIndexOrThrow("category_name")
        );

        return new Category(
                id,
                label,
                getTintResource(id),
                0
        );
    }

    private static int getTintResource(CategoryId id) {
        switch (id) {
            case TSHIRT:
                return R.color.tile_tshirt;

            case PERFUMES:
                return R.color.tile_perfumes;

            case PANTS:
                return R.color.tile_pants;

            case JACKET:
                return R.color.tile_jacket;

            case ACCESSORIES:
                return R.color.tile_accessories;

            default:
                return android.R.color.darker_gray;
        }
    }
}
