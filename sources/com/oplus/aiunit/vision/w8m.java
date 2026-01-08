package com.oplus.aiunit.vision;

/* compiled from: TileParams.kt */
/* loaded from: classes9.dex */
public final class w8m {

    /* renamed from: a  reason: collision with root package name */
    public final int f11604a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;

    public w8m(int i, int i2, int i3, int i4, int i5, boolean z) {
        this.f11604a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        w8m w8m;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof w8m) && this.f11604a == (w8m = (w8m) obj).f11604a && this.b == w8m.b && this.c == w8m.c && this.d == w8m.d && this.e == w8m.e && this.f == w8m.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + l65.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f11604a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TileParams(x=");
        sb.append(this.f11604a);
        sb.append(", y=");
        sb.append(this.b);
        sb.append(", level=");
        sb.append(this.c);
        sb.append(", width=");
        sb.append(this.d);
        sb.append(", height=");
        sb.append(this.e);
        sb.append(", isWCGOpen=");
        return lg2.c(sb, this.f, ')');
    }
}
