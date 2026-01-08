package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimationScrollerParameter.kt */
/* loaded from: classes10.dex */
public final class dhj {

    /* renamed from: a  reason: collision with root package name */
    public final Interpolator f3278a;
    public final long b = 300;

    public dhj(Interpolator interpolator) {
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        this.f3278a = interpolator;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dhj)) {
            return false;
        }
        dhj dhj = (dhj) obj;
        if (Intrinsics.areEqual(this.f3278a, dhj.f3278a) && this.b == dhj.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f3278a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScrollerParameter(interpolator=");
        sb.append(this.f3278a);
        sb.append(", duration=");
        return mu7.a(sb, this.b, ')');
    }
}
