package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ResultInfo.kt */
/* loaded from: classes10.dex */
public final class vkh {

    /* renamed from: a  reason: collision with root package name */
    public final e60 f11309a;
    public final Bitmap b;
    public final vy4 c;

    public vkh(e60 e60, Bitmap bitmap, vy4 vy4) {
        Intrinsics.checkNotNullParameter(e60, "aiIDStatus");
        this.f11309a = e60;
        this.b = bitmap;
        this.c = vy4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vkh)) {
            return false;
        }
        vkh vkh = (vkh) obj;
        if (Intrinsics.areEqual(this.f11309a, vkh.f11309a) && Intrinsics.areEqual(this.b, vkh.b) && Intrinsics.areEqual(this.c, vkh.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f11309a.hashCode() * 31;
        int i2 = 0;
        Bitmap bitmap = this.b;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int i3 = (hashCode + i) * 31;
        vy4 vy4 = this.c;
        if (vy4 != null) {
            i2 = vy4.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "PreCropResult(aiIDStatus=" + this.f11309a + ", bitmap=" + this.b + ", cropRect=" + this.c + ')';
    }
}
