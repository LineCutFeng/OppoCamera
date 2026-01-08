package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ShapeKeyframeAnimation.java */
/* loaded from: classes7.dex */
public final class o5k extends pq1<c5k, Path> {
    public final c5k i = new c5k();
    public final Path j = new Path();
    public List<s5k> k;

    public o5k(List<efb<c5k>> list) {
        super(list);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.efb, float] */
    @Override // com.oplus.aiunit.vision.pq1
    public final Path g(efb<c5k> efb, float f) {
        boolean z;
        c5k c5k = efb.b;
        c5k c5k2 = efb.c;
        c5k c5k3 = this.i;
        if (c5k3.b == null) {
            c5k3.b = new PointF();
        }
        int i = 0;
        if (c5k.c || c5k2.c) {
            z = true;
        } else {
            z = false;
        }
        c5k3.c = z;
        ArrayList arrayList = c5k.f2654a;
        int size = arrayList.size();
        int size2 = c5k2.f2654a.size();
        ArrayList arrayList2 = c5k2.f2654a;
        if (size != size2) {
            l0c.b("Curves must have the same number of control points. Shape 1: " + arrayList.size() + "\tShape 2: " + arrayList2.size());
        }
        int min = Math.min(arrayList.size(), arrayList2.size());
        ArrayList arrayList3 = c5k3.f2654a;
        if (arrayList3.size() < min) {
            for (int size3 = arrayList3.size(); size3 < min; size3++) {
                arrayList3.add(new i05());
            }
        } else if (arrayList3.size() > min) {
            for (int size4 = arrayList3.size() - 1; size4 >= min; size4--) {
                arrayList3.remove(arrayList3.size() - 1);
            }
        }
        PointF pointF = c5k.b;
        PointF pointF2 = c5k2.b;
        float f2 = pointF.x;
        float f3 = pointF2.x;
        PointF pointF3 = w0d.f11513a;
        float a2 = kw5.a(f3, f2, f, f2);
        float f4 = pointF.y;
        c5k3.a(a2, ((pointF2.y - f4) * f) + f4);
        for (int size5 = arrayList3.size() - 1; size5 >= 0; size5--) {
            i05 i05 = (i05) arrayList.get(size5);
            i05 i052 = (i05) arrayList2.get(size5);
            PointF pointF4 = i05.f5304a;
            PointF pointF5 = i052.f5304a;
            float f5 = pointF4.x;
            float a3 = kw5.a(pointF5.x, f5, f, f5);
            float f6 = pointF4.y;
            ((i05) arrayList3.get(size5)).f5304a.set(a3, kw5.a(pointF5.y, f6, f, f6));
            PointF pointF6 = i05.b;
            float f7 = pointF6.x;
            PointF pointF7 = i052.b;
            float a4 = kw5.a(pointF7.x, f7, f, f7);
            float f8 = pointF6.y;
            ((i05) arrayList3.get(size5)).b.set(a4, kw5.a(pointF7.y, f8, f, f8));
            PointF pointF8 = i05.c;
            float f9 = pointF8.x;
            PointF pointF9 = i052.c;
            float a5 = kw5.a(pointF9.x, f9, f, f9);
            float f10 = pointF8.y;
            ((i05) arrayList3.get(size5)).c.set(a5, kw5.a(pointF9.y, f10, f, f10));
        }
        List<s5k> list = this.k;
        if (list != null) {
            for (int size6 = list.size() - 1; size6 >= 0; size6--) {
                c5k3 = this.k.get(size6).g(c5k3);
            }
        }
        Path path = this.j;
        path.reset();
        PointF pointF10 = c5k3.b;
        path.moveTo(pointF10.x, pointF10.y);
        PointF pointF11 = w0d.f11513a;
        pointF11.set(pointF10.x, pointF10.y);
        while (true) {
            ArrayList arrayList4 = c5k3.f2654a;
            if (i >= arrayList4.size()) {
                break;
            }
            i05 i053 = (i05) arrayList4.get(i);
            PointF pointF12 = i053.f5304a;
            boolean equals = pointF12.equals(pointF11);
            PointF pointF13 = i053.b;
            PointF pointF14 = i053.c;
            if (!equals || !pointF13.equals(pointF14)) {
                path.cubicTo(pointF12.x, pointF12.y, pointF13.x, pointF13.y, pointF14.x, pointF14.y);
            } else {
                path.lineTo(pointF14.x, pointF14.y);
            }
            pointF11.set(pointF14.x, pointF14.y);
            i++;
        }
        if (c5k3.c) {
            path.close();
        }
        return path;
    }
}
