package com.oplus.aiunit.vision;

import android.graphics.PointF;

/* compiled from: FloatKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class e38 extends hfb<Float> {
    @Override // com.oplus.aiunit.vision.oq1
    public final Object g(ffb ffb, float f) {
        return Float.valueOf(m(ffb, f));
    }

    public final float l() {
        return m(b(), d());
    }

    public final float m(ffb<Float> ffb, float f) {
        if (ffb.b == null || ffb.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        r1c<A> r1c = this.e;
        Float f2 = ffb.b;
        if (r1c != 0) {
            ffb.h.floatValue();
            Float f3 = ffb.c;
            e();
            Float f4 = (Float) r1c.a(f2, f3);
            if (f4 != null) {
                return f4.floatValue();
            }
        }
        if (ffb.i == -3987645.8f) {
            ffb.i = f2.floatValue();
        }
        float f5 = ffb.i;
        if (ffb.j == -3987645.8f) {
            ffb.j = ffb.c.floatValue();
        }
        float f6 = ffb.j;
        PointF pointF = x0d.f11925a;
        return kw5.a(f6, f5, f, f5);
    }
}
