package com.oplus.aiunit.vision;

/* compiled from: BorderTrackEntry.kt */
/* loaded from: classes10.dex */
public final class p92 {

    /* renamed from: a  reason: collision with root package name */
    public final int f8390a;
    public final int b;
    public final int c = 0;

    public p92(int i, int i2) {
        this.f8390a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        p92 p92;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof p92) && this.f8390a == (p92 = (p92) obj).f8390a && this.b == p92.b && this.c == p92.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l65.a(this.b, Integer.hashCode(this.f8390a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BorderTrackEntry(resultType=");
        sb.append(this.f8390a);
        sb.append(", device=");
        sb.append(this.b);
        sb.append(", borderType=");
        return kj1.a(sb, this.c, ')');
    }
}
