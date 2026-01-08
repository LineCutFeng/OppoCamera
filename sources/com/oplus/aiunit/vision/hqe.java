package com.oplus.aiunit.vision;

/* compiled from: PagingConfig.kt */
/* loaded from: classes9.dex */
public final class hqe {

    /* renamed from: a  reason: collision with root package name */
    public final int f5178a;
    public final int b;
    public final int c;
    public final int d;

    public hqe() {
        this(0);
    }

    public final boolean equals(Object obj) {
        hqe hqe;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof hqe) && this.f5178a == (hqe = (hqe) obj).f5178a && this.b == hqe.b && this.c == hqe.c && this.d == hqe.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f5178a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PagingConfig(windowSize=");
        sb.append(this.f5178a);
        sb.append(", activeSize=");
        sb.append(this.b);
        sb.append(", cacheSize=");
        sb.append(this.c);
        sb.append(", maxLoadCount=");
        return kj1.a(sb, this.d, ')');
    }

    public /* synthetic */ hqe(int i) {
        this(256, 512, 1024, 256);
    }

    public hqe(int i, int i2, int i3, int i4) {
        this.f5178a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }
}
