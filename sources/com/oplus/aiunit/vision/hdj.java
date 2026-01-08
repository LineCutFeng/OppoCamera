package com.oplus.aiunit.vision;

import android.graphics.PointF;
import java.util.List;

/* compiled from: ScaleKeyframeAnimation.java */
/* loaded from: classes7.dex */
public final class hdj extends gfb<pdj> {
    public final pdj i = new pdj();

    public hdj(List<efb<pdj>> list) {
        super(list);
    }

    @Override // com.oplus.aiunit.vision.pq1
    public final Object g(efb efb, float f) {
        T t;
        pdj pdj;
        T t2 = efb.b;
        if (t2 == 0 || (t = efb.c) == 0) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        pdj pdj2 = (pdj) t2;
        pdj pdj3 = (pdj) t;
        a07<A> a07 = this.e;
        if (a07 != 0 && (pdj = (pdj) a07.b(efb.g, efb.h.floatValue(), pdj2, pdj3, f, e(), this.d)) != null) {
            return pdj;
        }
        float f2 = pdj2.f8449a;
        float f3 = pdj3.f8449a;
        PointF pointF = w0d.f11513a;
        float a2 = kw5.a(f3, f2, f, f2);
        float f4 = pdj2.b;
        float a3 = kw5.a(pdj3.b, f4, f, f4);
        pdj pdj4 = this.i;
        pdj4.f8449a = a2;
        pdj4.b = a3;
        return pdj4;
    }
}
