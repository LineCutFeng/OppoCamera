package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreviewVM.kt */
/* loaded from: classes10.dex */
public final class dni {

    /* renamed from: a  reason: collision with root package name */
    public final RectF f3344a;
    public final boolean b;

    public dni(RectF rectF, boolean z) {
        Intrinsics.checkNotNullParameter(rectF, "region");
        this.f3344a = rectF;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dni)) {
            return false;
        }
        dni dni = (dni) obj;
        if (Intrinsics.areEqual(this.f3344a, dni.f3344a) && this.b == dni.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f3344a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RegionClipAnimationState(region=");
        sb.append(this.f3344a);
        sb.append(", isReverse=");
        return lg2.c(sb, this.b, ')');
    }
}
