package com.videoeditor.requestconverter.utils;

import android.content.Context;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.fq;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes4.dex */
public class TimeUtil {
    public static final String FULL_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static final int MONTH_NUM = 12;
    private static final long ONE_DAY = 86400000;
    private static final long ONE_HOUR = 3600000;
    private static final String TAG = "TimeUtil";
    private static final String WEEK = "E";
    private static final String WEEK_DAY_MONTH_DAY = "EEEMMMd";
    private static final String ZH_DATE_FORMAT = "MMMd日";

    public static long cleatDay(long j, int i) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j);
        instance.set(i, 1);
        return getFormatTime(instance.getTimeInMillis());
    }

    public static long cleatHour(long j) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis((j / 3600000) * 3600000);
        instance.set(11, 0);
        return instance.getTimeInMillis();
    }

    public static long dateToLong(Date date) {
        return date.getTime();
    }

    public static String getChineseDateInfo(@NonNull Calendar calendar, @NonNull Context context) {
        return fq.a((String) DateFormat.format("E", calendar), "  ", (String) DateFormat.format(ZH_DATE_FORMAT, calendar));
    }

    public static String getDateFormat() {
        return DateFormat.getBestDateTimePattern(Locale.getDefault(), WEEK_DAY_MONTH_DAY);
    }

    public static String getDateString(long j) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j);
        return String.format(Locale.ENGLISH, "%04d-%02d-%02d-%02d", Integer.valueOf(instance.get(1)), Integer.valueOf(instance.get(2) + 1), Integer.valueOf(instance.get(5)), Integer.valueOf(instance.get(11)));
    }

    public static String getDateStringWithoutHour(long j) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j);
        return String.format(Locale.ENGLISH, "%04d-%02d-%02d", Integer.valueOf(instance.get(1)), Integer.valueOf(instance.get(2) + 1), Integer.valueOf(instance.get(5)));
    }

    public static String getFormatHMDate(Context context, long j, boolean z) {
        int i;
        if (z) {
            i = 65;
        } else {
            i = 1;
        }
        return DateUtils.formatDateTime(context, j, i);
    }

    public static String getFormatMDDate(Context context, long j) {
        return DateUtils.formatDateTime(context, j, 16);
    }

    public static long getFormatTime(long j) {
        try {
            Calendar instance = Calendar.getInstance();
            instance.setTime(new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH).parse(getDateString(j)));
            return instance.getTimeInMillis();
        } catch (Exception unused) {
            return j;
        }
    }

    public static String getFormatYMDate(Context context, long j) {
        return DateUtils.formatDateTime(context, j, 52);
    }

    public static String getFullFormatTime(long j) {
        return new SimpleDateFormat(FULL_FORMAT, Locale.ENGLISH).format(new Date(j));
    }

    public static long getMonthOfOffset(long j, int i) {
        return getMonthOfOffset(new Date(j), i);
    }

    public static long getTimeOfOffset(long j, int i) {
        return getTimeOfOffset(new Date(j), i);
    }

    public static Date stringToDate(String str, String str2) {
        try {
            return new SimpleDateFormat(str2, Locale.ENGLISH).parse(str);
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static long stringToLong(String str, String str2) {
        Date stringToDate = stringToDate(str, str2);
        if (stringToDate == null) {
            return 0;
        }
        return dateToLong(stringToDate);
    }

    public static long getMonthOfOffset(Date date, int i) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        instance.add(2, i);
        return instance.getTime().getTime();
    }

    public static long getTimeOfOffset(Date date, int i) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        instance.add(5, i);
        return instance.getTime().getTime();
    }
}
