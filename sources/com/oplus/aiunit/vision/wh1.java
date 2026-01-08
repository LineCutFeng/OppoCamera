package com.oplus.aiunit.vision;

/* compiled from: AvResolution.kt */
/* loaded from: classes9.dex */
public final class wh1 {
    public static final wh1 d = new wh1(4096, 4096, 8);
    public static final wh1 e = new wh1(4096, 4096, 8);

    /* renamed from: a  reason: collision with root package name */
    public final int f11692a;
    public final int b;
    public final int c;

    public /* synthetic */ wh1(int i, int i2) {
        this(i, i2, 8);
    }

    public final boolean equals(Object obj) {
        wh1 wh1;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof wh1) && this.f11692a == (wh1 = (wh1) obj).f11692a && this.b == wh1.b && this.c == wh1.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l65.a(this.b, Integer.hashCode(this.f11692a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AvResolution(width=");
        sb.append(this.f11692a);
        sb.append(", height=");
        sb.append(this.b);
        sb.append(", depth=");
        return kj1.a(sb, this.c, ')');
    }

    public wh1(int i, int i2, int i3) {
        this.f11692a = i;
        this.b = i2;
        this.c = i3;
    }
}
