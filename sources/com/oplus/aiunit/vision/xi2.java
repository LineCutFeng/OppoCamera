package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COEParams.kt */
/* loaded from: classes10.dex */
public final class xi2 {

    /* renamed from: a  reason: collision with root package name */
    public final RectF f12129a;
    public final float[] b;
    public final RectF c;

    public xi2() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xi2)) {
            return false;
        }
        xi2 xi2 = (xi2) obj;
        if (Intrinsics.areEqual(this.f12129a, xi2.f12129a) && Intrinsics.areEqual(this.b, xi2.b) && Intrinsics.areEqual(this.c, xi2.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ij8.a(this.b, this.f12129a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("COEParams(paramsPageRectF=");
        sb.append(this.f12129a);
        sb.append(", paramsBitmapSize=");
        zd8.a(this.b, sb, ", previewRectF=");
        return ou8.a(sb, this.c, ')');
    }

    public xi2(int i) {
        RectF rectF = new RectF();
        float[] fArr = {0.0f, 0.0f};
        RectF rectF2 = new RectF();
        Intrinsics.checkNotNullParameter(rectF, "paramsPageRectF");
        Intrinsics.checkNotNullParameter(fArr, "paramsBitmapSize");
        Intrinsics.checkNotNullParameter(rectF2, "previewRectF");
        this.f12129a = rectF;
        this.b = fArr;
        this.c = rectF2;
    }
}
