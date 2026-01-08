package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PlaybackClip.kt */
/* loaded from: classes8.dex */
public final class qbh implements lc3 {

    /* renamed from: a  reason: collision with root package name */
    public final int f8904a;
    public final int b;
    public final ehm c;
    public final ehm d;

    public qbh(int i, int i2, ghm ghm, ehm ehm) {
        Intrinsics.checkNotNullParameter(ghm, "startPosition");
        Intrinsics.checkNotNullParameter(ehm, "endPosition");
        this.f8904a = i;
        this.b = i2;
        this.c = ghm;
        this.d = ehm;
    }

    @Override // com.oplus.aiunit.vision.lc3
    public final ehm a() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.lc3
    public final int b() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.lc3
    public final ehm c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        qbh qbh;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof qbh) && this.f8904a == (qbh = (qbh) obj).f8904a && this.b == qbh.b && Intrinsics.areEqual(this.c, qbh.c) && Intrinsics.areEqual(this.d, qbh.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = l65.a(this.b, Integer.hashCode(this.f8904a) * 31, 31);
        return this.d.hashCode() + ((this.c.hashCode() + a2) * 31);
    }

    public final String toString() {
        return "PlaybackClip(index=" + this.f8904a + ", assetIndex=" + this.b + ", startPosition=" + this.c + ", endPosition=" + this.d + ")";
    }
}
