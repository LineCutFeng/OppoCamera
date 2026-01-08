package com.videoeditor.requestconverter.utils;

import android.content.res.Resources;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.text.DecimalFormat;
import java.util.Locale;

/* loaded from: classes4.dex */
public class NumberFormatUtil {
    private static final int DEFAULT_COUNT = 0;
    private static final double ONE_BILLION_DOUBLE = 1.0E9d;
    private static final long ONE_BILLION_LONG = 1000000000;
    private static final double ONE_HUNDRED_MILLION_DOUBLE = 1.0E8d;
    private static final long ONE_HUNDRED_MILLION_LONG = 100000000;
    private static final double ONE_MILLION_DOUBLE = 1000000.0d;
    private static final long ONE_MILLION_LONG = 1000000;
    private static final double ONE_THOUSANDS_DOUBLE = 1000.0d;
    private static final long ONE_THOUSANDS_LONG = 1000;
    private static final double TEN_THOUSANDS_DOUBLE = 10000.0d;
    private static final long TEN_THOUSANDS_LONG = 10000;

    public static String forOtherLanguages(long j) {
        if (j < 1) {
            return String.valueOf(0) + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR;
        } else if (j < 1000) {
            return String.valueOf(j) + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR;
        } else if (j < 1000000) {
            DecimalFormat decimalFormat = new DecimalFormat("#.#");
            return decimalFormat.format(((double) j) / ONE_THOUSANDS_DOUBLE) + " K";
        } else if (j < 1000000000) {
            DecimalFormat decimalFormat2 = new DecimalFormat("#.#");
            return decimalFormat2.format(((double) j) / ONE_MILLION_DOUBLE) + " M";
        } else {
            DecimalFormat decimalFormat3 = new DecimalFormat("#.##");
            return decimalFormat3.format(((double) j) / ONE_BILLION_DOUBLE) + " B";
        }
    }

    public static String forSimplifiedChinese(long j) {
        if (j < 1) {
            return String.valueOf(0) + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR;
        } else if (j < 10000) {
            return String.valueOf(j) + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR;
        } else if (j < 1000000) {
            DecimalFormat decimalFormat = new DecimalFormat("#.#");
            return decimalFormat.format(((double) j) / TEN_THOUSANDS_DOUBLE) + " 万";
        } else if (j < ONE_HUNDRED_MILLION_LONG) {
            DecimalFormat decimalFormat2 = new DecimalFormat("#");
            return decimalFormat2.format(((double) j) / TEN_THOUSANDS_DOUBLE) + " 万";
        } else {
            DecimalFormat decimalFormat3 = new DecimalFormat("#.#");
            return decimalFormat3.format(((double) j) / ONE_HUNDRED_MILLION_DOUBLE) + " 亿";
        }
    }

    public static String forTraditionalChinese(long j) {
        if (j < 1) {
            return String.valueOf(0) + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR;
        } else if (j < 10000) {
            return String.valueOf(j) + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR;
        } else if (j < 1000000) {
            DecimalFormat decimalFormat = new DecimalFormat("#.#");
            return decimalFormat.format(((double) j) / TEN_THOUSANDS_DOUBLE) + " 萬";
        } else if (j < ONE_HUNDRED_MILLION_LONG) {
            DecimalFormat decimalFormat2 = new DecimalFormat("#");
            return decimalFormat2.format(((double) j) / TEN_THOUSANDS_DOUBLE) + " 萬";
        } else {
            DecimalFormat decimalFormat3 = new DecimalFormat("#.#");
            return decimalFormat3.format(((double) j) / ONE_HUNDRED_MILLION_DOUBLE) + " 億";
        }
    }

    public static String formatNumber(long j) {
        Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
        if (locale == null) {
            return "";
        }
        if ("zh".equals(locale.getLanguage()) && "CN".equals(locale.getCountry())) {
            return forSimplifiedChinese(j);
        }
        if ("zh".equals(locale.getLanguage())) {
            return forTraditionalChinese(j);
        }
        return forOtherLanguages(j);
    }

    public static String formatNumber(long j, boolean z) {
        if (!z) {
            return formatNumber(j);
        }
        Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
        if (locale == null) {
            return "";
        }
        if ("zh".equals(locale.getLanguage()) && "CN".equals(locale.getCountry())) {
            return forSimplifiedChinese(j, true);
        }
        if ("zh".equals(locale.getLanguage())) {
            return forTraditionalChinese(j, true);
        }
        return forOtherLanguages(j);
    }

    public static String forSimplifiedChinese(long j, boolean z) {
        if (!z) {
            return forSimplifiedChinese(j);
        }
        if (j < 1) {
            return String.valueOf(0) + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR;
        } else if (j < 10000) {
            return String.valueOf(j);
        } else {
            if (j < 1000000) {
                DecimalFormat decimalFormat = new DecimalFormat("#.#");
                return decimalFormat.format(((double) j) / TEN_THOUSANDS_DOUBLE) + "万";
            } else if (j < ONE_HUNDRED_MILLION_LONG) {
                DecimalFormat decimalFormat2 = new DecimalFormat("#");
                return decimalFormat2.format(((double) j) / TEN_THOUSANDS_DOUBLE) + "万";
            } else {
                DecimalFormat decimalFormat3 = new DecimalFormat("#.#");
                return decimalFormat3.format(((double) j) / ONE_HUNDRED_MILLION_DOUBLE) + "亿";
            }
        }
    }

    public static String forTraditionalChinese(long j, boolean z) {
        if (!z) {
            return forTraditionalChinese(j);
        }
        if (j < 1) {
            return String.valueOf(0) + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR;
        } else if (j < 10000) {
            return String.valueOf(j);
        } else {
            if (j < 1000000) {
                DecimalFormat decimalFormat = new DecimalFormat("#.#");
                return decimalFormat.format(((double) j) / TEN_THOUSANDS_DOUBLE) + "萬";
            } else if (j < ONE_HUNDRED_MILLION_LONG) {
                DecimalFormat decimalFormat2 = new DecimalFormat("#");
                return decimalFormat2.format(((double) j) / TEN_THOUSANDS_DOUBLE) + "萬";
            } else {
                DecimalFormat decimalFormat3 = new DecimalFormat("#.#");
                return decimalFormat3.format(((double) j) / ONE_HUNDRED_MILLION_DOUBLE) + "億";
            }
        }
    }
}
