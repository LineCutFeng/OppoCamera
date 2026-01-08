package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.layer.a;
import com.oplus.aiunit.vision.oq1;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FillContent.java */
/* loaded from: classes.dex */
public final class ky7 implements nw5, oq1.a, bfb {

    /* renamed from: a  reason: collision with root package name */
    public final Path f6533a;
    public final a c;
    public final String d;
    public final boolean e;
    public final hk4 g;
    public final q3b h;
    @Nullable
    public kan i;
    public final g1c j;
    public final mgb b = new mgb(1);
    public final ArrayList f = new ArrayList();

    public ky7(g1c g1c, a aVar, h5k h5k) {
        yv0 yv0;
        Path path = new Path();
        this.f6533a = path;
        this.c = aVar;
        this.d = h5k.c;
        this.e = h5k.f;
        this.j = g1c;
        rv0 rv0 = h5k.d;
        if (rv0 == null || (yv0 = h5k.e) == null) {
            this.g = null;
            this.h = null;
            return;
        }
        path.setFillType(h5k.b);
        oq1<Integer, Integer> a2 = rv0.a();
        this.g = (hk4) a2;
        a2.a(this);
        aVar.b(a2);
        oq1<Integer, Integer> a3 = yv0.a();
        this.h = (q3b) a3;
        a3.a(this);
        aVar.b(a3);
    }

    @Override // com.oplus.aiunit.vision.nw5
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.f6533a;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                path.addPath(((jue) arrayList.get(i)).getPath(), matrix);
                i++;
            } else {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.nw5
    public final void c(Canvas canvas, Matrix matrix, int i) {
        if (!this.e) {
            hk4 hk4 = this.g;
            int l = hk4.l(hk4.b(), hk4.d());
            mgb mgb = this.b;
            mgb.setColor(l);
            PointF pointF = x0d.f11925a;
            int i2 = 0;
            mgb.setAlpha(Math.max(0, Math.min(255, (int) ((((((float) i) / 255.0f) * ((float) this.h.f().intValue())) / 100.0f) * 255.0f))));
            kan kan = this.i;
            if (kan != null) {
                mgb.setColorFilter((ColorFilter) kan.f());
            }
            Path path = this.f6533a;
            path.reset();
            while (true) {
                ArrayList arrayList = this.f;
                if (i2 < arrayList.size()) {
                    path.addPath(((jue) arrayList.get(i2)).getPath(), matrix);
                    i2++;
                } else {
                    canvas.drawPath(path, mgb);
                    jgb.a();
                    return;
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.oq1.a
    public final void d() {
        this.j.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.es4
    public final void e(List<es4> list, List<es4> list2) {
        for (int i = 0; i < list2.size(); i++) {
            es4 es4 = list2.get(i);
            if (es4 instanceof jue) {
                this.f.add((jue) es4);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zeb
    public final void f(xeb xeb, int i, ArrayList arrayList, xeb xeb2) {
        x0d.d(xeb, i, arrayList, xeb2, this);
    }

    @Override // com.oplus.aiunit.vision.zeb
    public final void g(@Nullable r1c r1c, Object obj) {
        if (obj == m1c.f7003a) {
            this.g.k(r1c);
        } else if (obj == m1c.d) {
            this.h.k(r1c);
        } else if (obj == m1c.E) {
            kan kan = this.i;
            a aVar = this.c;
            if (kan != null) {
                aVar.m(kan);
            }
            if (r1c == null) {
                this.i = null;
                return;
            }
            kan kan2 = new kan(r1c, null);
            this.i = kan2;
            kan2.a(this);
            aVar.b(this.i);
        }
    }

    @Override // com.oplus.aiunit.vision.es4
    public final String getName() {
        return this.d;
    }
}
