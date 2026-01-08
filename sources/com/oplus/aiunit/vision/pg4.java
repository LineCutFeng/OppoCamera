package com.oplus.aiunit.vision;

/* compiled from: CollageSolutionSizeRes.kt */
/* loaded from: classes8.dex */
public final class pg4 {
    public static final pg4 c = new pg4(0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f8493a;
    public final int b;

    public pg4(int i, int i2) {
        this.f8493a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        pg4 pg4;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof pg4) && this.f8493a == (pg4 = (pg4) obj).f8493a && this.b == pg4.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f8493a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CollageSolutionSizeRes(widthDimenResId=");
        sb.append(this.f8493a);
        sb.append(", heightDimenResId=");
        return kj1.a(sb, this.b, ')');
    }
}
