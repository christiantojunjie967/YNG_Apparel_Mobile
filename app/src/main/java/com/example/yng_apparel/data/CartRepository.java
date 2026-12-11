package com.example.yng_apparel.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.yng_apparel.model.CartLine;
import com.example.yng_apparel.model.Product;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public final class CartRepository {

    private static final String KEY = "cart_lines";
    private static final String MIGRATION_KEY = "cart_sqlite_migrated";

    private CartRepository() {}

    private static void migrateLegacyCart(Context context, SQLiteDatabase db) {
        if (Prefs.get(context).getBoolean(MIGRATION_KEY, false)) {
            return;
        }

        Set<String> entries = new HashSet<>(
                Prefs.get(context).getStringSet(
                        KEY, Collections.<String>emptySet()
                )
        );

        db.beginTransaction();

        try {
            for (String entry : entries) {
                String[] parts = entry.split(":");

                if (parts.length != 2) continue;

                try {
                    String productId = parts[0];
                    int quantity = Integer.parseInt(parts[1]);

                    if (quantity <= 0) continue;

                    ContentValues values = new ContentValues();
                    values.put("id", UUID.randomUUID().toString());
                    values.put("product_id", productId);
                    values.put("quantity", quantity);

                    db.insertWithOnConflict(
                            "cart",
                            null,
                            values,
                            SQLiteDatabase.CONFLICT_IGNORE
                    );

                } catch (NumberFormatException ignored) {
                    // Skip invalid legacy entries.
                }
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

    private static SQLiteDatabase getDatabase(Context context) {
        DatabaseHelper helper = new DatabaseHelper(context);
        SQLiteDatabase db = helper.getWritableDatabase();

        migrateLegacyCart(context, db);

        return db;
    }

    public static void add(Context context, String productId) {
        SQLiteDatabase db = getDatabase(context);

        try {
            db.execSQL(
                    "INSERT INTO cart (id, product_id, quantity) " +
                            "VALUES (?, ?, 1) " +
                            "ON CONFLICT(product_id) DO UPDATE SET " +
                            "quantity = quantity + 1",
                    new Object[]{
                            UUID.randomUUID().toString(),
                            productId
                    }
            );
        } finally {
            db.close();
        }
    }

    public static void setQuantity(
            Context context,
            String productId,
            int quantity
    ) {
        SQLiteDatabase db = getDatabase(context);

        try {
            if (quantity <= 0) {
                db.delete(
                        "cart",
                        "product_id = ?",
                        new String[]{productId}
                );
                return;
            }

            ContentValues values = new ContentValues();
            values.put("quantity", quantity);

            int updated = db.update(
                    "cart",
                    values,
                    "product_id = ?",
                    new String[]{productId}
            );

            if (updated == 0) {
                values.put("id", UUID.randomUUID().toString());
                values.put("product_id", productId);

                db.insert("cart", null, values);
            }

        } finally {
            db.close();
        }
    }

    public static List<CartLine> getLines(Context context) {
        SQLiteDatabase db = getDatabase(context);
        List<CartLine> lines = new ArrayList<>();

        try (Cursor cursor = db.rawQuery(
                "SELECT product_id, quantity FROM cart",
                null
        )) {
            while (cursor.moveToNext()) {
                String productId = cursor.getString(0);
                int quantity = cursor.getInt(1);

                Product product =
                        ProductRepository.getById(context, productId);

                if (product != null) {
                    lines.add(new CartLine(product, quantity));
                }
            }
        } finally {
            db.close();
        }

        return lines;
    }

    public static void clear(Context context) {
        SQLiteDatabase db = getDatabase(context);

        try {
            db.delete("cart", null, null);
        } finally {
            db.close();
        }
    }
}
