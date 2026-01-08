package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoSourceInfo.kt */
/* loaded from: classes9.dex */
public final class iz4 {

    /* renamed from: a  reason: collision with root package name */
    public final Rect f5690a;

    public iz4(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.f5690a = rect;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof iz4) && Intrinsics.areEqual(this.f5690a, ((iz4) obj).f5690a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5690a.hashCode();
    }

    public final String toString() {
        return "CropVideoInfo(rect=" + this.f5690a + ')';
    }
}
