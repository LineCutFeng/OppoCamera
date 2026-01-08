package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.view.animation.Interpolator;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MaskAnimationData.kt */
/* loaded from: classes9.dex */
public final class v9c {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f11152a;
    public final Bitmap b;
    public final long c = 800;
    public final Interpolator d;

    public v9c(Bitmap bitmap, Bitmap bitmap2, COUIOutEaseInterpolator cOUIOutEaseInterpolator) {
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "dstBitmap");
        Intrinsics.checkNotNullParameter(cOUIOutEaseInterpolator, "interpolator");
        this.f11152a = bitmap;
        this.b = bitmap2;
        this.d = cOUIOutEaseInterpolator;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v9c)) {
            return false;
        }
        v9c v9c = (v9c) obj;
        if (Intrinsics.areEqual(this.f11152a, v9c.f11152a) && Intrinsics.areEqual(this.b, v9c.b) && this.c == v9c.c && Intrinsics.areEqual(this.d, v9c.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + u8b.a(this.c, mi.a(this.b, this.f11152a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "MaskAnimationData(srcBitmap=" + this.f11152a + ", dstBitmap=" + this.b + ", duration=" + this.c + ", interpolator=" + this.d + ')';
    }
}
