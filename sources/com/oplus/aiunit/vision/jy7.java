package com.oplus.aiunit.vision;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.pq1;
import com.oplus.anim.model.layer.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FillContent.java */
/* loaded from: classes7.dex */
public final class jy7 implements mw5, pq1.a, afb {

    /* renamed from: a  reason: collision with root package name */
    public final Path f6089a;
    public final a c;
    public final String d;
    public final boolean e;
    public final gk4 g;
    public final p3b h;
    @Nullable
    public jan i;
    public final az6 j;
    @Nullable
    public pq1<Float, Float> k;
    public float l;
    @Nullable
    public final dy5 m;
    public final lgb b = new lgb(1);
    public final ArrayList f = new ArrayList();

    public jy7(az6 az6, a aVar, g5k g5k) {
        xv0 xv0;
        Path path = new Path();
        this.f6089a = path;
        this.c = aVar;
        this.d = g5k.c;
        this.e = g5k.f;
        this.j = az6;
        if (aVar.l() != null) {
            pq1<Float, Float> a2 = aVar.l().f7469a.a();
            this.k = a2;
            a2.a(this);
            aVar.b(this.k);
        }
        if (aVar.m() != null) {
            this.m = new dy5(this, aVar, aVar.m());
        }
        qv0 qv0 = g5k.d;
        if (qv0 == null || (xv0 = g5k.e) == null) {
            this.g = null;
            this.h = null;
            return;
        }
        path.setFillType(g5k.b);
        pq1<Integer, Integer> a3 = qv0.a();
        this.g = (gk4) a3;
        a3.a(this);
        aVar.b(a3);
        pq1<Integer, Integer> a4 = xv0.a();
        this.h = (p3b) a4;
        a4.a(this);
        aVar.b(a4);
    }

    @Override // com.oplus.aiunit.vision.mw5
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.f6089a;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                path.addPath(((iue) arrayList.get(i)).getPath(), matrix);
                i++;
            } else {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.mw5
    public final void c(Canvas canvas, Matrix matrix, int i) {
        BlurMaskFilter blurMaskFilter;
        if (!this.e) {
            gk4 gk4 = this.g;
            int l = gk4.l(gk4.b(), gk4.d());
            PointF pointF = w0d.f11513a;
            int i2 = 0;
            int max = (Math.max(0, Math.min(255, (int) ((((((float) i) / 255.0f) * ((float) this.h.f().intValue())) / 100.0f) * 255.0f))) << 24) | (l & 16777215);
            lgb lgb = this.b;
            lgb.setColor(max);
            jan jan = this.i;
            if (jan != null) {
                lgb.setColorFilter((ColorFilter) jan.f());
            }
            pq1<Float, Float> pq1 = this.k;
            if (pq1 != null) {
                float floatValue = pq1.f().floatValue();
                if (floatValue == 0.0f) {
                    lgb.setMaskFilter(null);
                } else if (floatValue != this.l) {
                    a aVar = this.c;
                    if (aVar.A == floatValue) {
                        blurMaskFilter = aVar.B;
                    } else {
                        BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(floatValue / 2.0f, BlurMaskFilter.Blur.NORMAL);
                        aVar.B = blurMaskFilter2;
                        aVar.A = floatValue;
                        blurMaskFilter = blurMaskFilter2;
                    }
                    lgb.setMaskFilter(blurMaskFilter);
                }
                this.l = floatValue;
            }
            dy5 dy5 = this.m;
            if (dy5 != null) {
                dy5.a(lgb);
            }
            Path path = this.f6089a;
            path.reset();
            while (true) {
                ArrayList arrayList = this.f;
                if (i2 < arrayList.size()) {
                    path.addPath(((iue) arrayList.get(i2)).getPath(), matrix);
                    i2++;
                } else {
                    canvas.drawPath(path, lgb);
                    hgb.a();
                    return;
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pq1.a
    public final void d() {
        this.j.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final void e(List<ds4> list, List<ds4> list2) {
        for (int i = 0; i < list2.size(); i++) {
            ds4 ds4 = list2.get(i);
            if (ds4 instanceof iue) {
                this.f.add((iue) ds4);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yeb
    public final void f(@Nullable a07 a07, Object obj) {
        if (obj == cz6.f3055a) {
            this.g.k(a07);
        } else if (obj == cz6.d) {
            this.h.k(a07);
        } else {
            ColorFilter colorFilter = cz6.K;
            a aVar = this.c;
            if (obj == colorFilter) {
                jan jan = this.i;
                if (jan != null) {
                    aVar.p(jan);
                }
                if (a07 == null) {
                    this.i = null;
                    return;
                }
                jan jan2 = new jan(a07, null);
                this.i = jan2;
                jan2.a(this);
                aVar.b(this.i);
            } else if (obj == cz6.j) {
                pq1<Float, Float> pq1 = this.k;
                if (pq1 != null) {
                    pq1.k(a07);
                    return;
                }
                jan jan3 = new jan(a07, null);
                this.k = jan3;
                jan3.a(this);
                aVar.b(this.k);
            } else {
                Integer num = cz6.e;
                dy5 dy5 = this.m;
                if (obj == num && dy5 != null) {
                    dy5.b.k(a07);
                } else if (obj == cz6.G && dy5 != null) {
                    dy5.b(a07);
                } else if (obj == cz6.H && dy5 != null) {
                    dy5.d.k(a07);
                } else if (obj == cz6.I && dy5 != null) {
                    dy5.e.k(a07);
                } else if (obj == cz6.J && dy5 != null) {
                    dy5.f.k(a07);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final String getName() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.yeb
    public final void h(web web, int i, ArrayList arrayList, web web2) {
        w0d.d(web, i, arrayList, web2, this);
    }
}
