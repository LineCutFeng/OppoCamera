package com.oplus.aiunit.vision;

/* compiled from: EliminateIntroductionBuilder.kt */
/* loaded from: classes10.dex */
public final class f17 {

    /* renamed from: a  reason: collision with root package name */
    public final int f3923a;
    public final int b;
    public final int c;
    public final int d;
    public boolean e;

    public f17() {
        this(0, 0, 0, 0, false);
    }

    public final boolean equals(Object obj) {
        f17 f17;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof f17) && this.f3923a == (f17 = (f17) obj).f3923a && this.b == f17.b && this.c == f17.c && this.d == f17.d && this.e == f17.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f3923a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EliminateIntroductionViewData(titleResID=");
        sb.append(this.f3923a);
        sb.append(", descriptionResID=");
        sb.append(this.b);
        sb.append(", rawResId=");
        sb.append(this.c);
        sb.append(", iconResId=");
        sb.append(this.d);
        sb.append(", needPlayAnim=");
        return lg2.c(sb, this.e, ')');
    }

    public f17(int i, int i2, int i3, int i4, boolean z) {
        this.f3923a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = z;
    }
}
