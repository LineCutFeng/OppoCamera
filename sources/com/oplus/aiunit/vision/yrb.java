package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LnSViewData.kt */
/* loaded from: classes8.dex */
public final class yrb {

    /* renamed from: a  reason: collision with root package name */
    public final long f12681a;
    public final int b;
    public final String c;
    public final Matrix d;
    public final Rect e;
    public final osb f;
    public final opb g;

    public yrb(long j, int i, String str, Matrix matrix, Rect rect, osb osb, opb opb) {
        Intrinsics.checkNotNullParameter(str, "viewDataId");
        Intrinsics.checkNotNullParameter(matrix, "imageMatrix");
        Intrinsics.checkNotNullParameter(rect, "imageBoundingBoxOnScreen");
        Intrinsics.checkNotNullParameter(osb, "lnsTapLocation");
        Intrinsics.checkNotNullParameter(opb, "lnSResultData");
        this.f12681a = j;
        this.b = i;
        this.c = str;
        this.d = matrix;
        this.e = rect;
        this.f = osb;
        this.g = opb;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yrb)) {
            return false;
        }
        yrb yrb = (yrb) obj;
        if (this.f12681a == yrb.f12681a && this.b == yrb.b && Intrinsics.areEqual(this.c, yrb.c) && Intrinsics.areEqual(this.d, yrb.d) && Intrinsics.areEqual(this.e, yrb.e) && Intrinsics.areEqual(this.f, yrb.f) && Intrinsics.areEqual(this.g, yrb.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = nl.b(this.c, l65.a(this.b, Long.hashCode(this.f12681a) * 31, 31), 31);
        int a2 = vm2.a(this.e, (this.d.hashCode() + b) * 31, 31);
        return this.g.hashCode() + ((this.f.hashCode() + a2) * 31);
    }

    public final String toString() {
        return "LnSViewData(startLnsTime=" + this.f12681a + ", maxNumberOfPixels=" + this.b + ", viewDataId=" + this.c + ", imageMatrix=" + this.d + ", imageBoundingBoxOnScreen=" + this.e + ", lnsTapLocation=" + this.f + ", lnSResultData=" + this.g + ')';
    }
}
