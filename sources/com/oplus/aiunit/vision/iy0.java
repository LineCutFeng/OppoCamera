package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.zw0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreviewAnimationProperties.kt */
/* loaded from: classes9.dex */
public final class iy0 {

    /* renamed from: a  reason: collision with root package name */
    public final zw0 f5674a;

    public iy0(zw0 zw0) {
        Intrinsics.checkNotNullParameter(zw0, "currentOperation");
        this.f5674a = zw0;
    }

    public final boolean a() {
        return !Intrinsics.areEqual(this.f5674a, zw0.g.h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof iy0) && Intrinsics.areEqual(this.f5674a, ((iy0) obj).f5674a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5674a.hashCode();
    }

    public final String toString() {
        return "AnimationState(currentOperation=" + this.f5674a + ')';
    }
}
