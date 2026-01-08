package com.oplus.aiunit.vision;

/* compiled from: ColorKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class hk4 extends hfb<Integer> {
    @Override // com.oplus.aiunit.vision.oq1
    public final Object g(ffb ffb, float f) {
        return Integer.valueOf(l(ffb, f));
    }

    public final int l(ffb<Integer> ffb, float f) {
        Integer num = ffb.b;
        if (num == null || ffb.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        int intValue = num.intValue();
        int intValue2 = ffb.c.intValue();
        r1c<A> r1c = this.e;
        if (r1c != 0) {
            ffb.h.floatValue();
            Integer valueOf = Integer.valueOf(intValue);
            Integer valueOf2 = Integer.valueOf(intValue2);
            e();
            Integer num2 = (Integer) r1c.a(valueOf, valueOf2);
            if (num2 != null) {
                return num2.intValue();
            }
        }
        return zzb.f(x0d.b(f, 0.0f, 1.0f), intValue, intValue2);
    }
}
