package com.oplus.aiunit.vision;

import java.lang.reflect.Type;

/* compiled from: RxJava2CallAdapter.java */
/* loaded from: classes3.dex */
public final class f8j<R> implements yv2<R, Object> {

    /* renamed from: a  reason: collision with root package name */
    public final Type f4039a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public f8j(Type type, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f4039a = type;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = z5;
        this.g = z6;
        this.h = z7;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0070  */
    @Override // com.oplus.aiunit.vision.yv2
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object adapt(com.oplus.aiunit.vision.xv2<R> r2) {
        /*
            r1 = this;
            boolean r0 = r1.b
            if (r0 == 0) goto L_0x000c
            com.oplus.aiunit.vision.nw2 r0 = new com.oplus.aiunit.vision.nw2
            com.oplus.aiunit.vision.pvd r2 = (com.oplus.aiunit.vision.pvd) r2
            r0.<init>(r2)
            goto L_0x0013
        L_0x000c:
            com.oplus.aiunit.vision.ow2 r0 = new com.oplus.aiunit.vision.ow2
            com.oplus.aiunit.vision.pvd r2 = (com.oplus.aiunit.vision.pvd) r2
            r0.<init>(r2)
        L_0x0013:
            boolean r2 = r1.c
            if (r2 == 0) goto L_0x001e
            com.oplus.aiunit.vision.d4j r2 = new com.oplus.aiunit.vision.d4j
            r2.<init>(r0)
        L_0x001c:
            r0 = r2
            goto L_0x0028
        L_0x001e:
            boolean r2 = r1.d
            if (r2 == 0) goto L_0x0028
            com.oplus.aiunit.vision.d92 r2 = new com.oplus.aiunit.vision.d92
            r2.<init>(r0)
            goto L_0x001c
        L_0x0028:
            boolean r2 = r1.e
            if (r2 == 0) goto L_0x0070
            io.reactivex.BackpressureStrategy r1 = io.reactivex.BackpressureStrategy.LATEST
            com.oplus.aiunit.vision.w38 r2 = new com.oplus.aiunit.vision.w38
            r2.<init>()
            int[] r0 = com.oplus.aiunit.vision.jsd.a.f6025a
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 1
            if (r1 == r0) goto L_0x0069
            r0 = 2
            if (r1 == r0) goto L_0x0063
            r0 = 3
            if (r1 == r0) goto L_0x006f
            r0 = 4
            if (r1 == r0) goto L_0x005d
            int r1 = com.oplus.aiunit.vision.v38.f11083a
            if (r1 <= 0) goto L_0x0051
            com.oplus.aiunit.vision.y38 r1 = new com.oplus.aiunit.vision.y38
            r1.<init>(r2)
            goto L_0x006e
        L_0x0051:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "bufferSize > 0 required but it was "
            java.lang.String r1 = com.oplus.aiunit.vision.bic.a(r0, r1)
            r2.<init>(r1)
            throw r2
        L_0x005d:
            com.oplus.aiunit.vision.a48 r1 = new com.oplus.aiunit.vision.a48
            r1.<init>(r2)
            goto L_0x006e
        L_0x0063:
            com.oplus.aiunit.vision.b48 r1 = new com.oplus.aiunit.vision.b48
            r1.<init>(r2)
            goto L_0x006e
        L_0x0069:
            com.oplus.aiunit.vision.z38 r1 = new com.oplus.aiunit.vision.z38
            r1.<init>(r2)
        L_0x006e:
            r2 = r1
        L_0x006f:
            return r2
        L_0x0070:
            boolean r2 = r1.f
            if (r2 == 0) goto L_0x007a
            com.oplus.aiunit.vision.usd r1 = new com.oplus.aiunit.vision.usd
            r1.<init>()
            return r1
        L_0x007a:
            boolean r2 = r1.g
            if (r2 == 0) goto L_0x0084
            com.oplus.aiunit.vision.tsd r1 = new com.oplus.aiunit.vision.tsd
            r1.<init>()
            return r1
        L_0x0084:
            boolean r1 = r1.h
            if (r1 == 0) goto L_0x008e
            com.oplus.aiunit.vision.nsd r1 = new com.oplus.aiunit.vision.nsd
            r1.<init>()
            return r1
        L_0x008e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f8j.adapt(com.oplus.aiunit.vision.xv2):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.yv2
    public final Type responseType() {
        return this.f4039a;
    }
}
