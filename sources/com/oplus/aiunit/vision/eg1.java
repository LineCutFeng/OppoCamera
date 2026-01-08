package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MosaicRecord.kt */
/* loaded from: classes10.dex */
public final class eg1 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3671a;
    public final float b = 0.025f;
    public final float c = 0.03f;
    public final float d = 1.0f;
    public final MosaicStatus.BrushStyle e;
    public final float[] f;

    public eg1(boolean z, MosaicStatus.BrushStyle brushStyle, float[] fArr) {
        Intrinsics.checkNotNullParameter(brushStyle, "brushStyle");
        Intrinsics.checkNotNullParameter(fArr, "paintRegions");
        this.f3671a = z;
        this.e = brushStyle;
        this.f = fArr;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        boolean z;
        boolean z2;
        boolean z3;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(eg1.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.AutoMosaicParam");
        eg1 eg1 = (eg1) obj;
        if (this.f3671a != eg1.f3671a) {
            return false;
        }
        if (this.b == eg1.b) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        if (this.c == eg1.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return false;
        }
        if (this.d == eg1.d) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 && this.e == eg1.e && Arrays.equals(this.f, eg1.f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = ym4.a(this.d, ym4.a(this.c, ym4.a(this.b, Boolean.hashCode(this.f3671a) * 31, 31), 31), 31);
        return Arrays.hashCode(this.f) + ((this.e.hashCode() + a2) * 31);
    }

    public final String toString() {
        return "AutoMosaicParam(resetContext=" + this.f3671a + ", pixelSize=" + this.b + ", dotSize=" + this.c + ", blurLevel=" + this.d + ", brushStyle=" + this.e + ", paintRegions=" + Arrays.toString(this.f) + ')';
    }
}
