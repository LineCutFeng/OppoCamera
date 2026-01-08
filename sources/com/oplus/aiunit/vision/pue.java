package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* compiled from: PathKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class pue extends hfb<PointF> {
    public final PointF i = new PointF();
    public final float[] j = new float[2];
    public final PathMeasure k = new PathMeasure();
    public nue l;

    public pue(List<? extends ffb<PointF>> list) {
        super(list);
    }

    @Override // com.oplus.aiunit.vision.oq1
    public final Object g(ffb ffb, float f) {
        nue nue = (nue) ffb;
        Path path = nue.q;
        if (path == null) {
            return (PointF) ffb.b;
        }
        r1c<A> r1c = this.e;
        if (r1c != 0) {
            nue.h.floatValue();
            T t = nue.c;
            e();
            PointF pointF = (PointF) r1c.a(nue.b, t);
            if (pointF != null) {
                return pointF;
            }
        }
        nue nue2 = this.l;
        PathMeasure pathMeasure = this.k;
        if (nue2 != nue) {
            pathMeasure.setPath(path, false);
            this.l = nue;
        }
        float[] fArr = this.j;
        pathMeasure.getPosTan(pathMeasure.getLength() * f, fArr, null);
        PointF pointF2 = this.i;
        pointF2.set(fArr[0], fArr[1]);
        return pointF2;
    }
}
