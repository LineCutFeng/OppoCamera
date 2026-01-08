package com.oplus.tblplayer.mediainfo;

import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/* loaded from: classes10.dex */
public class TimeUtil {
    public static final long MOV_TIME_OFFSET;
    private static final int UNIX_EPOCH_TO_MP4_TIME_DELTA_SECONDS = 2082844800;

    static {
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
        instance.set(1904, 0, 1, 0, 0, 0);
        instance.set(14, 0);
        MOV_TIME_OFFSET = instance.getTimeInMillis();
    }

    public static long fromMovTime(int i) {
        return (NioUtil.unsignedInt(i) * 1000) + MOV_TIME_OFFSET;
    }

    public static Date macTimeToDate(int i) {
        return new Date(fromMovTime(i));
    }

    public static long mp4TimeSecondsToUnixTime(long j) {
        return (j - 2082844800) * 1000;
    }

    public static int toMovTime(long j) {
        return (int) ((j - MOV_TIME_OFFSET) / 1000);
    }

    public static long unixTimeToMp4TimeSeconds(long j) {
        return (j / 1000) + 2082844800;
    }
}
