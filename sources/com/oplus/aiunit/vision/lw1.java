package com.oplus.aiunit.vision;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.pq1;
import com.oplus.anim.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BaseStrokeContent.java */
/* loaded from: classes7.dex */
public abstract class lw1 implements pq1.a, afb, mw5 {
    public final az6 e;
    public final com.oplus.anim.model.layer.a f;
    public final float[] h;
    public final lgb i;
    public final d38 j;
    public final p3b k;
    public final ArrayList l;
    @Nullable
    public final d38 m;
    @Nullable
    public jan n;
    @Nullable
    public pq1<Float, Float> o;
    @Nullable
    public final dy5 q;

    /* renamed from: a  reason: collision with root package name */
    public final PathMeasure f6939a = new PathMeasure();
    public final Path b = new Path();
    public final Path c = new Path();
    public final RectF d = new RectF();
    public final ArrayList g = new ArrayList();
    public float p = 0.0f;

    /* compiled from: BaseStrokeContent.java */
    /* loaded from: classes7.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList f6940a = new ArrayList();
        @Nullable
        public final o1n b;

        public a(o1n o1n) {
            this.b = o1n;
        }
    }

    public lw1(az6 az6, com.oplus.anim.model.layer.a aVar, Paint.Cap cap, Paint.Join join, float f, xv0 xv0, tv0 tv0, List<tv0> list, tv0 tv02) {
        lgb lgb = new lgb(1);
        this.i = lgb;
        this.e = az6;
        this.f = aVar;
        lgb.setStyle(Paint.Style.STROKE);
        lgb.setStrokeCap(cap);
        lgb.setStrokeJoin(join);
        lgb.setStrokeMiter(f);
        this.k = (p3b) xv0.a();
        this.j = (d38) tv0.a();
        if (tv02 == null) {
            this.m = null;
        } else {
            this.m = (d38) tv02.a();
        }
        this.l = new ArrayList(list.size());
        this.h = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.l.add(list.get(i).a());
        }
        aVar.b(this.k);
        aVar.b(this.j);
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            aVar.b((pq1) this.l.get(i2));
        }
        d38 d38 = this.m;
        if (d38 != null) {
            aVar.b(d38);
        }
        this.k.a(this);
        this.j.a(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((pq1) this.l.get(i3)).a(this);
        }
        d38 d382 = this.m;
        if (d382 != null) {
            d382.a(this);
        }
        if (aVar.l() != null) {
            pq1<Float, Float> a2 = aVar.l().f7469a.a();
            this.o = a2;
            a2.a(this);
            aVar.b(this.o);
        }
        if (aVar.m() != null) {
            this.q = new dy5(this, aVar, aVar.m());
        }
    }

    @Override // com.oplus.aiunit.vision.mw5
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.b;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i < arrayList.size()) {
                a aVar = (a) arrayList.get(i);
                for (int i2 = 0; i2 < aVar.f6940a.size(); i2++) {
                    path.addPath(((iue) aVar.f6940a.get(i2)).getPath(), matrix);
                }
                i++;
            } else {
                RectF rectF2 = this.d;
                path.computeBounds(rectF2, false);
                float l = this.j.l() / 2.0f;
                rectF2.set(rectF2.left - l, rectF2.top - l, rectF2.right + l, rectF2.bottom + l);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                hgb.a();
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.mw5
    public void c(Canvas canvas, Matrix matrix, int i) {
        boolean z;
        boolean z2;
        float f;
        float f2;
        float f3;
        BlurMaskFilter blurMaskFilter;
        float[] fArr;
        float f4;
        lw1 lw1 = this;
        float[] fArr2 = s9n.d.get();
        boolean z3 = false;
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[2] = 37394.73f;
        fArr2[3] = 39575.234f;
        matrix.mapPoints(fArr2);
        if (fArr2[0] == fArr2[2] || fArr2[1] == fArr2[3]) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            hgb.a();
            return;
        }
        p3b p3b = lw1.k;
        float l = (((float) i) / 255.0f) * ((float) p3b.l(p3b.b(), p3b.d()));
        float f5 = 100.0f;
        PointF pointF = w0d.f11513a;
        int max = Math.max(0, Math.min(255, (int) ((l / 100.0f) * 255.0f)));
        lgb lgb = lw1.i;
        lgb.setAlpha(max);
        lgb.setStrokeWidth(s9n.e(matrix) * lw1.j.l());
        if (lgb.getStrokeWidth() <= 0.0f) {
            hgb.a();
            return;
        }
        ArrayList arrayList = lw1.l;
        if (arrayList.isEmpty()) {
            hgb.a();
        } else {
            float e = s9n.e(matrix);
            int i2 = 0;
            while (true) {
                int size = arrayList.size();
                fArr = lw1.h;
                if (i2 >= size) {
                    break;
                }
                float floatValue = ((Float) ((pq1) arrayList.get(i2)).f()).floatValue();
                fArr[i2] = floatValue;
                if (i2 % 2 == 0) {
                    if (floatValue < 1.0f) {
                        fArr[i2] = 1.0f;
                    }
                } else if (floatValue < 0.1f) {
                    fArr[i2] = 0.1f;
                }
                fArr[i2] = fArr[i2] * e;
                i2++;
            }
            d38 d38 = lw1.m;
            if (d38 == null) {
                f4 = 0.0f;
            } else {
                f4 = d38.f().floatValue() * e;
            }
            lgb.setPathEffect(new DashPathEffect(fArr, f4));
            hgb.a();
        }
        jan jan = lw1.n;
        if (jan != null) {
            lgb.setColorFilter((ColorFilter) jan.f());
        }
        pq1<Float, Float> pq1 = lw1.o;
        if (pq1 != null) {
            float floatValue2 = pq1.f().floatValue();
            if (floatValue2 == 0.0f) {
                lgb.setMaskFilter(null);
            } else if (floatValue2 != lw1.p) {
                com.oplus.anim.model.layer.a aVar = lw1.f;
                if (aVar.A == floatValue2) {
                    blurMaskFilter = aVar.B;
                } else {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(floatValue2 / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    aVar.B = blurMaskFilter2;
                    aVar.A = floatValue2;
                    blurMaskFilter = blurMaskFilter2;
                }
                lgb.setMaskFilter(blurMaskFilter);
            }
            lw1.p = floatValue2;
        }
        dy5 dy5 = lw1.q;
        if (dy5 != null) {
            dy5.a(lgb);
        }
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = lw1.g;
            if (i3 < arrayList2.size()) {
                a aVar2 = (a) arrayList2.get(i3);
                o1n o1n = aVar2.b;
                Path path = lw1.b;
                ArrayList arrayList3 = aVar2.f6940a;
                if (o1n != null) {
                    path.reset();
                    int size2 = arrayList3.size();
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        path.addPath(((iue) arrayList3.get(size2)).getPath(), matrix);
                    }
                    o1n o1n2 = aVar2.b;
                    float floatValue3 = o1n2.d.f().floatValue() / f5;
                    float floatValue4 = o1n2.e.f().floatValue() / f5;
                    float floatValue5 = o1n2.f.f().floatValue() / 360.0f;
                    if (floatValue3 >= 0.01f || floatValue4 <= 0.99f) {
                        PathMeasure pathMeasure = lw1.f6939a;
                        pathMeasure.setPath(path, z3);
                        float length = pathMeasure.getLength();
                        while (pathMeasure.nextContour()) {
                            length = pathMeasure.getLength() + length;
                        }
                        float f6 = floatValue5 * length;
                        float f7 = (floatValue3 * length) + f6;
                        float min = Math.min((floatValue4 * length) + f6, (f7 + length) - 1.0f);
                        int size3 = arrayList3.size() - 1;
                        float f8 = 0.0f;
                        while (size3 >= 0) {
                            Path path2 = lw1.c;
                            path2.set(((iue) arrayList3.get(size3)).getPath());
                            path2.transform(matrix);
                            pathMeasure.setPath(path2, z3);
                            float length2 = pathMeasure.getLength();
                            if (min > length) {
                                float f9 = min - length;
                                if (f9 < f8 + length2 && f8 < f9) {
                                    if (f7 > length) {
                                        f3 = (f7 - length) / length2;
                                    } else {
                                        f3 = 0.0f;
                                    }
                                    s9n.a(path2, f3, Math.min(f9 / length2, 1.0f), 0.0f);
                                    canvas.drawPath(path2, lgb);
                                    f8 += length2;
                                    size3--;
                                    lw1 = this;
                                    z3 = false;
                                }
                            }
                            float f10 = f8 + length2;
                            if (f10 >= f7 && f8 <= min) {
                                if (f10 > min || f7 >= f8) {
                                    if (f7 < f8) {
                                        f = 0.0f;
                                    } else {
                                        f = (f7 - f8) / length2;
                                    }
                                    if (min > f10) {
                                        f2 = 1.0f;
                                    } else {
                                        f2 = (min - f8) / length2;
                                    }
                                    s9n.a(path2, f, f2, 0.0f);
                                    canvas.drawPath(path2, lgb);
                                } else {
                                    canvas.drawPath(path2, lgb);
                                }
                            }
                            f8 += length2;
                            size3--;
                            lw1 = this;
                            z3 = false;
                        }
                        hgb.a();
                    } else {
                        canvas.drawPath(path, lgb);
                        hgb.a();
                    }
                    z2 = true;
                } else {
                    path.reset();
                    z2 = true;
                    for (int size4 = arrayList3.size() - 1; size4 >= 0; size4--) {
                        path.addPath(((iue) arrayList3.get(size4)).getPath(), matrix);
                    }
                    hgb.a();
                    canvas.drawPath(path, lgb);
                    hgb.a();
                }
                i3++;
                lw1 = this;
                z3 = false;
                f5 = 100.0f;
            } else {
                hgb.a();
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pq1.a
    public final void d() {
        this.e.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final void e(List<ds4> list, List<ds4> list2) {
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) list;
        a aVar = null;
        o1n o1n = null;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ds4 ds4 = (ds4) arrayList2.get(size);
            if (ds4 instanceof o1n) {
                o1n o1n2 = (o1n) ds4;
                if (o1n2.c == ShapeTrimPath.Type.INDIVIDUALLY) {
                    o1n = o1n2;
                }
            }
        }
        if (o1n != null) {
            o1n.b(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            arrayList = this.g;
            if (size2 < 0) {
                break;
            }
            ds4 ds42 = list2.get(size2);
            if (ds42 instanceof o1n) {
                o1n o1n3 = (o1n) ds42;
                if (o1n3.c == ShapeTrimPath.Type.INDIVIDUALLY) {
                    if (aVar != null) {
                        arrayList.add(aVar);
                    }
                    a aVar2 = new a(o1n3);
                    o1n3.b(this);
                    aVar = aVar2;
                }
            }
            if (ds42 instanceof iue) {
                if (aVar == null) {
                    aVar = new a(o1n);
                }
                aVar.f6940a.add((iue) ds42);
            }
        }
        if (aVar != null) {
            arrayList.add(aVar);
        }
    }

    @Override // com.oplus.aiunit.vision.yeb
    @CallSuper
    public void f(@Nullable a07 a07, Object obj) {
        if (obj == cz6.d) {
            this.k.k(a07);
        } else if (obj == cz6.s) {
            this.j.k(a07);
        } else {
            ColorFilter colorFilter = cz6.K;
            com.oplus.anim.model.layer.a aVar = this.f;
            if (obj == colorFilter) {
                jan jan = this.n;
                if (jan != null) {
                    aVar.p(jan);
                }
                if (a07 == null) {
                    this.n = null;
                    return;
                }
                jan jan2 = new jan(a07, null);
                this.n = jan2;
                jan2.a(this);
                aVar.b(this.n);
            } else if (obj == cz6.j) {
                pq1<Float, Float> pq1 = this.o;
                if (pq1 != null) {
                    pq1.k(a07);
                    return;
                }
                jan jan3 = new jan(a07, null);
                this.o = jan3;
                jan3.a(this);
                aVar.b(this.o);
            } else {
                Integer num = cz6.e;
                dy5 dy5 = this.q;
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

    @Override // com.oplus.aiunit.vision.yeb
    public final void h(web web, int i, ArrayList arrayList, web web2) {
        w0d.d(web, i, arrayList, web2, this);
    }
}
