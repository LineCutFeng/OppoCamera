package com.platform.usercenter.tools.time;

import android.content.Context;
import android.os.LocaleList;
import android.text.TextUtils;
import android.text.format.DateFormat;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.xj2;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import com.platform.usercenter.tools.Preconditions;
import com.platform.usercenter.tools.log.UCLogUtil;
import com.videoeditor.requestconverter.utils.TextUtil;
import com.videoeditor.requestconverter.utils.TimeUtil;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes4.dex */
public class TimeInfoHelper {
    private static final String COLON = ":";
    private static final String LINE = "-";
    private static final String TAG = "TimeInfoHelper";
    private static final String YYYY_MM = "yyyyMM";
    private static final String ZERO = "0";

    public static long date2Mills(String str) {
        return date2Mills(str, TimeUtil.FULL_FORMAT);
    }

    public static String formatDate(int i) {
        if (i <= 0 || i >= 10) {
            return xj2.b(i, "");
        }
        return bic.a("0", i);
    }

    public static String formatMonth(int i) {
        int i2 = i + 1;
        if (i2 <= 0 || i2 >= 10) {
            return xj2.b(i2, "");
        }
        return bic.a("0", i2);
    }

    public static String formatTime(int i) {
        if (i < 0 || i >= 10) {
            return xj2.b(i, "");
        }
        return bic.a("0", i);
    }

    public static int getAge(Calendar calendar, Calendar calendar2) {
        int i = calendar.get(1) - calendar2.get(1);
        if (calendar2.get(6) - calendar.get(6) > 3 || calendar2.get(2) > calendar.get(2) || (calendar2.get(2) == calendar.get(2) && calendar2.get(5) > calendar.get(5))) {
            return i - 1;
        }
        return i;
    }

    public static Locale getCurrentLocale(Context context) {
        LocaleList locales = context.getResources().getConfiguration().getLocales();
        if (locales.size() != 0) {
            return locales.get(0);
        }
        return Locale.CHINA;
    }

    public static long getCurrentTime() {
        return System.currentTimeMillis();
    }

    public static long getDayZero(int i) {
        Date date = new Date();
        return (date.getTime() - (((long) i) * TextUtil.ONE_DAY)) - (date.getTime() % TextUtil.ONE_DAY);
    }

    public static String getFormatDate() {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(getCurrentTime());
        return instance.get(1) + "" + formatMonth(instance.get(2)) + formatDate(instance.get(5));
    }

    public static String getFormatDayTime() {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(getCurrentTime());
        return instance.get(1) + "" + formatMonth(instance.get(2)) + formatDate(instance.get(5)) + formatTime(instance.get(11));
    }

    public static String getFormatTime() {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(getCurrentTime());
        return instance.get(1) + LINE + formatMonth(instance.get(2)) + LINE + formatDate(instance.get(5)) + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + formatTime(instance.get(11)) + ":" + formatTime(instance.get(12)) + ":" + formatTime(instance.get(13));
    }

    public static String getMouthDay(long j) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j);
        return formatDate(instance.get(5));
    }

    public static boolean inSameDay(long j, long j2) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j);
        Calendar instance2 = Calendar.getInstance();
        instance2.setTimeInMillis(j2);
        return inSameDay(instance, instance2);
    }

    public static final boolean isToday(long j) {
        if (j >= getDayZero(0)) {
            return true;
        }
        return false;
    }

    public static final boolean isYesterday(long j) {
        if (isToday(j) || j < getDayZero(1)) {
            return false;
        }
        return true;
    }

    public static String mills2YearMount(long j) {
        if (j <= 0) {
            return "";
        }
        return DateFormat.format(YYYY_MM, j).toString();
    }

    public static String yearMouth2Date(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        long yearMouth2mills = yearMouth2mills(context, str);
        if (yearMouth2mills <= 0) {
            return str;
        }
        return DateFormat.format("yyyy年MM月", yearMouth2mills).toString();
    }

    public static long yearMouth2mills(Context context, String str) {
        Date date;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            date = new SimpleDateFormat(YYYY_MM, Locale.getDefault()).parse(str);
        } catch (ParseException e) {
            UCLogUtil.e(TAG, e);
            date = null;
        }
        if (date != null) {
            return date.getTime();
        }
        return 0;
    }

    public static long date2Mills(String str, String str2) {
        Date date;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                date = new SimpleDateFormat(str2, Locale.getDefault()).parse(str);
            } catch (ParseException e) {
                UCLogUtil.e(TAG, e);
                date = null;
            }
            if (date != null) {
                return date.getTime();
            }
        }
        return 0;
    }

    public static String getFormatTime(long j) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j);
        return instance.get(1) + LINE + formatMonth(instance.get(2)) + LINE + formatDate(instance.get(5)) + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + formatTime(instance.get(11)) + ":" + formatTime(instance.get(12)) + ":" + formatTime(instance.get(13));
    }

    public static final boolean inSameDay(Calendar calendar, Calendar calendar2) {
        Preconditions.checkNotNull(calendar);
        Preconditions.checkNotNull(calendar2);
        if (calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5)) {
            return true;
        }
        return false;
    }
}
