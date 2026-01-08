package com.oplus.aiunit.vision;

import android.graphics.BlurMaskFilter;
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
import com.oplus.aiunit.vision.pq1;
import com.oplus.anim.model.content.GradientType;
import com.oplus.anim.model.layer.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: GradientFillContent.java */
/* loaded from: classes7.dex */
public final class z89 implements mw5, pq1.a, afb {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final String f12889a;
    public final boolean b;
    public final a c;
    public final Path f;
    public final GradientType j;
    public final t89 k;
    public final p3b l;
    public final ehh m;
    public final ehh n;
    @Nullable
    public jan o;
    @Nullable
    public jan p;
    public final az6 q;
    public final int r;
    @Nullable
    public pq1<Float, Float> s;
    @Nullable
    public final dy5 u;
    public final LongSparseArray<LinearGradient> d = new LongSparseArray<>();
    public final LongSparseArray<RadialGradient> e = new LongSparseArray<>();
    public final lgb g = new lgb(1);
    public final RectF h = new RectF();
    public final ArrayList i = new ArrayList();
    public float t = 0.0f;

    public z89(az6 az6, ky6 ky6, a aVar, x89 x89) {
        Path path = new Path();
        this.f = path;
        this.c = aVar;
        this.f12889a = x89.g;
        this.b = x89.h;
        this.q = az6;
        this.j = x89.f12008a;
        path.setFillType(x89.b);
        this.r = (int) (ky6.b() / 32.0f);
        pq1<r89, r89> a2 = x89.c.a();
        this.k = (t89) a2;
        a2.a(this);
        aVar.b(a2);
        pq1<Integer, Integer> a3 = x89.d.a();
        this.l = (p3b) a3;
        a3.a(this);
        aVar.b(a3);
        pq1<PointF, PointF> a4 = x89.e.a();
        this.m = (ehh) a4;
        a4.a(this);
        aVar.b(a4);
        pq1<PointF, PointF> a5 = x89.f.a();
        this.n = (ehh) a5;
        a5.a(this);
        aVar.b(a5);
        if (aVar.l() != null) {
            pq1<Float, Float> a6 = aVar.l().f7469a.a();
            this.s = a6;
            a6.a(this);
            aVar.b(this.s);
        }
        if (aVar.m() != null) {
            this.u = new dy5(this, aVar, aVar.m());
        }
    }

    @Override // com.oplus.aiunit.vision.mw5
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.f;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.i;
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

