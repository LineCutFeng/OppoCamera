package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimationScrollerParameter.kt */
/* loaded from: classes10.dex */
public final class ms5 {

    /* renamed from: a  reason: collision with root package name */
    public final dhj f7312a;
    public final dhj b;

    public ms5(dhj dhj, dhj dhj2) {
        Intrinsics.checkNotNullParameter(dhj, "scaleParameter");
        Intrinsics.checkNotNullParameter(dhj2, "translateParameter");
        this.f7312a = dhj;
        this.b = dhj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ms5)) {
            return false;
        }
        ms5 ms5 = (ms5) obj;
        if (Intrinsics.areEqual(this.f7312a, ms5.f7312a) && Intrinsics.areEqual(this.b, ms5.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f7312a.hashCode() * 31);
    }

    public final String toString() {
        return "DoubleTapParameter(scaleParameter=" + this.f7312a + ", translateParameter=" + this.b + ')';
    }
}
