package com.oplus.aiunit.vision;

import android.content.Context;

/* compiled from: TrackExceptionCollector.java */
/* loaded from: classes6.dex */
public final class rmm {

    /* renamed from: a  reason: collision with root package name */
    public final long f9539a;
    public gd7 b;

    public rmm(long j, Context context) {
        if (yfj.b == null) {
            yfj.b = context.getApplicationContext();
        }
        this.f9539a = j;
    }

    public final void a(IExceptionProcess iExceptionProcess) {
        this.b = new gd7(this.f9539a, iExceptionProcess);
        if (ad7.g == null) {
            synchronized (ad7.class) {
                if (ad7.g == null) {
                    ad7.g = new ad7();
                }
            }
        }
        ad7 ad7 = ad7.g;
        synchronized (ad7) {
            ad7.c.add(this);
        }
    }
}
