package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransformVM.kt */
/* loaded from: classes10.dex */
public final class ry4 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f9689a;
    public final boolean b;
    public final Size c;

    public ry4(boolean z, Size size, boolean z2) {
        Intrinsics.checkNotNullParameter(size, "clipFrame");
        this.f9689a = z;
        this.b = z2;
        this.c = size;
    }

    public final boolean equals(Object obj) {
        ry4 ry4;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ry4) && this.f9689a == (ry4 = (ry4) obj).f9689a && this.b == ry4.b && Intrinsics.areEqual(this.c, ry4.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + rd5.a(this.b, Boolean.hashCode(this.f9689a) * 31, 31);
    }

    public final String toString() {
        return "CropOperation(shouldForceHideCapsuleBtn=" + this.f9689a + ", cropped=" + this.b + ", clipFrame=" + this.c + ')';
    }
}
