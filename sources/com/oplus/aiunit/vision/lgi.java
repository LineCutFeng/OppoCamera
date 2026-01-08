package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkInfo.kt */
/* loaded from: classes9.dex */
public final class lgi {

    /* renamed from: a  reason: collision with root package name */
    public final zrn f6758a;
    public final npn b;
    public final tpn c;

    public lgi() {
        this(null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lgi)) {
            return false;
        }
        lgi lgi = (lgi) obj;
        if (Intrinsics.areEqual(this.f6758a, lgi.f6758a) && Intrinsics.areEqual(this.b, lgi.b) && Intrinsics.areEqual(this.c, lgi.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 0;
        zrn zrn = this.f6758a;
        if (zrn == null) {
            i = 0;
        } else {
            i = zrn.hashCode();
        }
        int i4 = i * 31;
        npn npn = this.b;
        if (npn == null) {
            i2 = 0;
        } else {
            i2 = npn.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        tpn tpn = this.c;
        if (tpn != null) {
            i3 = tpn.hashCode();
        }
        return i5 + i3;
    }

    public final String toString() {
        return "RealmeWatermarkInfo(filter=" + this.f6758a + ", colorInfo=" + this.b + ", directorFilterInfo=" + this.c + ')';
    }

    public /* synthetic */ lgi(zrn zrn, int i) {
        this((i & 1) != 0 ? null : zrn, null, null);
    }

    public lgi(zrn zrn, npn npn, tpn tpn) {
        this.f6758a = zrn;
        this.b = npn;
        this.c = tpn;
    }
}
