package com.oplus.aiunit.vision;

import android.graphics.PointF;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PasserbyListener.kt */
/* loaded from: classes10.dex */
public final class due {

    /* renamed from: a  reason: collision with root package name */
    public final PointF f3422a;

    public due(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "tipsPosition");
        this.f3422a = pointF;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof due) && Intrinsics.areEqual(this.f3422a, ((due) obj).f3422a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3422a.hashCode();
    }

    public final String toString() {
        return "PasserbyTips(tipsPosition=" + this.f3422a + ')';
    }
}
