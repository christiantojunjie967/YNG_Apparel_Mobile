package com.example.yng_apparel.data;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.yng_apparel.model.CategoryId;
import com.example.yng_apparel.model.Product;

import java.util.ArrayList;
import java.util.List;

public final class ProductRepository {

    private ProductRepository() {}

    public static List<Product> getAll(Context context) {
        List<Product> products = new ArrayList<>();

        DatabaseHelper helper = new DatabaseHelper(
                context.getApplicationContext()
        );

        SQLiteDatabase db = helper.getReadableDatabase();

        try (Cursor cursor = db.query(
                "products",
                new String[]{
                        "id",
                        "name",
                        "category_id",
                        "price",
                        "description",
                        "image_res"
                },
                null,
                null,
                null,
                null,
                "name ASC"
        )) {
            while (cursor.moveToNext()) {
                products.add(readProduct(cursor));
            }
        }

        return products;
    }

    public static Product getById(Context context, String id) {
        DatabaseHelper helper = new DatabaseHelper(
                context.getApplicationContext()
        );

        SQLiteDatabase db = helper.getReadableDatabase();

        try (Cursor cursor = db.query(
                "products",
                new String[]{
                        "id",
                        "name",
                        "category_id",
                        "price",
                        "description",
                        "image_res"
                },
                "id = ?",
                new String[]{id},
                null,
                null,
                null
        )) {
            if (cursor.moveToFirst()) {
                return readProduct(cursor);
            }
        }

        return null;
    }

    private static Product readProduct(Cursor cursor) {
        String id = cursor.getString(
                cursor.getColumnIndexOrThrow("id")
        );

        String name = cursor.getString(
                cursor.getColumnIndexOrThrow("name")
        );

        String categoryValue = cursor.getString(
                cursor.getColumnIndexOrThrow("category_id")
        );

        CategoryId categoryId = CategoryId.valueOf(categoryValue);

        int price = cursor.getInt(
                cursor.getColumnIndexOrThrow("price")
        );

        String description = cursor.getString(
                cursor.getColumnIndexOrThrow("description")
        );

        int imageRes = cursor.getInt(
                cursor.getColumnIndexOrThrow("image_res")
        );

        return new Product(
                id,
                name,
                categoryId,
                price,
                description,
                imageRes
        );
    }
}
