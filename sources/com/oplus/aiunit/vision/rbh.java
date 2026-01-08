package com.oplus.aiunit.vision;

import android.os.SystemClock;
import com.heytap.httpdns.dnsList.AddressInfo;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PlaybackClock.kt */
/* loaded from: classes8.dex */
public final class rbh {

    /* renamed from: a  reason: collision with root package name */
    public ehm f9360a;
    public boolean c;
    public ehm b = hhm.b(0);
    public ghm d = hhm.b(0);

    public final ehm a() {
        if (this.c) {
            return this.b;
        }
        if (this.f9360a == null) {
            c();
        }
        ghm b = hhm.b(SystemClock.elapsedRealtimeNanos());
        ehm ehm = this.f9360a;
        if (ehm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startTime");
            ehm = null;
        }
        ehm m = b.m(ehm);
        this.b = m;
        return m;
    }

    public final void b() {
        if (!this.c) {
            this.d = hhm.b(SystemClock.elapsedRealtimeNanos());
            this.c = true;
        }
    }

    public final void c() {
        this.f9360a = hhm.b(SystemClock.elapsedRealtimeNanos());
        this.c = false;
        this.b = hhm.b(0);
    }

    public final void d(ehm ehm) {
        Intrinsics.checkNotNullParameter(ehm, AddressInfo.COLUMN_TIMESTAMP);
        this.f9360a = hhm.b(SystemClock.elapsedRealtimeNanos()).m(ehm);
    }

    public final void e() {
        if (this.c) {
            ehm m = hhm.b(SystemClock.elapsedRealtimeNanos()).m(this.d);
            ehm ehm = this.f9360a;
            if (ehm == null) {
                Intrinsics.throwUninitializedPropertyAccessException("startTime");
                ehm = null;
            }
            this.f9360a = ehm.m2(m);
            this.c = false;
        }
    }
}
