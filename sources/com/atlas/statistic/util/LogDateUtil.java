package com.atlas.statistic.util;

import android.text.format.Time;

/* loaded from: classes.dex */
public class LogDateUtil {
    public static boolean isToday(long j) {
        Time time = new Time();
        time.set(j);
        int i = time.year;
        int i2 = time.month;
        int i3 = time.monthDay;
        time.set(System.currentTimeMillis());
        if (i == time.year && i2 == time.month && i3 == time.monthDay) {
            return true;
        }
        return false;
    }
}
