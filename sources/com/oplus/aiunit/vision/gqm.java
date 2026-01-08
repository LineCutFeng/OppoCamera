package com.oplus.aiunit.vision;

/* compiled from: TransformEntry.kt */
/* loaded from: classes10.dex */
public final class gqm {

    /* renamed from: a  reason: collision with root package name */
    public final int f4708a;
    public final int b;
    public final int c;
    public final int d;
    public int e;
    public boolean f;

    public gqm() {
        this(0, 0, 0, 0, 63);
    }

    public final float a() {
        int i = this.c;
        int i2 = this.f4708a;
        if (i == i2) {
            return 0.0f;
        }
        return ((float) this.e) / ((float) (i - i2));
    }

    public final boolean equals(Object obj) {
        gqm gqm;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof gqm) && this.f4708a == (gqm = (gqm) obj).f4708a && this.b == gqm.b && this.c == gqm.c && this.d == gqm.d && this.e == gqm.e && this.f == gqm.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + l65.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f4708a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransformEntry(defaultProgress=");
        sb.append(this.f4708a);
        sb.append(", minProgress=");
        sb.append(this.b);
        sb.append(", maxProgress=");
        sb.append(this.c);
        sb.append(", middleProgress=");
        sb.append(this.d);
        sb.append(", currentProgress=");
        sb.append(this.e);
        sb.append(", enable=");
        return lg2.c(sb, this.f, ')');
    }

    public gqm(int i, int i2, int i3, int i4, int i5) {
        boolean z = false;
        i = (i5 & 1) != 0 ? 0 : i;
        i2 = (i5 & 2) != 0 ? 0 : i2;
        i3 = (i5 & 4) != 0 ? 0 : i3;
        i4 = (i5 & 8) != 0 ? 0 : i4;
        int i6 = (i5 & 16) != 0 ? i : 0;
        z = (i5 & 32) != 0 ? true : z;
        this.f4708a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i6;
        this.f = z;
    }
}