    public final int[] b(int[] iArr) {
        jan jan = this.p;
        if (jan != null) {
            Integer[] numArr = (Integer[]) jan.f();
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

    /* JADX DEBUG: Multi-variable search result rejected for r10v0, resolved type: androidx.collection.LongSparseArray<android.graphics.RadialGradient> */
    /* JADX DEBUG: Multi-variable search result rejected for r10v1, resolved type: androidx.collection.LongSparseArray<android.graphics.LinearGradient> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.mw5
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
                path.addPath(((iue) arrayList.get(i2)).getPath(), matrix);
                i2++;
            }
            path.computeBounds(this.h, false);
            GradientType gradientType = GradientType.LINEAR;
            GradientType gradientType2 = this.j;
            t89 t89 = this.k;
            ehh ehh = this.n;
            ehh ehh2 = this.m;
            if (gradientType2 == gradientType) {
                long i3 = (long) i();
                LongSparseArray<LinearGradient> longSparseArray = this.d;
                shader = (LinearGradient) longSparseArray.get(i3);
                if (shader == null) {
                    PointF f = ehh2.f();
                    PointF f2 = ehh.f();
                    r89 f3 = t89.f();
                    shader = new LinearGradient(f.x, f.y, f2.x, f2.y, b(f3.b), f3.f9328a, Shader.TileMode.CLAMP);
                    longSparseArray.put(i3, shader);
                }
            } else {
                long i4 = (long) i();
                LongSparseArray<RadialGradient> longSparseArray2 = this.e;
                shader = (RadialGradient) longSparseArray2.get(i4);
                if (shader == null) {
                    PointF f4 = ehh2.f();
                    PointF f5 = ehh.f();
                    r89 f6 = t89.f();
                    int[] b = b(f6.b);
                    float[] fArr = f6.f9328a;
                    float f7 = f4.x;
                    float f8 = f4.y;
                    float hypot = (float) Math.hypot((double) (f5.x - f7), (double) (f5.y - f8));
                    if (hypot <= 0.0f) {
                        hypot = 0.001f;
                    }
                    shader = new RadialGradient(f7, f8, hypot, b, fArr, Shader.TileMode.CLAMP);
                    longSparseArray2.put(i4, shader);
                }
            }
            shader.setLocalMatrix(matrix);
            lgb lgb = this.g;
            lgb.setShader(shader);
            jan jan = this.o;
            if (jan != null) {
                lgb.setColorFilter((ColorFilter) jan.f());
            }
            pq1<Float, Float> pq1 = this.s;
            if (pq1 != null) {
                float floatValue = pq1.f().floatValue();
                if (floatValue == 0.0f) {
                    lgb.setMaskFilter(null);
                } else if (floatValue != this.t) {
                    lgb.setMaskFilter(new BlurMaskFilter(floatValue, BlurMaskFilter.Blur.NORMAL));
                }
                this.t = floatValue;
            }
            dy5 dy5 = this.u;
            if (dy5 != null) {
                dy5.a(lgb);
            }
            int intValue = (int) ((((((float) i) / 255.0f) * ((float) this.l.f().intValue())) / 100.0f) * 255.0f);
            PointF pointF = w0d.f11513a;
            lgb.setAlpha(Math.max(0, Math.min(255, intValue)));
            canvas.drawPath(path, lgb);
            hgb.a();
        }
    }

    @Override // com.oplus.aiunit.vision.pq1.a
    public final void d() {
        this.q.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final void e(List<ds4> list, List<ds4> list2) {
        for (int i = 0; i < list2.size(); i++) {
            ds4 ds4 = list2.get(i);
            if (ds4 instanceof iue) {
                this.i.add((iue) ds4);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yeb
    public final void f(@Nullable a07 a07, Object obj) {
        if (obj == cz6.d) {
            this.l.k(a07);
            return;
        }
        ColorFilter colorFilter = cz6.K;
        a aVar = this.c;
        if (obj == colorFilter) {
            jan jan = this.o;
            if (jan != null) {
                aVar.p(jan);
            }
            if (a07 == null) {
                this.o = null;
                return;
            }
            jan jan2 = new jan(a07, null);
            this.o = jan2;
            jan2.a(this);
            aVar.b(this.o);
        } else if (obj == cz6.L) {
            jan jan3 = this.p;
            if (jan3 != null) {
                aVar.p(jan3);
            }
            if (a07 == null) {
                this.p = null;
                return;
            }
            this.d.clear();
            this.e.clear();
            jan jan4 = new jan(a07, null);
            this.p = jan4;
            jan4.a(this);
            aVar.b(this.p);
        } else if (obj == cz6.j) {
            pq1<Float, Float> pq1 = this.s;
            if (pq1 != null) {
                pq1.k(a07);
                return;
            }
            jan jan5 = new jan(a07, null);
            this.s = jan5;
            jan5.a(this);
            aVar.b(this.s);
        } else {
            Integer num = cz6.e;
            dy5 dy5 = this.u;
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

    @Override // com.oplus.aiunit.vision.ds4
    public final String getName() {
        return this.f12889a;
    }

    @Override // com.oplus.aiunit.vision.yeb
    public final void h(web web, int i, ArrayList arrayList, web web2) {
        w0d.d(web, i, arrayList, web2, this);
    }

    public final int i() {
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
