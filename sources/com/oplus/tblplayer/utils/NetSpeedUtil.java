package com.oplus.tblplayer.utils;

import android.net.TrafficStats;

/* loaded from: classes8.dex */
public class NetSpeedUtil {
    public static long getTotalRxBytes(int i) {
        if (TrafficStats.getUidRxBytes(i) == -1) {
            return 0;
        }
        return TrafficStats.getTotalRxBytes();
    }
}
