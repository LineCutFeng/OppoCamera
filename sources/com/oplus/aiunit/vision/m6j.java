package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.pq1;
import com.oplus.anim.model.layer.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RoundedCornersContent.java */
/* loaded from: classes7.dex */
public final class m6j implements s5k, pq1.a {

    /* renamed from: a  reason: collision with root package name */
    public final az6 f7062a;
    public final pq1<Float, Float> b;
    @Nullable
    public c5k c;

    public m6j(az6 az6, a aVar, k6j k6j) {
        this.f7062a = az6;
        k6j.getClass();
        pq1<Float, Float> a2 = k6j.f6178a.a();
        this.b = a2;
        aVar.b(a2);
        a2.a(this);
    }

    public static int b(int i, int i2) {
        int i3 = i / i2;
        if ((i ^ i2) < 0 && i2 * i3 != i) {
            i3--;
        }
        return i - (i3 * i2);
    }

    @Override // com.oplus.aiunit.vision.pq1.a
    public final void d() {
        this.f7062a.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.s5k
    public final c5k g(c5k c5k) {
        PointF pointF;
        PointF pointF2;
        ArrayList arrayList;
        float f;
        int i;
        PointF pointF3;
        PointF pointF4;
        boolean z;
        c5k c5k2 = c5k;
        ArrayList arrayList2 = c5k2.f2654a;
        if (arrayList2.size() <= 2) {
            return c5k2;
        }
        float floatValue = this.b.f().floatValue();
        if (floatValue == 0.0f) {
            return c5k2;
        }
        ArrayList arrayList3 = c5k2.f2654a;
        boolean z2 = c5k2.c;
        int i2 = 1;
        int size = arrayList3.size() - 1;
        int i3 = 0;
        int i4 = 0;
        while (size >= 0) {
            i05 i05 = (i05) arrayList3.get(size);
            int i5 = size - 1;
            i05 i052 = (i05) arrayList3.get(b(i5, arrayList3.size()));
            if (size != 0 || z2) {
                pointF3 = i052.c;
            } else {
                pointF3 = c5k2.b;
            }
            if (size != 0 || z2) {
                pointF4 = i052.b;
            } else {
                pointF4 = pointF3;
            }
            PointF pointF5 = i05.f5304a;
            if (!c5k2.c && size == 0 && size == arrayList3.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            if (!pointF4.equals(pointF3) || !pointF5.equals(pointF3) || z) {
                i4++;
            } else {
                i4 += 2;
            }
            size = i5;
        }
        c5k c5k3 = this.c;
        if (c5k3 == null || c5k3.f2654a.size() != i4) {
            ArrayList arrayList4 = new ArrayList(i4);
            for (int i6 = 0; i6 < i4; i6++) {
                arrayList4.add(new i05());
            }
            this.c = new c5k(new PointF(0.0f, 0.0f), false, arrayList4);
        }
        c5k c5k4 = this.c;
        c5k4.c = z2;
        PointF pointF6 = c5k2.b;
        c5k4.a(pointF6.x, pointF6.y);
        ArrayList arrayList5 = c5k4.f2654a;
        boolean z3 = c5k2.c;
        int i7 = 0;
        while (i3 < arrayList2.size()) {
            i05 i053 = (i05) arrayList2.get(i3);
            i05 i054 = (i05) arrayList2.get(b(i3 - 1, arrayList2.size()));
            i05 i055 = (i05) arrayList2.get(b(i3 - 2, arrayList2.size()));
            if (i3 != 0 || z3) {
                pointF = i054.c;
            } else {
                pointF = c5k2.b;
            }
            if (i3 != 0 || z3) {
                pointF2 = i054.b;
            } else {
                pointF2 = pointF;
            }
            PointF pointF7 = i053.f5304a;
            PointF pointF8 = i055.c;
            if (!(!c5k2.c && i3 == 0 && i3 == arrayList2.size() - i2)) {
                i2 = 0;
            }
            if (!pointF2.equals(pointF) || !pointF7.equals(pointF) || i2 != 0) {
                arrayList = arrayList2;
                f = floatValue;
                i = i3;
                i05 i056 = (i05) arrayList5.get(b(i7 - 1, arrayList5.size()));
                PointF pointF9 = i054.b;
                i056.b.set(pointF9.x, pointF9.y);
                PointF pointF10 = i054.c;
                i056.c.set(pointF10.x, pointF10.y);
                PointF pointF11 = i053.f5304a;
                ((i05) arrayList5.get(i7)).f5304a.set(pointF11.x, pointF11.y);
            } else {
                float f2 = pointF.x;
                float f3 = f2 - pointF8.x;
                float f4 = pointF.y;
                PointF pointF12 = i053.c;
                float f5 = pointF12.x - f2;
                float f6 = pointF12.y - f4;
                arrayList = arrayList2;
                i = i3;
                float min = Math.min(floatValue / ((float) Math.hypot((double) f3, (double) (f4 - pointF8.y))), 0.5f);
                float min2 = Math.min(floatValue / ((float) Math.hypot((double) f5, (double) f6)), 0.5f);
                float f7 = pointF.x;
                float a2 = kw5.a(pointF8.x, f7, min, f7);
                float f8 = pointF.y;
                float a3 = kw5.a(pointF8.y, f8, min, f8);
                float a4 = kw5.a(pointF12.x, f7, min2, f7);
                float a5 = kw5.a(pointF12.y, f8, min2, f8);
                float a6 = f8d.a(a2, f7, 0.5519f, a2);
                float a7 = f8d.a(a3, f8, 0.5519f, a3);
                float a8 = f8d.a(a4, f7, 0.5519f, a4);
                float a9 = f8d.a(a5, f8, 0.5519f, a5);
                i05 i057 = (i05) arrayList5.get(b(i7 - 1, arrayList5.size()));
                i05 i058 = (i05) arrayList5.get(i7);
                f = floatValue;
                i057.b.set(a2, a3);
                i057.c.set(a2, a3);
                if (i == 0) {
                    c5k4.a(a2, a3);
                }
                i058.f5304a.set(a6, a7);
                i7++;
                i058.b.set(a8, a9);
                i058.c.set(a4, a5);
                ((i05) arrayList5.get(i7)).f5304a.set(a4, a5);
            }
            i7++;
            i3 = i + 1;
            i2 = 1;
            arrayList2 = arrayList;
            c5k2 = c5k;
            floatValue = f;
        }
        return c5k4;
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final void e(List<ds4> list, List<ds4> list2) {
    }
}
