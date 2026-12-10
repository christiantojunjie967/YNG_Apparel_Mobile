package com.example.yng_apparel.data;

import android.content.Context;

public final class ProfileRepository {
    private static final String NAME = "profile_name";
    private static final String BIRTH = "profile_birth"; // format yyyy-MM-dd
    private static final String GENDER = "profile_gender";
    private static final String PROVINCE = "address_province";
    private static final String AREA = "address_area";
    private static final String DETAIL = "address_detail";

    private ProfileRepository() {}

    public static String getName(Context c) { return get(c, NAME); }
    public static String getBirth(Context c) { return get(c, BIRTH); }
    public static String getGender(Context c) { return get(c, GENDER); }
    public static String getProvince(Context c) { return get(c, PROVINCE); }
    public static String getArea(Context c) { return get(c, AREA); }
    public static String getAddressDetail(Context c) { return get(c, DETAIL); }

    public static void savePersonal(Context c, String name, String birth, String gender) {
        Prefs.get(c).edit()
                .putString(NAME, name)
                .putString(BIRTH, birth)
                .putString(GENDER, gender)
                .apply();
    }

    public static void saveAddress(Context c, String province, String area, String detail) {
        Prefs.get(c).edit()
                .putString(PROVINCE, province)
                .putString(AREA, area)
                .putString(DETAIL, detail)
                .apply();
    }

    private static String get(Context c, String key) {
        return Prefs.get(c).getString(key, "");
    }
}