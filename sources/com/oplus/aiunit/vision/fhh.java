package com.oplus.aiunit.vision;

import android.graphics.PointF;
import java.util.List;

/* compiled from: PointKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class fhh extends hfb<PointF> {
    public final PointF i = new PointF();

    public fhh(List<ffb<PointF>> list) {
        super(list);
    }

    @Override // com.oplus.aiunit.vision.oq1
    public final Object g(ffb ffb, float f) {
        return h(ffb, f, f, f);
    }

    /* renamed from: l */
    public final PointF h(ffb<PointF> ffb, float f, float f2, float f3) {
        PointF pointF;
        PointF pointF2 = ffb.b;
        if (pointF2 == null || (pointF = ffb.c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF3 = pointF2;
        PointF pointF4 = pointF;
        r1c<A> r1c = this.e;
        if (r1c != 0) {
            ffb.h.floatValue();
            e();
            PointF pointF5 = (PointF) r1c.a(pointF3, pointF4);
            if (pointF5 != null) {
                return pointF5;
            }
        }
        PointF pointF6 = this.i;
        float f4 = pointF3.x;
        float a2 = kw5.a(pointF4.x, f4, f2, f4);
        float f5 = pointF3.y;
        pointF6.set(a2, ((pointF4.y - f5) * f3) + f5);
        return pointF6;
    }
}
