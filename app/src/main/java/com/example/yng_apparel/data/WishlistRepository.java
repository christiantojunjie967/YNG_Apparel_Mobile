package com.example.yng_apparel.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.yng_apparel.model.Product;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public final class WishlistRepository {

    private static final String KEY = "wishlist_ids";
    private static final String MIGRATION_KEY = "wishlist_sqlite_migrated";

    private WishlistRepository() {}

    private static SQLiteDatabase getDatabase(Context context) {
        DatabaseHelper helper = new DatabaseHelper(context);
        SQLiteDatabase db = helper.getWritableDatabase();

        migrateLegacyWishlist(context, db);

        return db;
    }

    private static void migrateLegacyWishlist(
            Context context,
            SQLiteDatabase db
    ) {
        if (Prefs.get(context).getBoolean(MIGRATION_KEY, false)) {
            return;
        }

        Set<String> oldIds = new HashSet<>(
                Prefs.get(context).getStringSet(
                        KEY, Collections.<String>emptySet()
                )
        );

        db.beginTransaction();

        try {
            for (String productId : oldIds) {
                ContentValues values = new ContentValues();
                values.put("id", UUID.randomUUID().toString());
                values.put("product_id", productId);

                db.insertWithOnConflict(
                        "wishlist",
                        null,
                        values,
                        SQLiteDatabase.CONFLICT_IGNORE
                );
            }

            db.setTransactionSuccessful();

        } finally {
            db.endTransaction();
        }

        Prefs.get(context).edit()
                .putBoolean(MIGRATION_KEY, true)
                .remove(KEY)
                .apply();
    }

    public static boolean contains(Context context, String productId) {
        SQLiteDatabase db = getDatabase(context);

        try (Cursor cursor = db.rawQuery(
                "SELECT 1 FROM wishlist WHERE product_id = ? LIMIT 1",
                new String[]{productId}
        )) {
            return cursor.moveToFirst();
        } finally {
            db.close();
        }
    }

    /**
     * Returns true if the product was added.
     * Returns false if it was removed.
     */
    public static boolean toggle(Context context, String productId) {
        SQLiteDatabase db = getDatabase(context);

        try {
            if (containsInDatabase(db, productId)) {
                db.delete(
                        "wishlist",
                        "product_id = ?",
                        new String[]{productId}
                );

                return false;
            }

            ContentValues values = new ContentValues();
            values.put("id", UUID.randomUUID().toString());
            values.put("product_id", productId);

            db.insertWithOnConflict(
                    "wishlist",
                    null,
                    values,
                    SQLiteDatabase.CONFLICT_IGNORE
            );

            return true;

        } finally {
            db.close();
        }
    }

    private static boolean containsInDatabase(
            SQLiteDatabase db,
            String productId
    ) {
        try (Cursor cursor = db.rawQuery(
                "SELECT 1 FROM wishlist WHERE product_id = ? LIMIT 1",
                new String[]{productId}
        )) {
            return cursor.moveToFirst();
        }
    }

    public static List<Product> getProducts(Context context) {
        SQLiteDatabase db = getDatabase(context);
        List<Product> products = new ArrayList<>();

        try (Cursor cursor = db.rawQuery(
                "SELECT product_id FROM wishlist",
                null
        )) {
            while (cursor.moveToNext()) {
                String productId = cursor.getString(0);

                Product product =
                        ProductRepository.getById(context, productId);

                if (product != null) {
                    products.add(product);
                }
            }
        } finally {
            db.close();
        }

        return products;
    }
}
