package com.example.yng_apparel.data;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;

import com.example.yng_apparel.model.Category;
import com.example.yng_apparel.data.ProductRepository;
import com.example.yng_apparel.model.Product;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "yng_apparel.db";
    private static final int DATABASE_VERSION = 3;



    private void seedInitialData(SQLiteDatabase db) {

        // Categories
        String[][] categories = {
                {"TSHIRT", "T-Shirt"},
                {"PERFUMES", "Perfumes"},
                {"PANTS", "Pants"},
                {"JACKET", "Jacket"},
                {"ACCESSORIES", "Accessories"}
        };

        for (String[] category : categories) {
            ContentValues values = new ContentValues();
            values.put("id", category[0]);
            values.put("category_name", category[1]);

            db.insertWithOnConflict(
                    "categories", null, values,
                    SQLiteDatabase.CONFLICT_IGNORE
            );
        }

        // Initial products: ID, name, category, price, description, image resource
        String[][] products = {
                {"p01", "Oversize Tee Black", "TSHIRT", "189000",
                        "Kaos oversize hitam dengan potongan longgar. Nyaman dipakai sehari-hari."},
                {"p02", "Boxy Tee White", "TSHIRT", "175000",
                        "Kaos boxy putih dengan bahu turun. Mudah dipadukan dengan outer apa pun."},
                {"p03", "Graphic Tee Doodle", "TSHIRT", "199000",
                        "Kaos dengan grafis doodle di bagian depan. Bahan lembut dan nyaman."},
                {"p04", "Cargo Pants Olive", "PANTS", "359000",
                        "Celana cargo hijau olive dengan saku samping yang lega."},
                {"p05", "Straight Jeans Washed", "PANTS", "389000",
                        "Jeans potongan lurus dengan efek washed yang santai."},
                {"p06", "Jogger Pants Black", "PANTS", "299000",
                        "Celana jogger hitam dengan karet di pinggang dan ujung kaki."},
                {"p07", "Bomber Jacket Black", "JACKET", "549000",
                        "Jaket bomber hitam dengan kerah rib dan resleting depan."},
                {"p08", "Coach Jacket Navy", "JACKET", "479000",
                        "Coach jacket navy berkancing dengan potongan rapi untuk berlapis."},
                {"p09", "Eau de Parfum Noir", "PERFUMES", "259000",
                        "Parfum beraroma woody dan musk yang hangat. Cocok untuk malam hari."},
                {"p10", "Eau de Parfum Ember", "PERFUMES", "259000",
                        "Parfum beraroma amber dengan sentuhan rempah manis."},
                {"p11", "Bucket Hat Classic", "ACCESSORIES", "129000",
                        "Topi bucket klasik yang melindungi dari terik matahari."},
                {"p12", "Leather Belt Matte", "ACCESSORIES", "149000",
                        "Ikat pinggang kulit finishing matte dengan gesper logam."}
        };

        for (String[] product : products) {
            ContentValues values = new ContentValues();

            values.put("id", product[0]);
            values.put("name", product[1]);
            values.put("category_id", product[2]);
            values.put("price", Integer.parseInt(product[3]));
            values.put("description", product[4]);
            values.put("image_res", 0);

            db.insertWithOnConflict(
                    "products", null, values,
                    SQLiteDatabase.CONFLICT_IGNORE
            );
        }
    }


    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // CATEGORIES
        db.execSQL(
                "CREATE TABLE categories (" +
                        "id TEXT PRIMARY KEY NOT NULL, " +
                        "category_name TEXT NOT NULL UNIQUE)"
        );

        // PRODUCTS
        db.execSQL(
                "CREATE TABLE products (" +
                        "id TEXT PRIMARY KEY NOT NULL, " +
                        "name TEXT NOT NULL, " +
                        "category_id TEXT, " +
                        "price INTEGER NOT NULL DEFAULT 0, " +
                        "description TEXT, " +
                        "image_res INTEGER NOT NULL DEFAULT 0, " +
                        "FOREIGN KEY(category_id) REFERENCES categories(id) " +
                        "ON DELETE SET NULL)"
        );

        // CUSTOMER ACCOUNTS
        db.execSQL(
                "CREATE TABLE accounts (" +
                        "id TEXT PRIMARY KEY NOT NULL, " +
                        "name TEXT NOT NULL, " +
                        "role TEXT NOT NULL DEFAULT 'customer', " +
                        "phone TEXT, " +
                        "email TEXT)"
        );

        // CUSTOMER ADDRESSES
        db.execSQL(
                "CREATE TABLE addresses (" +
                        "id TEXT PRIMARY KEY NOT NULL, " +
                        "account_id TEXT NOT NULL, " +
                        "address TEXT NOT NULL, " +
                        "is_default INTEGER NOT NULL DEFAULT 0, " +
                        "FOREIGN KEY(account_id) REFERENCES accounts(id) " +
                        "ON DELETE CASCADE)"
        );

        // SHOPPING CART
        db.execSQL(
                "CREATE TABLE cart (" +
                        "id TEXT PRIMARY KEY NOT NULL, " +
                        "product_id TEXT NOT NULL UNIQUE, " +
                        "quantity INTEGER NOT NULL DEFAULT 1 CHECK(quantity > 0), " +
                        "FOREIGN KEY(product_id) REFERENCES products(id) " +
                        "ON DELETE CASCADE)"
        );

        // WISHLIST
        db.execSQL(
                "CREATE TABLE wishlist (" +
                        "id TEXT PRIMARY KEY NOT NULL, " +
                        "product_id TEXT NOT NULL UNIQUE, " +
                        "FOREIGN KEY(product_id) REFERENCES products(id) " +
                        "ON DELETE CASCADE)"
        );

        // INDEXES
        db.execSQL(
                "CREATE INDEX idx_products_category " +
                        "ON products(category_id)"
        );

        db.execSQL(
                "CREATE INDEX idx_addresses_account " +
                        "ON addresses(account_id)"
        );

        seedInitialData(db);
    }

    @Override
    public void onUpgrade(
            SQLiteDatabase db,
            int oldVersion,
            int newVersion) {

        if (oldVersion < 3) {
            db.execSQL(
                    "ALTER TABLE accounts ADD COLUMN birth_date TEXT"
            );

            db.execSQL(
                    "ALTER TABLE accounts ADD COLUMN gender TEXT"
            );
        }

        seedInitialData(db);
    }
}