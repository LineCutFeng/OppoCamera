package com.oplus.aiunit.vision;

import android.graphics.PointF;
import java.util.List;

/* compiled from: ScaleKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class idj extends hfb<qdj> {
    public final qdj i = new qdj();

    public idj(List<ffb<qdj>> list) {
        super(list);
    }

    @Override // com.oplus.aiunit.vision.oq1
    public final Object g(ffb ffb, float f) {
        T t;
        T t2 = ffb.b;
        if (t2 == 0 || (t = ffb.c) == 0) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        qdj qdj = (qdj) t2;
        qdj qdj2 = (qdj) t;
        r1c<A> r1c = this.e;
        if (r1c != 0) {
            ffb.h.floatValue();
            e();
            qdj qdj3 = (qdj) r1c.a(qdj, qdj2);
            if (qdj3 != null) {
                return qdj3;
            }
        }
        float f2 = qdj.f8937a;
        float f3 = qdj2.f8937a;
        PointF pointF = x0d.f11925a;
        float a2 = kw5.a(f3, f2, f, f2);
        float f4 = qdj.b;
        float a3 = kw5.a(qdj2.b, f4, f, f4);
        qdj qdj4 = this.i;
        qdj4.f8937a = a2;
        qdj4.b = a3;
        return qdj4;
    }
}
