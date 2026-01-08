package com.oplus.aiunit.vision;

import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: CloudClientLogQpsInterceptor.java */
/* loaded from: classes6.dex */
public final class he3 extends ie3 {
    public static volatile CopyOnWriteArrayList<Long> e = new CopyOnWriteArrayList<>();

    @Override // com.oplus.aiunit.vision.ie3
    public final int d() {
        if (tsb.e == null || tsb.e.clientLogQps == null) {
            return 0;
        }
        return tsb.e.clientLogQps.count;
    }

    @Override // com.oplus.aiunit.vision.ie3
    public final long e() {
        if (tsb.e == null || tsb.e.clientLogQps == null) {
            return 0;
        }
        return tsb.e.clientLogQps.time;
    }

    @Override // com.oplus.aiunit.vision.ie3
    public final String f() {
        return "Interceptor.LogQps";
    }

    @Override // com.oplus.aiunit.vision.ie3
    public final CopyOnWriteArrayList<Long> g() {
        return e;
    }
}
