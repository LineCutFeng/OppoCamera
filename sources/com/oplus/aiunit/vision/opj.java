package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: SecurityStatus.kt */
/* loaded from: classes10.dex */
public final class opj {

    /* renamed from: a  reason: collision with root package name */
    public final dxh f8156a;
    public final dxh b;
    public final cn4 c;
    public final cn4 d;

    public opj(dxh dxh, dxh dxh2, cn4 cn4, cn4 cn42) {
        Intrinsics.checkNotNullParameter(dxh, "locationStatus");
        Intrinsics.checkNotNullParameter(dxh2, "shotInfoStatus");
        Intrinsics.checkNotNullParameter(cn4, "imageFormatStatus");
        Intrinsics.checkNotNullParameter(cn42, "videoFormatStatus");
        this.f8156a = dxh;
        this.b = dxh2;
        this.c = cn4;
        this.d = cn42;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof opj)) {
            return false;
        }
        opj opj = (opj) obj;
        if (Intrinsics.areEqual(this.f8156a, opj.f8156a) && Intrinsics.areEqual(this.b, opj.b) && Intrinsics.areEqual(this.c, opj.c) && Intrinsics.areEqual(this.d, opj.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        return this.d.hashCode() + ((hashCode2 + ((hashCode + (this.f8156a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SecurityStatus(locationStatus=" + this.f8156a + ", shotInfoStatus=" + this.b + ", imageFormatStatus=" + this.c + ", videoFormatStatus=" + this.d + ')';
    }
}
