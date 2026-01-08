package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ISidePaneAnimation.kt */
/* loaded from: classes8.dex */
public final class ilk {
    public static final ilk h = new ilk(0);

    /* renamed from: a  reason: collision with root package name */
    public final int f5545a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final SidePaneState g;

    public ilk() {
        this(0);
    }

    public final boolean equals(Object obj) {
        ilk ilk;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ilk) && this.f5545a == (ilk = (ilk) obj).f5545a && this.b == ilk.b && this.c == ilk.c && this.d == ilk.d && this.e == ilk.e && this.f == ilk.f && this.g == ilk.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.g.hashCode() + l65.a(this.f, l65.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f5545a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "SidePaneAnimationConfig(currentSpanCount=" + this.f5545a + ", nextSpanCount=" + this.b + ", currentItemWidth=" + this.c + ", nextItemWidth=" + this.d + ", slideWidth=" + this.e + ", gapWidth=" + this.f + ", newState=" + this.g + ')';
    }

    public ilk(int i, int i2, int i3, int i4, int i5, int i6, SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        this.f5545a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = sidePaneState;
    }

    public /* synthetic */ ilk(int i) {
        this(0, 0, 0, 0, 0, 0, SidePaneState.GONE);
    }
}
