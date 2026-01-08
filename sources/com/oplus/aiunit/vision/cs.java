package com.oplus.aiunit.vision;

import android.os.SystemClock;

/* compiled from: AcTimeSyncInterceptor.java */
/* loaded from: classes6.dex */
public final class cs extends wq {

    /* renamed from: a  reason: collision with root package name */
    public static volatile long f2965a = Long.MAX_VALUE;
    public static volatile long b = 0;
    public static volatile long c = 0;
    public static volatile boolean d = false;

    public static synchronized long a() {
        synchronized (cs.class) {
            if (!d) {
                s58.E("AcIntercept.TimeSync", "CloudTimeSyncInterceptor return localTime");
                return System.currentTimeMillis();
            }
            return b + SystemClock.elapsedRealtime();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0091  */
    @Override // okhttp3.Interceptor
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final okhttp3.Response intercept(okhttp3.Interceptor.Chain r13) {
        /*
        // Method dump skipped, instructions count: 267
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cs.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }
}
