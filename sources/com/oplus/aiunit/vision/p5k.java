package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ShapeKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class p5k extends oq1<d5k, Path> {
    public final d5k i = new d5k();
    public final Path j = new Path();

    public p5k(List<ffb<d5k>> list) {
        super(list);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.ffb, float] */
    @Override // com.oplus.aiunit.vision.oq1
    public final Path g(ffb<d5k> ffb, float f) {
        boolean z;
        d5k d5k = ffb.b;
        d5k d5k2 = ffb.c;
        d5k d5k3 = this.i;
        if (d5k3.b == null) {
            d5k3.b = new PointF();
        }
        if (d5k.c || d5k2.c) {
            z = true;
        } else {
            z = false;
        }
        d5k3.c = z;
        ArrayList arrayList = d5k.f3122a;
        int size = arrayList.size();
        int size2 = d5k2.f3122a.size();
        ArrayList arrayList2 = d5k2.f3122a;
        if (size != size2) {
            p0c.b("Curves must have the same number of control points. Shape 1: " + arrayList.size() + "\tShape 2: " + arrayList2.size());
        }
        int min = Math.min(arrayList.size(), arrayList2.size());
        ArrayList arrayList3 = d5k3.f3122a;
        if (arrayList3.size() < min) {
            for (int size3 = arrayList3.size(); size3 < min; size3++) {
                arrayList3.add(new j05());
            }
        } else if (arrayList3.size() > min) {
            for (int size4 = arrayList3.size() - 1; size4 >= min; size4--) {
                arrayList3.remove(arrayList3.size() - 1);
            }
        }
        PointF pointF = d5k.b;
        PointF pointF2 = d5k2.b;
        float f2 = pointF.x;
        float f3 = pointF2.x;
        PointF pointF3 = x0d.f11925a;
        float a2 = kw5.a(f3, f2, f, f2);
        float f4 = pointF.y;
        float a3 = kw5.a(pointF2.y, f4, f, f4);
        if (d5k3.b == null) {
            d5k3.b = new PointF();
        }
        d5k3.b.set(a2, a3);
        for (int size5 = arrayList3.size() - 1; size5 >= 0; size5--) {
            j05 j05 = (j05) arrayList.get(size5);
            j05 j052 = (j05) arrayList2.get(size5);
            PointF pointF4 = j05.f5703a;
            PointF pointF5 = j052.f5703a;
            float f5 = pointF4.x;
            float a4 = kw5.a(pointF5.x, f5, f, f5);
            float f6 = pointF4.y;
            ((j05) arrayList3.get(size5)).f5703a.set(a4, kw5.a(pointF5.y, f6, f, f6));
            PointF pointF6 = j05.b;
            float f7 = pointF6.x;
            PointF pointF7 = j052.b;
            float a5 = kw5.a(pointF7.x, f7, f, f7);
            float f8 = pointF6.y;
            ((j05) arrayList3.get(size5)).b.set(a5, kw5.a(pointF7.y, f8, f, f8));
            PointF pointF8 = j05.c;
            float f9 = pointF8.x;
            PointF pointF9 = j052.c;
            float a6 = kw5.a(pointF9.x, f9, f, f9);
            float f10 = pointF8.y;
            ((j05) arrayList3.get(size5)).c.set(a6, kw5.a(pointF9.y, f10, f, f10));
        }
        Path path = this.j;
        path.reset();
        PointF pointF10 = d5k3.b;
        path.moveTo(pointF10.x, pointF10.y);
        PointF pointF11 = x0d.f11925a;
        pointF11.set(pointF10.x, pointF10.y);
        for (int i = 0; i < arrayList3.size(); i++) {
            j05 j053 = (j05) arrayList3.get(i);
            PointF pointF12 = j053.f5703a;
            boolean equals = pointF12.equals(pointF11);
            PointF pointF13 = j053.b;
            PointF pointF14 = j053.c;
            if (!equals || !pointF13.equals(pointF14)) {
                path.cubicTo(pointF12.x, pointF12.y, pointF13.x, pointF13.y, pointF14.x, pointF14.y);
            } else {
                path.lineTo(pointF14.x, pointF14.y);
            }
            pointF11.set(pointF14.x, pointF14.y);
        }
        if (d5k3.c) {
            path.close();
        }
        return path;
    }
}
