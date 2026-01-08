package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuDefinition.kt */
/* loaded from: classes8.dex */
public final class axc {

    /* renamed from: a  reason: collision with root package name */
    public final int f2131a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public final boolean e = true;
    public final ywc f;

    public axc(int i, long j, boolean z, boolean z2, ywc ywc) {
        this.f2131a = i;
        this.b = j;
        this.c = z;
        this.d = z2;
        this.f = ywc;
    }

    public final boolean equals(Object obj) {
        axc axc;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof axc) && this.f2131a == (axc = (axc) obj).f2131a && this.b == axc.b && this.c == axc.c && this.d == axc.d && this.e == axc.e && Intrinsics.areEqual(this.f, axc.f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = rd5.a(this.e, rd5.a(this.d, rd5.a(this.c, u8b.a(this.b, Integer.hashCode(this.f2131a) * 31, 31), 31), 31), 31);
        ywc ywc = this.f;
        if (ywc == null) {
            i = 0;
        } else {
            i = ywc.hashCode();
        }
        return a2 + i;
    }

    public final String toString() {
        return "MenuItemInfo(action=" + this.f2131a + ", supportOperation=" + this.b + ", isCheckable=" + this.c + ", shouldShowNewTip=" + this.d + ", isNeverUsedByUser=" + this.e + ", menuIcon=" + this.f + ')';
    }
}
