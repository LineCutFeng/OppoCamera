package com.oplus.aiunit.vision;

/* compiled from: ColorKeyframeAnimation.java */
/* loaded from: classes7.dex */
public final class gk4 extends gfb<Integer> {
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
        if (a07 == 0 || (num = (Integer) a07.b(efb.g, efb.h.floatValue(), num2, efb.c, f, e(), this.d)) == null) {
            return pu8.d(w0d.b(f, 0.0f, 1.0f), num2.intValue(), efb.c.intValue());
        }
        return num.intValue();
    }
}
