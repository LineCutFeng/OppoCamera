package com.oplus.aiunit.vision;

import androidx.annotation.IntRange;

/* compiled from: HwbPool.kt */
/* loaded from: classes9.dex */
public final class r1a {

    /* renamed from: a  reason: collision with root package name */
    public final int f9237a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public /* synthetic */ r1a(int i, int i2, int i3) {
        this(i, i2, i3, 1, 768);
    }

    public final boolean equals(Object obj) {
        r1a r1a;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof r1a) && this.f9237a == (r1a = (r1a) obj).f9237a && this.b == r1a.b && this.c == r1a.c && this.d == r1a.d && this.e == r1a.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f9237a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HwbKey(width=");
        sb.append(this.f9237a);
        sb.append(", height=");
        sb.append(this.b);
        sb.append(", format=");
        sb.append(this.c);
        sb.append(", layers=");
        sb.append(this.d);
        sb.append(", usage=");
        return mu7.a(sb, this.e, ')');
    }

    public r1a(int i, int i2, int i3, @IntRange(from = 1) int i4, long j) {
        this.f9237a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }
}
