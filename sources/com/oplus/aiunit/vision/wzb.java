package com.oplus.aiunit.vision;

import android.os.SystemClock;

/* compiled from: LogTime.java */
/* loaded from: classes5.dex */
public final class wzb {

    /* renamed from: a  reason: collision with root package name */
    public static final double f11915a = 1.0d / Math.pow(10.0d, 6.0d);
    public static final /* synthetic */ int b = 0;

    public static double a(long j) {
        return ((double) (SystemClock.elapsedRealtimeNanos() - j)) * f11915a;
    }
}
