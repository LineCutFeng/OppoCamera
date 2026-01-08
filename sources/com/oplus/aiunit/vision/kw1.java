package com.oplus.aiunit.vision;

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
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.oplus.aiunit.vision.oq1;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BaseStrokeContent.java */
/* loaded from: classes.dex */
public abstract class kw1 implements oq1.a, bfb, nw5 {
    public final g1c e;
    public final com.airbnb.lottie.model.layer.a f;
    public final float[] h;
    public final mgb i;
    public final e38 j;
    public final q3b k;
    public final ArrayList l;
    @Nullable
    public final e38 m;
    @Nullable
    public kan n;

    /* renamed from: a  reason: collision with root package name */
    public final PathMeasure f6489a = new PathMeasure();
    public final Path b = new Path();
    public final Path c = new Path();
    public final RectF d = new RectF();
    public final ArrayList g = new ArrayList();

    /* compiled from: BaseStrokeContent.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList f6490a = new ArrayList();
        @Nullable
        public final p1n b;

        public a(p1n p1n) {
            this.b = p1n;
        }
    }

    public kw1(g1c g1c, com.airbnb.lottie.model.layer.a aVar, Paint.Cap cap, Paint.Join join, float f, yv0 yv0, uv0 uv0, List<uv0> list, uv0 uv02) {
        mgb mgb = new mgb(1);
        this.i = mgb;
        this.e = g1c;
        this.f = aVar;
        mgb.setStyle(Paint.Style.STROKE);
        mgb.setStrokeCap(cap);
        mgb.setStrokeJoin(join);
        mgb.setStrokeMiter(f);
        this.k = (q3b) yv0.a();
        this.j = (e38) uv0.a();
        if (uv02 == null) {
            this.m = null;
        } else {
            this.m = (e38) uv02.a();
        }
        this.l = new ArrayList(list.size());
        this.h = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.l.add(list.get(i).a());
        }
        aVar.b(this.k);
        aVar.b(this.j);
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            aVar.b((oq1) this.l.get(i2));
        }
        e38 e38 = this.m;
        if (e38 != null) {
            aVar.b(e38);
        }
        this.k.a(this);
        this.j.a(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((oq1) this.l.get(i3)).a(this);
        }
        e38 e382 = this.m;
        if (e382 != null) {
            e382.a(this);
        }
    }

    @Override // com.oplus.aiunit.vision.nw5
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.b;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i < arrayList.size()) {
                a aVar = (a) arrayList.get(i);
                for (int i2 = 0; i2 < aVar.f6490a.size(); i2++) {
                    path.addPath(((jue) aVar.f6490a.get(i2)).getPath(), matrix);
                }
                i++;
            } else {
                RectF rectF2 = this.d;
                path.computeBounds(rectF2, false);
                float l = this.j.l() / 2.0f;
                rectF2.set(rectF2.left - l, rectF2.top - l, rectF2.right + l, rectF2.bottom + l);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                jgb.a();
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.nw5
    public void c(Canvas canvas, Matrix matrix, int i) {
        boolean z;
        boolean z2;
        float f;
        float f2;
        float f3;
        float[] fArr;
        float f4;
        kw1 kw1 = this;
        float[] fArr2 = q9n.d.get();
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
            jgb.a();
            return;
        }
        q3b q3b = kw1.k;
        float l = (((float) i) / 255.0f) * ((float) q3b.l(q3b.b(), q3b.d()));
        float f5 = 100.0f;
        PointF pointF = x0d.f11925a;
        int max = Math.max(0, Math.min(255, (int) ((l / 100.0f) * 255.0f)));
        mgb mgb = kw1.i;
        mgb.setAlpha(max);
        mgb.setStrokeWidth(q9n.d(matrix) * kw1.j.l());
        if (mgb.getStrokeWidth() <= 0.0f) {
            jgb.a();
            return;
        }
        ArrayList arrayList = kw1.l;
        if (arrayList.isEmpty()) {
            jgb.a();
        } else {
            float d = q9n.d(matrix);
            int i2 = 0;
            while (true) {
                int size = arrayList.size();
                fArr = kw1.h;
                if (i2 >= size) {
                    break;
                }
                float floatValue = ((Float) ((oq1) arrayList.get(i2)).f()).floatValue();
                fArr[i2] = floatValue;
                if (i2 % 2 == 0) {
                    if (floatValue < 1.0f) {
                        fArr[i2] = 1.0f;
                    }
                } else if (floatValue < 0.1f) {
                    fArr[i2] = 0.1f;
                }
                fArr[i2] = fArr[i2] * d;
                i2++;
            }
            e38 e38 = kw1.m;
            if (e38 == null) {
                f4 = 0.0f;
            } else {
                f4 = e38.f().floatValue() * d;
            }
            mgb.setPathEffect(new DashPathEffect(fArr, f4));
            jgb.a();
        }
        kan kan = kw1.n;
        if (kan != null) {
            mgb.setColorFilter((ColorFilter) kan.f());
        }
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = kw1.g;
            if (i3 < arrayList2.size()) {
                a aVar = (a) arrayList2.get(i3);
                p1n p1n = aVar.b;
                Path path = kw1.b;
                ArrayList arrayList3 = aVar.f6490a;
                if (p1n != null) {
                    path.reset();
                    int size2 = arrayList3.size();
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        path.addPath(((jue) arrayList3.get(size2)).getPath(), matrix);
                    }
                    PathMeasure pathMeasure = kw1.f6489a;
                    pathMeasure.setPath(path, z3);
                    float length = pathMeasure.getLength();
                    while (pathMeasure.nextContour()) {
                        length += pathMeasure.getLength();
                    }
                    p1n p1n2 = aVar.b;
                    float floatValue2 = (p1n2.f.f().floatValue() * length) / 360.0f;
                    float floatValue3 = ((p1n2.d.f().floatValue() * length) / f5) + floatValue2;
                    float floatValue4 = ((p1n2.e.f().floatValue() * length) / f5) + floatValue2;
                    int size3 = arrayList3.size() - 1;
                    float f6 = 0.0f;
                    while (size3 >= 0) {
                        Path path2 = kw1.c;
                        path2.set(((jue) arrayList3.get(size3)).getPath());
                        path2.transform(matrix);
                        pathMeasure.setPath(path2, z3);
                        float length2 = pathMeasure.getLength();
                        if (floatValue4 > length) {
                            float f7 = floatValue4 - length;
                            if (f7 < f6 + length2 && f6 < f7) {
                                if (floatValue3 > length) {
                                    f3 = (floatValue3 - length) / length2;
                                } else {
                                    f3 = 0.0f;
                                }
                                q9n.a(path2, f3, Math.min(f7 / length2, 1.0f), 0.0f);
                                canvas.drawPath(path2, mgb);
                                f6 += length2;
                                size3--;
                                kw1 = this;
                                z3 = false;
                            }
                        }
                        float f8 = f6 + length2;
                        if (f8 >= floatValue3 && f6 <= floatValue4) {
                            if (f8 > floatValue4 || floatValue3 >= f6) {
                                if (floatValue3 < f6) {
                                    f = 0.0f;
                                } else {
                                    f = (floatValue3 - f6) / length2;
                                }
                                if (floatValue4 > f8) {
                                    f2 = 1.0f;
                                } else {
                                    f2 = (floatValue4 - f6) / length2;
                                }
                                q9n.a(path2, f, f2, 0.0f);
                                canvas.drawPath(path2, mgb);
                            } else {
                                canvas.drawPath(path2, mgb);
                            }
                        }
                        f6 += length2;
                        size3--;
                        kw1 = this;
                        z3 = false;
                    }
                    jgb.a();
                    z2 = true;
                } else {
                    path.reset();
                    z2 = true;
                    for (int size4 = arrayList3.size() - 1; size4 >= 0; size4--) {
                        path.addPath(((jue) arrayList3.get(size4)).getPath(), matrix);
                    }
                    jgb.a();
                    canvas.drawPath(path, mgb);
                    jgb.a();
                }
                i3++;
                kw1 = this;
                z3 = false;
                f5 = 100.0f;
            } else {
                jgb.a();
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.oq1.a
    public final void d() {
        this.e.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.es4
    public final void e(List<es4> list, List<es4> list2) {
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) list;
        a aVar = null;
        p1n p1n = null;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            es4 es4 = (es4) arrayList2.get(size);
            if (es4 instanceof p1n) {
                p1n p1n2 = (p1n) es4;
                if (p1n2.c == ShapeTrimPath.Type.INDIVIDUALLY) {
                    p1n = p1n2;
                }
            }
        }
        if (p1n != null) {
            p1n.b(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            arrayList = this.g;
            if (size2 < 0) {
                break;
            }
            es4 es42 = list2.get(size2);
            if (es42 instanceof p1n) {
                p1n p1n3 = (p1n) es42;
                if (p1n3.c == ShapeTrimPath.Type.INDIVIDUALLY) {
                    if (aVar != null) {
                        arrayList.add(aVar);
                    }
                    a aVar2 = new a(p1n3);
                    p1n3.b(this);
                    aVar = aVar2;
                }
            }
            if (es42 instanceof jue) {
                if (aVar == null) {
                    aVar = new a(p1n);
                }
                aVar.f6490a.add((jue) es42);
            }
        }
        if (aVar != null) {
            arrayList.add(aVar);
        }
    }

    @Override // com.oplus.aiunit.vision.zeb
    public final void f(xeb xeb, int i, ArrayList arrayList, xeb xeb2) {
        x0d.d(xeb, i, arrayList, xeb2, this);
    }

    @Override // com.oplus.aiunit.vision.zeb
    @CallSuper
    public void g(@Nullable r1c r1c, Object obj) {
        if (obj == m1c.d) {
            this.k.k(r1c);
        } else if (obj == m1c.q) {
            this.j.k(r1c);
        } else if (obj == m1c.E) {
            kan kan = this.n;
            com.airbnb.lottie.model.layer.a aVar = this.f;
            if (kan != null) {
                aVar.m(kan);
            }
            if (r1c == null) {
                this.n = null;
                return;
            }
            kan kan2 = new kan(r1c, null);
            this.n = kan2;
            kan2.a(this);
            aVar.b(this.n);
        }
    }
}
