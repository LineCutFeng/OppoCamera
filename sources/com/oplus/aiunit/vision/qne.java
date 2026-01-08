package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: EliminateMaskFilter.kt */
/* loaded from: classes10.dex */
public final class qne {

    /* renamed from: a  reason: collision with root package name */
    public final yqj f9073a;
    public final int b;
    public final float c;

    public qne(yqj yqj, int i, float f) {
        Intrinsics.checkNotNullParameter(yqj, "segmentationLayer");
        this.f9073a = yqj;
        this.b = i;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qne)) {
            return false;
        }
        qne qne = (qne) obj;
        if (Intrinsics.areEqual(this.f9073a, qne.f9073a) && this.b == qne.b && Float.compare(this.c, qne.c) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + l65.a(this.b, this.f9073a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverlapLayer(segmentationLayer=");
        sb.append(this.f9073a);
        sb.append(", overlapArea=");
        sb.append(this.b);
        sb.append(", overlapAreaRatio=");
        return tue.b(sb, this.c, ')');
    }
}
