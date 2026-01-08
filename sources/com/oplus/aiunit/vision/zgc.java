package com.oplus.aiunit.vision;

import android.graphics.PointF;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MatrixRotateStep.kt */
/* loaded from: classes10.dex */
public final class zgc implements ahc {

    /* renamed from: a  reason: collision with root package name */
    public final PointF f12989a;
    public final float b;
    public final boolean c = true;

    public zgc(PointF pointF, float f) {
        Intrinsics.checkNotNullParameter(pointF, "centerPointPercentage");
        this.f12989a = pointF;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zgc)) {
            return false;
        }
        zgc zgc = (zgc) obj;
        if (Intrinsics.areEqual(this.f12989a, zgc.f12989a) && Float.compare(this.b, zgc.b) == 0 && this.c == zgc.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ym4.a(this.b, this.f12989a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MatrixRotateStep(centerPointPercentage=");
        sb.append(this.f12989a);
        sb.append(", angle=");
        sb.append(this.b);
        sb.append(", isPercentagePoint=");
        return lg2.c(sb, this.c, ')');
    }
}
