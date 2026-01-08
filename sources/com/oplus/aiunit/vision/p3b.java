package com.oplus.aiunit.vision;

import android.graphics.PointF;

/* compiled from: IntegerKeyframeAnimation.java */
/* loaded from: classes7.dex */
public final class p3b extends gfb<Integer> {
    @Override // com.oplus.aiunit.vision.pq1
    public final Object g(efb efb, float f) {
        return Integer.valueOf(l(efb, f));
    }

    public final int l(efb<Integer> efb, float f) {
        Integer num;
        if (efb.b == null || efb.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        a07<A> a07 = this.e;
        Integer num2 = efb.b;
        if (a07 != 0 && (num = (Integer) a07.b(efb.g, efb.h.floatValue(), num2, efb.c, f, e(), this.d)) != null) {
            return num.intValue();
        }
        if (efb.k == 784923401) {
            efb.k = num2.intValue();
        }
        int i = efb.k;
        if (efb.l == 784923401) {
            efb.l = efb.c.intValue();
        }
        int i2 = efb.l;
        PointF pointF = w0d.f11513a;
        return (int) ((f * ((float) (i2 - i))) + ((float) i));
    }
}
