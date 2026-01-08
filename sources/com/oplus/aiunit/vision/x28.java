package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimationScrollerParameter.kt */
/* loaded from: classes10.dex */
public final class x28 {

    /* renamed from: a  reason: collision with root package name */
    public final Interpolator f11944a;
    public final float b = 4.2f;

    public x28(PathInterpolator pathInterpolator) {
        Intrinsics.checkNotNullParameter(pathInterpolator, "interpolator");
        this.f11944a = pathInterpolator;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x28)) {
            return false;
        }
        x28 x28 = (x28) obj;
        if (Intrinsics.areEqual(this.f11944a, x28.f11944a) && Float.compare(this.b, x28.b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.f11944a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlingZoomParameter(interpolator=");
        sb.append(this.f11944a);
        sb.append(", velocityRatio=");
        return tue.b(sb, this.b, ')');
    }
}
