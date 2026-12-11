package com.example.yng_apparel.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public final class ProfileRepository {

    private static final String NAME = "profile_name";
    private static final String BIRTH = "profile_birth";
    private static final String GENDER = "profile_gender";
    private static final String PROVINCE = "address_province";
    private static final String AREA = "address_area";
    private static final String DETAIL = "address_detail";

    private static final String ACCOUNT_ID = "local_customer";

    private static final String MIGRATION_KEY =
            "profile_sqlite_migrated";

    private static final String PERSONAL_MIGRATION_KEY =
            "profile_personal_sqlite_migrated";

    private ProfileRepository() {}

    private static SQLiteDatabase getDatabase(Context context) {
        DatabaseHelper helper = new DatabaseHelper(context);
        SQLiteDatabase db = helper.getWritableDatabase();

        migrateLegacyProfile(context, db);
        migrateLegacyPersonalDetails(context, db);

        return db;
    }

    private static void migrateLegacyProfile(
            Context context,
            SQLiteDatabase db
    ) {
        if (Prefs.get(context).getBoolean(MIGRATION_KEY, false)) {
            return;
        }

        String name = Prefs.get(context).getString(NAME, "");
        String province = Prefs.get(context).getString(PROVINCE, "");
        String area = Prefs.get(context).getString(AREA, "");
        String detail = Prefs.get(context).getString(DETAIL, "");

        db.beginTransaction();

        try {
            saveName(db, name);
            saveAddress(db, province, area, detail);

            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }

        Prefs.get(context).edit()
                .putBoolean(MIGRATION_KEY, true)
                .apply();
    }

    private static void migrateLegacyPersonalDetails(
            Context context,
            SQLiteDatabase db
    ) {
        if (Prefs.get(context).getBoolean(
                PERSONAL_MIGRATION_KEY, false
        )) {
            return;
        }

        String birth = Prefs.get(context).getString(BIRTH, "");
        String gender = Prefs.get(context).getString(GENDER, "");

        db.beginTransaction();

        try {
            ensureAccount(db);

            ContentValues values = new ContentValues();
            values.put("birth_date", birth);
            values.put("gender", gender);

            db.update(
                    "accounts",
                    values,
                    "id = ?",
                    new String[]{ACCOUNT_ID}
            );

            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }

        Prefs.get(context).edit()
                .putBoolean(PERSONAL_MIGRATION_KEY, true)
                .remove(BIRTH)
                .remove(GENDER)
                .apply();
    }

    private static void ensureAccount(SQLiteDatabase db) {
        ContentValues values = new ContentValues();
        values.put("id", ACCOUNT_ID);
        values.put("name", "Customer");
        values.put("role", "customer");

        db.insertWithOnConflict(
                "accounts",
                null,
                values,
                SQLiteDatabase.CONFLICT_IGNORE
        );
    }

    private static void saveName(SQLiteDatabase db, String name) {
        ensureAccount(db);

        ContentValues values = new ContentValues();
        values.put("name",
                name == null || name.trim().isEmpty()
                        ? "Customer" : name.trim());

        db.update(
                "accounts",
                values,
                "id = ?",
                new String[]{ACCOUNT_ID}
        );
    }

    private static void saveAddress(
            SQLiteDatabase db,
            String province,
            String area,
            String detail
    ) {
        String address = joinAddress(province, area, detail);

        if (address.isEmpty()) {
            return;
        }

        ContentValues values = new ContentValues();
        values.put("id", ACCOUNT_ID + "_address");
        values.put("account_id", ACCOUNT_ID);
        values.put("address", address);
        values.put("is_default", 1);

        db.insertWithOnConflict(
                "addresses",
                null,
                values,
                SQLiteDatabase.CONFLICT_REPLACE
        );
    }

    private static String joinAddress(
            String province,
            String area,
            String detail
    ) {
        StringBuilder result = new StringBuilder();

        appendPart(result, province);
        appendPart(result, area);
        appendPart(result, detail);

        return result.toString();
    }

    private static void appendPart(
            StringBuilder result,
            String value
    ) {
        if (value == null || value.trim().isEmpty()) {
            return;
        }

        if (result.length() > 0) {
            result.append("|||");
        }

        result.append(value.trim());
    }

    private static String[] splitAddress(String address) {
        if (address == null || address.isEmpty()) {
            return new String[]{"", "", ""};
        }

        String[] parts = address.split("\\|\\|\\|", -1);

        return new String[]{
                parts.length > 0 ? parts[0] : "",
                parts.length > 1 ? parts[1] : "",
                parts.length > 2 ? parts[2] : ""
        };
    }

    private static String getAccountField(
            Context context,
            String column
    ) {
        SQLiteDatabase db = getDatabase(context);

        try (Cursor cursor = db.rawQuery(
                "SELECT " + column +
                        " FROM accounts WHERE id = ?",
                new String[]{ACCOUNT_ID}
        )) {
            if (cursor.moveToFirst()) {
                String value = cursor.getString(0);
                return value == null ? "" : value;
            }

            return "";
        } finally {
            db.close();
        }
    }

    public static String getName(Context context) {
        return getAccountField(context, "name");
    }

    public static String getBirth(Context context) {
        return getAccountField(context, "birth_date");
    }

    public static String getGender(Context context) {
        return getAccountField(context, "gender");
    }

    private static String getAddressPart(
            Context context,
            int index
    ) {
        SQLiteDatabase db = getDatabase(context);

        try (Cursor cursor = db.rawQuery(
                "SELECT address FROM addresses " +
                        "WHERE account_id = ? " +
                        "AND is_default = 1 LIMIT 1",
                new String[]{ACCOUNT_ID}
        )) {
            if (cursor.moveToFirst()) {
                return splitAddress(cursor.getString(0))[index];
            }

            return "";
        } finally {
            db.close();
        }
    }

    public static String getProvince(Context context) {
        return getAddressPart(context, 0);
    }

    public static String getArea(Context context) {
        return getAddressPart(context, 1);
    }

    public static String getAddressDetail(Context context) {
        return getAddressPart(context, 2);
    }

    public static void savePersonal(
            Context context,
            String name,
            String birth,
            String gender
    ) {
        SQLiteDatabase db = getDatabase(context);

        try {
            db.beginTransaction();

            try {
                saveName(db, name);

                ContentValues values = new ContentValues();
                values.put("birth_date", birth);
                values.put("gender", gender);

                db.update(
                        "accounts",
                        values,
                        "id = ?",
                        new String[]{ACCOUNT_ID}
                );

                db.setTransactionSuccessful();
            } finally {
                db.endTransaction();
            }
        } finally {
            db.close();
        }
    }

    public static void saveAddress(
            Context context,
            String province,
            String area,
            String detail
    ) {
        SQLiteDatabase db = getDatabase(context);

        try {
            db.beginTransaction();

            try {
                saveAddress(db, province, area, detail);
                db.setTransactionSuccessful();
            } finally {
                db.endTransaction();
            }
        } finally {
            db.close();
        }
    }
}
