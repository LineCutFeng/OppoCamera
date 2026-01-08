package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoTileAdapter.kt */
/* loaded from: classes8.dex */
public final class plc {

    /* renamed from: a  reason: collision with root package name */
    public final fue f8553a;
    public final long b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public plc(fue fue, long j, int i, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(fue, "path");
        this.f8553a = fue;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    public final boolean a() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof plc)) {
            return false;
        }
        plc plc = (plc) obj;
        if (Intrinsics.areEqual(this.f8553a, plc.f8553a) && this.b == plc.b && this.c == plc.c && this.d == plc.d && this.e == plc.e && this.f == plc.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + rd5.a(this.e, rd5.a(this.d, l65.a(this.c, u8b.a(this.b, this.f8553a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaInfo(path=");
        sb.append(this.f8553a);
        sb.append(", dateModifiedInSec=");
        sb.append(this.b);
        sb.append(", orientation=");
        sb.append(this.c);
        sb.append(", isSupportLossLessCache=");
        sb.append(this.d);
        sb.append(", isSupportAlphaChannel=");
        sb.append(this.e);
        sb.append(", isHdrPhoto=");
        return lg2.c(sb, this.f, ')');
    }
}
