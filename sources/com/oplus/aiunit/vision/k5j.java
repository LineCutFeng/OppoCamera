package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RotateClipConfig.kt */
/* loaded from: classes9.dex */
public final class k5j {

    /* renamed from: a  reason: collision with root package name */
    public final float f6160a;
    public final float b;
    public final int c;
    public final Function0<Boolean> d;

    public k5j(float f, float f2, int i, Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "isEditorLandscape");
        this.f6160a = f;
        this.b = f2;
        this.c = i;
        this.d = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k5j)) {
            return false;
        }
        k5j k5j = (k5j) obj;
        if (Float.compare(this.f6160a, k5j.f6160a) == 0 && Float.compare(this.b, k5j.b) == 0 && this.c == k5j.c && Intrinsics.areEqual(this.d, k5j.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + l65.a(this.c, ym4.a(this.b, Float.hashCode(this.f6160a) * 31, 31), 31);
    }

    public final String toString() {
        return "RotateClipConfig(frameLineScaleMinHeight=" + this.f6160a + ", photoViewMinimumClipWidth=" + this.b + ", clipHorizontalMargin=" + this.c + ", isEditorLandscape=" + this.d + ')';
    }
}
