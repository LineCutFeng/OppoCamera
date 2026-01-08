package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COUIScrollerParameter.kt */
/* loaded from: classes10.dex */
public final class el2 {

    /* renamed from: a  reason: collision with root package name */
    public final Interpolator f3733a;
    public final int b;
    public final Interpolator c;
    public final int d;

    public el2() {
        this(null, 0, null, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof el2)) {
            return false;
        }
        el2 el2 = (el2) obj;
        if (Intrinsics.areEqual(this.f3733a, el2.f3733a) && this.b == el2.b && Intrinsics.areEqual(this.c, el2.c) && this.d == el2.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        Interpolator interpolator = this.f3733a;
        if (interpolator == null) {
            i = 0;
        } else {
            i = interpolator.hashCode();
        }
        int a2 = l65.a(this.b, i * 31, 31);
        Interpolator interpolator2 = this.c;
        if (interpolator2 != null) {
            i2 = interpolator2.hashCode();
        }
        return Integer.hashCode(this.d) + ((a2 + i2) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("COUIScrollerParameter(fastNextPageInterpolator=");
        sb.append(this.f3733a);
        sb.append(", fastNextPageDuration=");
        sb.append(this.b);
        sb.append(", slowNextPageInterpolator=");
        sb.append(this.c);
        sb.append(", slowNextPageDuration=");
        return kj1.a(sb, this.d, ')');
    }

    public el2(Interpolator interpolator, int i, Interpolator interpolator2, int i2) {
        this.f3733a = interpolator;
        this.b = i;
        this.c = interpolator2;
        this.d = i2;
    }
}
