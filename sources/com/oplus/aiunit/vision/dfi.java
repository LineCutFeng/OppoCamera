package com.oplus.aiunit.vision;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;

/* compiled from: RatioOption.kt */
/* loaded from: classes11.dex */
public final class dfi {

    /* renamed from: a  reason: collision with root package name */
    public final int f3248a;
    public final float b;
    public final int c;
    public final int d;

    public dfi(float f, int i, @StringRes int i2, @DrawableRes int i3) {
        this.f3248a = i;
        this.b = f;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        dfi dfi;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof dfi) && this.f3248a == (dfi = (dfi) obj).f3248a && Float.compare(this.b, dfi.b) == 0 && this.c == dfi.c && this.d == dfi.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + l65.a(this.c, ym4.a(this.b, Integer.hashCode(this.f3248a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RatioOption(ratioId=");
        sb.append(this.f3248a);
        sb.append(", ratioValue=");
        sb.append(this.b);
        sb.append(", ratioNameRes=");
        sb.append(this.c);
        sb.append(", iconRes=");
        return kj1.a(sb, this.d, ')');
    }
}
