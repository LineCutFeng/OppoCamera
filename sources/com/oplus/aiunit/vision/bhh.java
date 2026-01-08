package com.oplus.aiunit.vision;

/* compiled from: Point.kt */
/* loaded from: classes8.dex */
public final class bhh {

    /* renamed from: a  reason: collision with root package name */
    public final int f2372a;
    public final int b;

    public bhh() {
        this(0, 0);
    }

    public final boolean equals(Object obj) {
        bhh bhh;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof bhh) && this.f2372a == (bhh = (bhh) obj).f2372a && this.b == bhh.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f2372a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Point(x=");
        sb.append(this.f2372a);
        sb.append(", y=");
        return kj1.a(sb, this.b, ')');
    }

    public bhh(int i, int i2) {
        this.f2372a = i;
        this.b = i2;
    }
}
