package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: JpegParserConfig.kt */
/* loaded from: classes9.dex */
public final class ycb {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f12493a;
    public final boolean b = false;
    public final boolean c;
    public final String d;

    public ycb(String str, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.f12493a = z;
        this.c = z2;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        ycb ycb;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ycb) && this.f12493a == (ycb = (ycb) obj).f12493a && this.b == ycb.b && this.c == ycb.c && Intrinsics.areEqual(this.d, ycb.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = 1;
        boolean z = this.f12493a;
        if (z) {
            z = true;
        }
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = i2 * 31;
        boolean z2 = this.b;
        if (z2) {
            z2 = true;
        }
        int i6 = z2 ? 1 : 0;
        int i7 = z2 ? 1 : 0;
        int i8 = z2 ? 1 : 0;
        int i9 = (i5 + i6) * 31;
        boolean z3 = this.c;
        if (!z3) {
            i = z3 ? 1 : 0;
        }
        return this.d.hashCode() + ((i9 + i) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JpegParserConfig(name:");
        sb.append(this.d);
        sb.append(", onlyXmpMarker=");
        sb.append(this.f12493a);
        sb.append(", onlyMpfMarker=");
        sb.append(this.b);
        sb.append(", delayLoadSOS=");
        return lg2.c(sb, this.c, ')');
    }
}
