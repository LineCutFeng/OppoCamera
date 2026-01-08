package com.oplus.aiunit.vision;

import android.app.ActivityManager;
import org.apache.commons.io.FileUtils;

/* compiled from: LowMemUtils.java */
/* loaded from: classes9.dex */
public final class v1c {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f11066a = true;
    public static long b = 4294967296L;
    public static boolean c = false;
    public static boolean d = false;
    public static boolean e = false;
    public static boolean f = false;
    public static boolean g = false;

    public static void a() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ActivityManager.MemoryInfo c2 = tt.c();
        long j = c2.totalMem;
        b = j;
        boolean z5 = true;
        if (j <= 4294967296L) {
            z = true;
        } else {
            z = false;
        }
        e = z;
        if (j <= 2147483648L) {
            z2 = true;
        } else {
            z2 = false;
        }
        c = z2;
        if (j > FileUtils.ONE_GB) {
            z3 = true;
        } else {
            z3 = false;
        }
        d = z3;
        if (j < 6442450944L) {
            z4 = true;
        } else {
            z4 = false;
        }
        f = z4;
        if (j >= 12884901888L) {
            z5 = false;
        }
        g = z5;
        StringBuilder sb = new StringBuilder("initMemConfig, totalMem: ");
        sb.append(c2.totalMem);
        sb.append(", sIsLowMem: ");
        sb.append(c);
        sb.append(", sIsAllowBackupCache: ");
        mz4.c(sb, d, "LowMenUtils");
    }

    public static synchronized boolean b() {
        boolean z;
        synchronized (v1c.class) {
            if (f11066a) {
                a();
                f11066a = false;
            }
            z = e;
        }
        return z;
    }
}
