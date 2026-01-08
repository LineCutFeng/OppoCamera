package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* compiled from: CubicCurveData.java */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes7.dex */
public final class i05 {

    /* renamed from: a  reason: collision with root package name */
    public final PointF f5304a;
    public final PointF b;
    public final PointF c;

    public i05() {
        this.f5304a = new PointF();
        this.b = new PointF();
        this.c = new PointF();
    }

    @NonNull
    @SuppressLint({"DefaultLocale"})
    public final String toString() {
        PointF pointF = this.c;
        Float valueOf = Float.valueOf(pointF.x);
        Float valueOf2 = Float.valueOf(pointF.y);
        PointF pointF2 = this.f5304a;
        Float valueOf3 = Float.valueOf(pointF2.x);
        Float valueOf4 = Float.valueOf(pointF2.y);
        PointF pointF3 = this.b;
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", valueOf, valueOf2, valueOf3, valueOf4, Float.valueOf(pointF3.x), Float.valueOf(pointF3.y));
    }

    public i05(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f5304a = pointF;
        this.b = pointF2;
        this.c = pointF3;
    }
}
