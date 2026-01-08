package com.oplus.aiunit.vision;

import android.graphics.PointF;

/* compiled from: FloatKeyframeAnimation.java */
/* loaded from: classes7.dex */
public final class d38 extends gfb<Float> {
    @Override // com.oplus.aiunit.vision.pq1
    public final Object g(efb efb, float f) {
        return Float.valueOf(m(efb, f));
    }

    public final float l() {
        return m(b(), d());
    }

    public final float m(efb<Float> efb, float f) {
        Float f2;
        if (efb.b == null || efb.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        a07<A> a07 = this.e;
        Float f3 = efb.b;
        if (a07 != 0 && (f2 = (Float) a07.b(efb.g, efb.h.floatValue(), f3, efb.c, f, e(), this.d)) != null) {
            return f2.floatValue();
        }
        if (efb.i == -3987645.8f) {
            efb.i = f3.floatValue();
        }
        float f4 = efb.i;
        if (efb.j == -3987645.8f) {
            efb.j = efb.c.floatValue();
        }
        float f5 = efb.j;
        PointF pointF = w0d.f11513a;
        return kw5.a(f5, f4, f, f4);
    }
}
