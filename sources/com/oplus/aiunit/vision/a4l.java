package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.pq1;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: SplitDimensionPathKeyframeAnimation.java */
/* loaded from: classes7.dex */
public final class a4l extends pq1<PointF, PointF> {
    public final PointF i = new PointF();
    public final PointF j = new PointF();
    public final pq1<Float, Float> k;
    public final pq1<Float, Float> l;
    @Nullable
    public a07<Float> m;
    @Nullable
    public a07<Float> n;

    public a4l(d38 d38, d38 d382) {
        super(Collections.emptyList());
        this.k = d38;
        this.l = d382;
        j(this.d);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.pq1
    public final PointF f() {
        return l(0.0f);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.efb, float] */
    @Override // com.oplus.aiunit.vision.pq1
    public final /* bridge */ /* synthetic */ PointF g(efb<PointF> efb, float f) {
        return l(f);
    }

    @Override // com.oplus.aiunit.vision.pq1
    public final void j(float f) {
        pq1<Float, Float> pq1 = this.k;
        pq1.j(f);
        pq1<Float, Float> pq12 = this.l;
        pq12.j(f);
        this.i.set(pq1.f().floatValue(), pq12.f().floatValue());
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f8607a;
            if (i < arrayList.size()) {
                ((pq1.a) arrayList.get(i)).d();
                i++;
            } else {
                return;
            }
        }
    }

    public final PointF l(float f) {
        Float f2;
        pq1<Float, Float> pq1;
        efb<Float> b;
        float f3;
        pq1<Float, Float> pq12;
        efb<Float> b2;
        float f4;
        Float f5 = null;
        if (this.m == null || (b2 = (pq12 = this.k).b()) == null) {
            f2 = null;
        } else {
            float d = pq12.d();
            Float f6 = b2.h;
            a07<Float> a07 = this.m;
            float f7 = b2.g;
            if (f6 == null) {
                f4 = f7;
            } else {
                f4 = f6.floatValue();
            }
            f2 = a07.b(f7, f4, b2.b, b2.c, f, f, d);
        }
        if (!(this.n == null || (b = (pq1 = this.l).b()) == null)) {
            float d2 = pq1.d();
            Float f8 = b.h;
            a07<Float> a072 = this.n;
            float f9 = b.g;
            if (f8 == null) {
                f3 = f9;
            } else {
                f3 = f8.floatValue();
            }
            f5 = a072.b(f9, f3, b.b, b.c, f, f, d2);
        }
        PointF pointF = this.i;
        PointF pointF2 = this.j;
        if (f2 == null) {
            pointF2.set(pointF.x, 0.0f);
        } else {
            pointF2.set(f2.floatValue(), 0.0f);
        }
        if (f5 == null) {
            pointF2.set(pointF2.x, pointF.y);
        } else {
            pointF2.set(pointF2.x, f5.floatValue());
        }
        return pointF2;
    }
}
