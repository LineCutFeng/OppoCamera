package com.oplus.aiunit.vision;

import android.graphics.PointF;
import java.util.List;

/* compiled from: PointKeyframeAnimation.java */
/* loaded from: classes7.dex */
public final class ehh extends gfb<PointF> {
    public final PointF i = new PointF();

    public ehh(List<efb<PointF>> list) {
        super(list);
    }

    @Override // com.oplus.aiunit.vision.pq1
    public final Object g(efb efb, float f) {
        return h(efb, f, f, f);
    }

    /* renamed from: l */
    public final PointF h(efb<PointF> efb, float f, float f2, float f3) {
        PointF pointF;
        PointF pointF2;
        PointF pointF3 = efb.b;
        if (pointF3 == null || (pointF = efb.c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF4 = pointF3;
        PointF pointF5 = pointF;
        a07<A> a07 = this.e;
        if (a07 != 0 && (pointF2 = (PointF) a07.b(efb.g, efb.h.floatValue(), pointF4, pointF5, f, e(), this.d)) != null) {
            return pointF2;
        }
        PointF pointF6 = this.i;
        float f4 = pointF4.x;
        float a2 = kw5.a(pointF5.x, f4, f2, f4);
        float f5 = pointF4.y;
        pointF6.set(a2, ((pointF5.y - f5) * f3) + f5);
        return pointF6;
    }
}
