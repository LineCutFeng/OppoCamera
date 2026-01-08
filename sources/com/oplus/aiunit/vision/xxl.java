package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: TextSwipeData.kt */
/* loaded from: classes5.dex */
public final class xxl {

    /* renamed from: a  reason: collision with root package name */
    public final int f12316a;
    public final int b;
    public final int c;
    public final int d;
    public final nxl e;
    public final nxl f;

    public xxl(int i, int i2, int i3, int i4, nxl nxl, nxl nxl2) {
        Intrinsics.checkNotNullParameter(nxl, "startTextPointData");
        Intrinsics.checkNotNullParameter(nxl2, "endTextPointData");
        this.f12316a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = nxl;
        this.f = nxl2;
    }

    public final boolean equals(Object obj) {
        xxl xxl;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof xxl) && this.f12316a == (xxl = (xxl) obj).f12316a && this.b == xxl.b && this.c == xxl.c && this.d == xxl.d && Intrinsics.areEqual(this.e, xxl.e) && Intrinsics.areEqual(this.f, xxl.f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f12316a) * 31, 31), 31), 31);
        return this.f.hashCode() + ((this.e.hashCode() + a2) * 31);
    }

    public final String toString() {
        return "TextSwipeData(startLine=" + this.f12316a + ", endLine=" + this.b + ", startText=" + this.c + ", endText=" + this.d + ", startTextPointData=" + this.e + ", endTextPointData=" + this.f + ')';
    }
}
