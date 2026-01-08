package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.a;
import com.oplus.aiunit.vision.oq1;
import java.util.ArrayList;
import java.util.List;

/* compiled from: GradientFillContent.java */
/* loaded from: classes.dex */
public final class a99 implements nw5, oq1.a, bfb {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final String f1835a;
    public final boolean b;
    public final a c;
    public final Path f;
    public final GradientType j;
    public final u89 k;
    public final q3b l;
    public final fhh m;
    public final fhh n;
    @Nullable
    public kan o;
    @Nullable
    public kan p;
    public final g1c q;
    public final int r;
    public final LongSparseArray<LinearGradient> d = new LongSparseArray<>();
    public final LongSparseArray<RadialGradient> e = new LongSparseArray<>();
    public final mgb g = new mgb(1);
    public final RectF h = new RectF();
    public final ArrayList i = new ArrayList();

    public a99(g1c g1c, a aVar, y89 y89) {
        Path path = new Path();
        this.f = path;
        this.c = aVar;
        this.f1835a = y89.g;
        this.b = y89.h;
        this.q = g1c;
        this.j = y89.f12450a;
        path.setFillType(y89.b);
        this.r = (int) (g1c.b.b() / 32.0f);
        oq1<s89, s89> a2 = y89.c.a();
        this.k = (u89) a2;
        a2.a(this);
        aVar.b(a2);
        oq1<Integer, Integer> a3 = y89.d.a();
        this.l = (q3b) a3;
        a3.a(this);
        aVar.b(a3);
        oq1<PointF, PointF> a4 = y89.e.a();
        this.m = (fhh) a4;
        a4.a(this);
        aVar.b(a4);
        oq1<PointF, PointF> a5 = y89.f.a();
        this.n = (fhh) a5;
        a5.a(this);
        aVar.b(a5);
    }

    @Override // com.oplus.aiunit.vision.nw5
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.f;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.i;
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

    public final int[] b(int[] iArr) {
        kan kan = this.p;
        if (kan != null) {
            Integer[] numArr = (Integer[]) kan.f();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r9v0, resolved type: androidx.collection.LongSparseArray<android.graphics.RadialGradient> */
    /* JADX DEBUG: Multi-variable search result rejected for r9v1, resolved type: androidx.collection.LongSparseArray<android.graphics.LinearGradient> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.nw5
    public final void c(Canvas canvas, Matrix matrix, int i) {
        Shader shader;
        if (!this.b) {
            Path path = this.f;
            path.reset();
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.i;
                if (i2 >= arrayList.size()) {
                    break;
                }
                path.addPath(((jue) arrayList.get(i2)).getPath(), matrix);
                i2++;
            }
            path.computeBounds(this.h, false);
            GradientType gradientType = GradientType.LINEAR;
            GradientType gradientType2 = this.j;
            u89 u89 = this.k;
            fhh fhh = this.n;
            fhh fhh2 = this.m;
            if (gradientType2 == gradientType) {
                long h = (long) h();
                LongSparseArray<LinearGradient> longSparseArray = this.d;
                shader = (LinearGradient) longSparseArray.get(h);
                if (shader == null) {
                    PointF f = fhh2.f();
                    PointF f2 = fhh.f();
                    s89 f3 = u89.f();
                    shader = new LinearGradient(f.x, f.y, f2.x, f2.y, b(f3.b), f3.f9796a, Shader.TileMode.CLAMP);
                    longSparseArray.put(h, shader);
                }
            } else {
                long h2 = (long) h();
                LongSparseArray<RadialGradient> longSparseArray2 = this.e;
                shader = (RadialGradient) longSparseArray2.get(h2);
                if (shader == null) {
                    PointF f4 = fhh2.f();
                    PointF f5 = fhh.f();
                    s89 f6 = u89.f();
                    int[] b = b(f6.b);
                    float[] fArr = f6.f9796a;
                    float f7 = f4.x;
                    float f8 = f4.y;
                    float hypot = (float) Math.hypot((double) (f5.x - f7), (double) (f5.y - f8));
                    if (hypot <= 0.0f) {
                        hypot = 0.001f;
                    }
                    shader = new RadialGradient(f7, f8, hypot, b, fArr, Shader.TileMode.CLAMP);
                    longSparseArray2.put(h2, shader);
                }
            }
            shader.setLocalMatrix(matrix);
            mgb mgb = this.g;
            mgb.setShader(shader);
            kan kan = this.o;
            if (kan != null) {
                mgb.setColorFilter((ColorFilter) kan.f());
            }
            int intValue = (int) ((((((float) i) / 255.0f) * ((float) this.l.f().intValue())) / 100.0f) * 255.0f);
            PointF pointF = x0d.f11925a;
            mgb.setAlpha(Math.max(0, Math.min(255, intValue)));
            canvas.drawPath(path, mgb);
            jgb.a();
        }
    }

    @Override // com.oplus.aiunit.vision.oq1.a
    public final void d() {
        this.q.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.es4
    public final void e(List<es4> list, List<es4> list2) {
        for (int i = 0; i < list2.size(); i++) {
            es4 es4 = list2.get(i);
            if (es4 instanceof jue) {
                this.i.add((jue) es4);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zeb
    public final void f(xeb xeb, int i, ArrayList arrayList, xeb xeb2) {
        x0d.d(xeb, i, arrayList, xeb2, this);
    }

    @Override // com.oplus.aiunit.vision.zeb
    public final void g(@Nullable r1c r1c, Object obj) {
        if (obj == m1c.d) {
            this.l.k(r1c);
            return;
        }
        ColorFilter colorFilter = m1c.E;
        a aVar = this.c;
        if (obj == colorFilter) {
            kan kan = this.o;
            if (kan != null) {
                aVar.m(kan);
            }
            if (r1c == null) {
                this.o = null;
                return;
            }
            kan kan2 = new kan(r1c, null);
            this.o = kan2;
            kan2.a(this);
            aVar.b(this.o);
        } else if (obj == m1c.F) {
            kan kan3 = this.p;
            if (kan3 != null) {
                aVar.m(kan3);
            }
            if (r1c == null) {
                this.p = null;
                return;
            }
            this.d.clear();
            this.e.clear();
            kan kan4 = new kan(r1c, null);
            this.p = kan4;
            kan4.a(this);
            aVar.b(this.p);
        }
    }

    @Override // com.oplus.aiunit.vision.es4
    public final String getName() {
        return this.f1835a;
    }

    public final int h() {
        int i;
        float f = this.m.d;
        float f2 = (float) this.r;
        int round = Math.round(f * f2);
        int round2 = Math.round(this.n.d * f2);
        int round3 = Math.round(this.k.d * f2);
        if (round != 0) {
            i = round * 527;
        } else {
            i = 17;
        }
        if (round2 != 0) {
            i = i * 31 * round2;
        }
        if (round3 != 0) {
            return i * 31 * round3;
        }
        return i;
    }
}
