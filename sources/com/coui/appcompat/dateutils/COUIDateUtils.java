package com.coui.appcompat.dateutils;

import android.content.Context;
import android.text.format.DateUtils;
import com.support.appcompat.R$string;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes5.dex */
public class COUIDateUtils {
    public static String getYMDWDate(Context context, Date date) {
        if (!isSimplifiedChinese(context)) {
            return DateFormat.getDateInstance(0, Locale.getDefault()).format(date);
        }
        return new SimpleDateFormat(context.getResources().getString(R$string.ymdw), Locale.getDefault()).format(date);
    }

    public static String getYMDWHMDate(Context context, Date date) {
        if (!isSimplifiedChinese(context)) {
            return DateFormat.getDateTimeInstance(0, 3, Locale.getDefault()).format(date);
        }
        return new SimpleDateFormat(context.getResources().getString(R$string.ymdwhm), Locale.getDefault()).format(date);
    }

    public static String getYMDWsHMDate(Context context, Date date) {
        if (!isSimplifiedChinese(context)) {
            return DateUtils.formatDateTime(context, date.getTime(), 32791);
        }
        return new SimpleDateFormat(context.getResources().getString(R$string.ymdwshm), Locale.getDefault()).format(date);
    }

    private static boolean isSimplifiedChinese(Context context) {
        String locale = context.getResources().getConfiguration().locale.toString();
        if (locale == null || !locale.equalsIgnoreCase("zh_CN")) {
            return false;
        }
        return true;
    }
}
