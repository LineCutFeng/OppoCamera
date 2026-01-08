package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: TrackType.kt */
/* loaded from: classes11.dex */
public final class bom {

    /* renamed from: a  reason: collision with root package name */
    public final int f2458a;
    public final String b;

    public bom(int i, String str) {
        Intrinsics.checkParameterIsNotNull(str, "systemProperty");
        this.f2458a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        bom bom;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bom) || this.f2458a != (bom = (bom) obj).f2458a || !Intrinsics.areEqual(this.b, bom.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.f2458a) * 31;
        String str = this.b;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return hashCode + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackTypeBean(trackType=");
        sb.append(this.f2458a);
        sb.append(", systemProperty=");
        return vdo.a(sb, this.b, ")");
    }
}
