package com.example.yng_apparel.util;

import java.util.Locale;

public final class PriceFormatter {
    private PriceFormatter() {}

    /** 189000 -> "Rp189.000" */
    public static String format(int amount) {
        return "Rp" + String.format(Locale.US, "%,d", amount).replace(',', '.');
    }
}
