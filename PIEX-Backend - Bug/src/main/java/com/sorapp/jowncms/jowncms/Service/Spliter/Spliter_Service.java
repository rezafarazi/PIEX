package com.sorapp.jowncms.jowncms.Service.Spliter;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

public class Spliter_Service
{

    public static String formatNumberWithCommas(long number) {
        DecimalFormat decimalFormat = new DecimalFormat("#,###");
        return decimalFormat.format(number);
    }

    public static String formatNumberWithCommas(double number) {
        DecimalFormat decimalFormat = new DecimalFormat("#,###.##");
        return decimalFormat.format(number);
    }

    public static String formatNumberWithCommas(float number) {
        DecimalFormat decimalFormat = new DecimalFormat("#,###.##");
        return decimalFormat.format(number);
    }

}
