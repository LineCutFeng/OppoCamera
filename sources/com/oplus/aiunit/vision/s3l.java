package com.oplus.aiunit.vision;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ForwardingSink;
import okio.Sink;

/* compiled from: SpeedLimitRequestBody.kt */
/* loaded from: classes6.dex */
public final class s3l extends ForwardingSink {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t3l f9751a;
    public final /* synthetic */ Sink b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s3l(t3l t3l, Sink sink, Sink sink2) {
        super(sink2);
        this.f9751a = t3l;
        this.b = sink;
    }

    @Override // okio.ForwardingSink, okio.Sink
    public final void write(Buffer buffer, long j) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(buffer, "source");
        w3l w3l = this.f9751a.c;
        if (((double) 1) - w3l.c > Double.MIN_VALUE || w3l.e > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            super.write(buffer, j);
        } else {
            w3l w3l2 = this.f9751a.c;
            long j2 = w3l2.b;
            long nanoTime = System.nanoTime();
            while (true) {
                long j3 = j2 - nanoTime;
                if (j3 < 1000000000) {
                    break;
                }
                try {
                    SystemClock.sleep(j3 / 1000000);
                    j2 = w3l2.b;
                    nanoTime = System.nanoTime();
                } catch (IllegalArgumentException unused) {
                }
            }
            super.write(buffer, j);
            t3l t3l = this.f9751a;
            w3l w3l3 = t3l.c;
            long j4 = t3l.b.b;
            double d = 1.0d;
            if ((j4 > 0 && w3l3.c < 1.0d) || w3l3.e > 0) {
                long j5 = w3l3.e;
                long max = Math.max(j4, w3l3.g);
                int i = (j5 > 0 ? 1 : (j5 == 0 ? 0 : -1));
                if (i <= 0) {
                    j5 = max;
                }
                if (i <= 0) {
                    d = w3l3.c;
                }
                long j6 = (long) (((double) (j * 1000000000)) / (((double) j5) * d));
                synchronized (w3l3) {
                    w3l3.b += Math.max(j6, System.nanoTime() - w3l3.b);
                    Unit unit = Unit.INSTANCE;
                }
                long j7 = w3l3.b;
                long nanoTime2 = System.nanoTime();
                while (true) {
                    long j8 = j7 - nanoTime2;
                    if (j8 < 1000000000) {
                        break;
                    }
                    try {
                        SystemClock.sleep(j8 / 1000000);
                        j7 = w3l3.b;
                        nanoTime2 = System.nanoTime();
                    } catch (IllegalArgumentException unused2) {
                    }
                }
            }
        }
        if (this.f9751a.b.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            ((AtomicLong) this.f9751a.b.f.getValue()).getAndAdd(j);
        }
    }
}
