package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.oq1;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: SplitDimensionPathKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class b4l extends oq1<PointF, PointF> {
    public final PointF i = new PointF();
    public final PointF j = new PointF();
    public final oq1<Float, Float> k;
    public final oq1<Float, Float> l;
    @Nullable
    public r1c<Float> m;
    @Nullable
    public r1c<Float> n;

    public b4l(e38 e38, e38 e382) {
        super(Collections.emptyList());
        this.k = e38;
        this.l = e382;
        j(this.d);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.oq1
    public final PointF f() {
        return l(0.0f);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.ffb, float] */
    @Override // com.oplus.aiunit.vision.oq1
    public final /* bridge */ /* synthetic */ PointF g(ffb<PointF> ffb, float f) {
        return l(f);
    }

    @Override // com.oplus.aiunit.vision.oq1
    public final void j(float f) {
        oq1<Float, Float> oq1 = this.k;
        oq1.j(f);
        oq1<Float, Float> oq12 = this.l;
        oq12.j(f);
        this.i.set(oq1.f().floatValue(), oq12.f().floatValue());
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f8160a;
            if (i < arrayList.size()) {
                ((oq1.a) arrayList.get(i)).d();
                i++;
            } else {
                return;
            }
        }
    }

    public final PointF l(float f) {
        Float f2;
        oq1<Float, Float> oq1;
        ffb<Float> b;
        oq1<Float, Float> oq12;
        ffb<Float> b2;
        Float f3 = null;
        if (this.m == null || (b2 = (oq12 = this.k).b()) == null) {
            f2 = null;
        } else {
            oq12.d();
            Float f4 = b2.h;
            r1c<Float> r1c = this.m;
            if (f4 != null) {
                f4.floatValue();
            }
            f2 = (Float) r1c.a(b2.b, b2.c);
        }
        if (!(this.n == null || (b = (oq1 = this.l).b()) == null)) {
            oq1.d();
            Float f5 = b.h;
            r1c<Float> r1c2 = this.n;
            if (f5 != null) {
                f5.floatValue();
            }
            f3 = (Float) r1c2.a(b.b, b.c);
        }
        PointF pointF = this.i;
        PointF pointF2 = this.j;
        if (f2 == null) {
            pointF2.set(pointF.x, 0.0f);
        } else {
            pointF2.set(f2.floatValue(), 0.0f);
        }
        if (f3 == null) {
            pointF2.set(pointF2.x, pointF.y);
        } else {
            pointF2.set(pointF2.x, f3.floatValue());
        }
        return pointF2;
    }
}
