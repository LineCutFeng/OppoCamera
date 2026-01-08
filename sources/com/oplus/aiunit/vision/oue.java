package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* compiled from: PathKeyframeAnimation.java */
/* loaded from: classes7.dex */
public final class oue extends gfb<PointF> {
    public final PointF i = new PointF();
    public final float[] j = new float[2];
    public final PathMeasure k = new PathMeasure();
    public mue l;

    public oue(List<? extends efb<PointF>> list) {
        super(list);
    }

    @Override // com.oplus.aiunit.vision.pq1
    public final Object g(efb efb, float f) {
        PointF pointF;
        mue mue = (mue) efb;
        Path path = mue.q;
        if (path == null) {
            return (PointF) efb.b;
        }
        a07<A> a07 = this.e;
        if (a07 != 0 && (pointF = (PointF) a07.b(mue.g, mue.h.floatValue(), (PointF) mue.b, (PointF) mue.c, e(), f, this.d)) != null) {
            return pointF;
        }
        mue mue2 = this.l;
        PathMeasure pathMeasure = this.k;
        if (mue2 != mue) {
            pathMeasure.setPath(path, false);
            this.l = mue;
        }
        float[] fArr = this.j;
        pathMeasure.getPosTan(pathMeasure.getLength() * f, fArr, null);
        PointF pointF2 = this.i;
        pointF2.set(fArr[0], fArr[1]);
        return pointF2;
    }
}
