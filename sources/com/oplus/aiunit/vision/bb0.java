package com.oplus.aiunit.vision;

/* compiled from: AihdTrackEntry.kt */
/* loaded from: classes10.dex */
public final class bb0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f2287a;
    public final int b = 1;
    public final int c;
    public final int d;
    public final long e;
    public final int f;
    public final boolean g;
    public final int h;

    public bb0(int i, int i2, int i3, long j, int i4, boolean z, int i5) {
        this.f2287a = i;
        this.c = i2;
        this.d = i3;
        this.e = j;
        this.f = i4;
        this.g = z;
        this.h = i5;
    }

    public final boolean equals(Object obj) {
        bb0 bb0;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof bb0) && this.f2287a == (bb0 = (bb0) obj).f2287a && this.b == bb0.b && this.c == bb0.c && this.d == bb0.d && this.e == bb0.e && this.f == bb0.f && this.g == bb0.g && this.h == bb0.h) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + rd5.a(this.g, l65.a(this.f, u8b.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f2287a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AihdTrackEntry(resultType=");
        sb.append(this.f2287a);
        sb.append(", enterType=");
        sb.append(this.b);
        sb.append(", errorCode=");
        sb.append(this.c);
        sb.append(", refusedType=");
        sb.append(this.d);
        sb.append(", costTime=");
        sb.append(this.e);
        sb.append(", downScale=");
        sb.append(this.f);
        sb.append(", isFromCamera=");
        sb.append(this.g);
        sb.append(", telephoto=");
        return kj1.a(sb, this.h, ')');
    }
}
