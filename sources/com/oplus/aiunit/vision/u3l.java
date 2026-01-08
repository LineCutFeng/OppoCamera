package com.oplus.aiunit.vision;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Source;

/* compiled from: SpeedLimitResponseBody.kt */
/* loaded from: classes6.dex */
public final class u3l extends ForwardingSource {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v3l f10636a;
    public final /* synthetic */ Source b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u3l(v3l v3l, BufferedSource bufferedSource, BufferedSource bufferedSource2) {
        super(bufferedSource2);
        this.f10636a = v3l;
        this.b = bufferedSource;
    }

    @Override // okio.ForwardingSource, okio.Source
    public final long read(Buffer buffer, long j) {
        boolean z;
        long j2;
        long j3;
        double d;
        Intrinsics.checkNotNullParameter(buffer, "sink");
        w3l w3l = this.f10636a.d;
        boolean z2 = true;
        double d2 = (double) 1;
        if (d2 - w3l.d > Double.MIN_VALUE || w3l.f > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            j3 = super.read(buffer, j);
            j2 = -1;
        } else {
            w3l w3l2 = this.f10636a.d;
            long j4 = w3l2.f11544a;
            long nanoTime = System.nanoTime();
            while (true) {
                long j5 = j4 - nanoTime;
                if (j5 < 1000000000) {
                    break;
                }
                try {
                    SystemClock.sleep(j5 / 1000000);
                    j4 = w3l2.f11544a;
                    nanoTime = System.nanoTime();
                } catch (IllegalArgumentException unused) {
                }
            }
            j3 = super.read(buffer, 8192);
            if (j3 != -1) {
                v3l v3l = this.f10636a;
                w3l w3l3 = v3l.d;
                long j6 = v3l.c.f9267a;
                if ((j6 > 0 && w3l3.d < d2) || w3l3.f > 0) {
                    long j7 = w3l3.f;
                    long max = Math.max(j6, w3l3.h);
                    int i = (j7 > 0 ? 1 : (j7 == 0 ? 0 : -1));
                    if (i <= 0) {
                        j7 = max;
                    }
                    if (i > 0) {
                        d = 1.0d;
                    } else {
                        d = w3l3.d;
                    }
                    long j8 = (long) (((double) (j3 * 1000000000)) / (((double) j7) * d));
                    synchronized (w3l3) {
                        w3l3.f11544a += Math.max(j8, System.nanoTime() - w3l3.f11544a);
                        Unit unit = Unit.INSTANCE;
                    }
                    long j9 = w3l3.f11544a;
                    long nanoTime2 = System.nanoTime();
                    while (true) {
                        long j10 = j9 - nanoTime2;
                        if (j10 < 1000000000) {
                            break;
                        }
                        try {
                            SystemClock.sleep(j10 / 1000000);
                            j9 = w3l3.f11544a;
                            nanoTime2 = System.nanoTime();
                        } catch (IllegalArgumentException unused2) {
                        }
                    }
                }
            }
            j2 = -1;
        }
        if (j3 != j2) {
            if (this.f10636a.c.j == null) {
                z2 = false;
            }
            if (z2) {
                ((AtomicLong) this.f10636a.c.e.getValue()).getAndAdd(j3);
            }
        }
        return j3;
    }
}
