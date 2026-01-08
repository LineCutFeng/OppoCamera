package com.oplus.aiunit.vision;

import android.graphics.PointF;

/* compiled from: IntegerKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class q3b extends hfb<Integer> {
    @Override // com.oplus.aiunit.vision.oq1
    public final Object g(ffb ffb, float f) {
        return Integer.valueOf(l(ffb, f));
    }

    public final int l(ffb<Integer> ffb, float f) {
        if (ffb.b == null || ffb.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        r1c<A> r1c = this.e;
        Integer num = ffb.b;
        if (r1c != 0) {
            ffb.h.floatValue();
            Integer num2 = ffb.c;
            e();
            Integer num3 = (Integer) r1c.a(num, num2);
            if (num3 != null) {
                return num3.intValue();
            }
        }
        if (ffb.k == 784923401) {
            ffb.k = num.intValue();
        }
        int i = ffb.k;
        if (ffb.l == 784923401) {
            ffb.l = ffb.c.intValue();
        }
        int i2 = ffb.l;
        PointF pointF = x0d.f11925a;
        return (int) ((f * ((float) (i2 - i))) + ((float) i));
    }
}
