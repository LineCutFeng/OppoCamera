package com.oplus.aiunit.vision;

import android.content.Context;

/* compiled from: TrackExceptionCollector.java */
/* loaded from: classes11.dex */
public final class qmm {

    /* renamed from: a  reason: collision with root package name */
    public final long f9065a;
    public fd7 b;

    public qmm(long j, Context context) {
        if (xzb.f12334a == null) {
            xzb.f12334a = context;
        }
        this.f9065a = j;
    }

    public final void a(v9a v9a) {
        this.b = new fd7(this.f9065a, v9a);
        if (zc7.g == null) {
            synchronized (zc7.class) {
                if (zc7.g == null) {
                    zc7.g = new zc7();
                }
            }
        }
        zc7 zc7 = zc7.g;
        synchronized (zc7) {
            zc7.c.add(this);
        }
    }
}
