package com.oplus.aiunit.vision;

/* compiled from: FrameCacheStrategy.kt */
/* loaded from: classes9.dex */
public final class z58 {

    /* renamed from: a  reason: collision with root package name */
    public final int f12849a;
    public final int b;
    public final long c;

    public z58() {
        this(0);
    }

    public final boolean equals(Object obj) {
        z58 z58;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof z58) && this.f12849a == (z58 = (z58) obj).f12849a && this.b == z58.b && this.c == z58.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + l65.a(this.b, Integer.hashCode(this.f12849a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FrameCacheStrategy(maxSingleSize=");
        sb.append(this.f12849a);
        sb.append(", maxCacheSize=");
        sb.append(this.b);
        sb.append(", maxGpuSize=");
        return mu7.a(sb, this.c, ')');
    }

    public z58(int i) {
        this.f12849a = 2;
        this.b = 4;
        this.c = (long) (((float) 200) * fsc.f4264a);
    }
}
