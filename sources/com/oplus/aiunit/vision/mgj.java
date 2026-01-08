package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScreenShotWrapper.kt */
/* loaded from: classes6.dex */
public final class mgj {

    /* renamed from: a  reason: collision with root package name */
    public final HardwareBuffer f7179a;
    public final ColorSpace b;

    public mgj(HardwareBuffer hardwareBuffer, ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
        this.f7179a = hardwareBuffer;
        this.b = colorSpace;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mgj)) {
            return false;
        }
        mgj mgj = (mgj) obj;
        if (Intrinsics.areEqual(this.f7179a, mgj.f7179a) && Intrinsics.areEqual(this.b, mgj.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f7179a.hashCode() * 31;
        ColorSpace colorSpace = this.b;
        if (colorSpace == null) {
            i = 0;
        } else {
            i = colorSpace.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        return "ScreenShotResult(hardwareBuffer=" + this.f7179a + ", colorSpace=" + this.b + ')';
    }
}
