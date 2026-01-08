package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimationScrollerParameter.kt */
/* loaded from: classes10.dex */
public final class gy0 {

    /* renamed from: a  reason: collision with root package name */
    public final ms5 f4836a;
    public final odj b;
    public final x28 c;

    public gy0() {
        this(null, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gy0)) {
            return false;
        }
        gy0 gy0 = (gy0) obj;
        if (Intrinsics.areEqual(this.f4836a, gy0.f4836a) && Intrinsics.areEqual(this.b, gy0.b) && Intrinsics.areEqual(this.c, gy0.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 0;
        ms5 ms5 = this.f4836a;
        if (ms5 == null) {
            i = 0;
        } else {
            i = ms5.hashCode();
        }
        int i4 = i * 31;
        odj odj = this.b;
        if (odj == null) {
            i2 = 0;
        } else {
            i2 = odj.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        x28 x28 = this.c;
        if (x28 != null) {
            i3 = x28.hashCode();
        }
        return i5 + i3;
    }

    public final String toString() {
        return "AnimationScrollerParameter(doubleTapEventParameter=" + this.f4836a + ", scaleRotateParameter=" + this.b + ", flingZoomParameter=" + this.c + ')';
    }

    public gy0(ms5 ms5, odj odj, x28 x28) {
        this.f4836a = ms5;
        this.b = odj;
        this.c = x28;
    }
}
