package com.baidu.mshield.b.d;

import android.annotation.SuppressLint;
import android.net.TrafficStats;
import com.baidu.mshield.b.c.a;

/* compiled from: TrafficStatsUtils.java */
/* loaded from: classes.dex */
public class d {
    @SuppressLint({"NewApi"})
    public static void a() {
        try {
            TrafficStats.clearThreadStatsTag();
        } catch (Throwable th) {
            a.a(th);
        }
    }

    @SuppressLint({"NewApi"})
    public static void b() {
        try {
            TrafficStats.setThreadStatsTag(155648);
        } catch (Throwable th) {
            a.a(th);
        }
    }
}
