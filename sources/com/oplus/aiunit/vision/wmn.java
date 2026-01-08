package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseHdrImageDrawableSession.kt */
/* loaded from: classes9.dex */
public final class wmn {

    /* renamed from: a  reason: collision with root package name */
    public final ux6 f11769a;
    public boolean b;

    public wmn() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof wmn) && Intrinsics.areEqual(this.f11769a, ((wmn) obj).f11769a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f11769a.hashCode();
    }

    public final String toString() {
        return "ViewTransformData(edrParams=" + this.f11769a + ')';
    }

    public wmn(int i) {
        ux6 ux6 = new ux6(0);
        Intrinsics.checkNotNullParameter(ux6, "edrParams");
        this.f11769a = ux6;
    }
}
