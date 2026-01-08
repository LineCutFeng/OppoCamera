package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIUnitModelMenuItemViewUpdater.kt */
/* loaded from: classes10.dex */
public final class q2d {

    /* renamed from: a  reason: collision with root package name */
    public final int f8788a;
    public final x1a b;

    public q2d(int i, x1a x1a) {
        Intrinsics.checkNotNullParameter(x1a, "pluginState");
        this.f8788a = i;
        this.b = x1a;
    }

    public final boolean equals(Object obj) {
        q2d q2d;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof q2d) && this.f8788a == (q2d = (q2d) obj).f8788a && Intrinsics.areEqual(this.b, q2d.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f8788a) * 31);
    }

    public final String toString() {
        return "ModelDownloadStateItem(viewId=" + this.f8788a + ", pluginState=" + this.b + ')';
    }
}
