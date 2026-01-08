package com.oplus.aiunit.vision;

/* compiled from: RulerViewState.kt */
/* loaded from: classes10.dex */
public final class p7j {

    /* renamed from: a  reason: collision with root package name */
    public int f8373a;
    public int b;
    public int c;
    public int d;
    public int e;

    public p7j() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p7j)) {
            return false;
        }
        p7j p7j = (p7j) obj;
        if (this.f8373a == p7j.f8373a && this.b == p7j.b && this.c == p7j.c && this.d == p7j.d && this.e == p7j.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f8373a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RulerViewState(flags=");
        sb.append(this.f8373a);
        sb.append(", value=");
        sb.append(this.b);
        sb.append(", defaultValue=");
        sb.append(this.c);
        sb.append(", minValue=");
        sb.append(this.d);
        sb.append(", currentIndex=");
        return kj1.a(sb, this.e, ')');
    }

    public p7j(int i) {
        this.f8373a = 1;
        this.b = 0;
        this.c = 25;
        this.d = 0;
        this.e = 0;
    }
}
