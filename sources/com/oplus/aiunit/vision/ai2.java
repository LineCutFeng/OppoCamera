package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: BytesBufferPool.kt */
/* loaded from: classes9.dex */
public final class ai2 {

    /* renamed from: a  reason: collision with root package name */
    public int f1940a;
    public int b;
    public byte[] c;
    public boolean d;

    public ai2(int i) {
        this.c = new byte[i];
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BytesBuffer(reused=");
        sb.append(this.d);
        sb.append(", length=");
        sb.append(this.f1940a);
        sb.append(", offset=");
        sb.append(this.b);
        sb.append(", data=");
        sb.append(this.c);
        sb.append(" - ");
        return cic.a(sb, this.c.length, "})");
    }

    public ai2(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "data");
        this.f1940a = 0;
        this.b = 0;
        this.c = bArr;
    }
}
