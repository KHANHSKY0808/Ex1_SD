package com.shop;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/** Tiện ích định dạng tiền tệ VNĐ, ví dụ: 1000000 -> "1.000.000đ". */
public final class MoneyFormatter {

    private static final DecimalFormat VND_FORMAT;

    static {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
        symbols.setGroupingSeparator('.');
        VND_FORMAT = new DecimalFormat("#,##0", symbols);
    }

    private MoneyFormatter() {
    }

    public static String format(long amount) {
        return VND_FORMAT.format(amount) + " VND";
    }
}
