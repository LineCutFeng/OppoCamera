package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.a;

/* compiled from: GradientStrokeContent.java */
/* loaded from: classes.dex */
public final class e99 extends kw1 {
    public final String o;
    public final boolean p;
    public final LongSparseArray<LinearGradient> q = new LongSparseArray<>();
    public final LongSparseArray<RadialGradient> r = new LongSparseArray<>();
    public final RectF s = new RectF();
    public final GradientType t;
    public final int u;
    public final u89 v;
    public final fhh w;
    public final fhh x;
    @Nullable
    public kan y;

    public e99(g1c g1c, a aVar, com.airbnb.lottie.model.content.a aVar2) {
        super(g1c, aVar, aVar2.h.toPaintCap(), aVar2.i.toPaintJoin(), aVar2.j, aVar2.d, aVar2.g, aVar2.k, aVar2.l);
        this.o = aVar2.f466a;
        this.t = aVar2.b;
        this.p = aVar2.m;
        this.u = (int) (g1c.b.b() / 32.0f);
        oq1<s89, s89> a2 = aVar2.c.a();
        this.v = (u89) a2;
        a2.a(this);
        aVar.b(a2);
        oq1<PointF, PointF> a3 = aVar2.e.a();
        this.w = (fhh) a3;
        a3.a(this);
        aVar.b(a3);
        oq1<PointF, PointF> a4 = aVar2.f.a();
        this.x = (fhh) a4;
        a4.a(this);
        aVar.b(a4);
    }

    public final int[] b(int[] iArr) {
        kan kan = this.y;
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

    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: androidx.collection.LongSparseArray<android.graphics.RadialGradient> */
    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: androidx.collection.LongSparseArray<android.graphics.LinearGradient> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.kw1, com.oplus.aiunit.vision.nw5
    public final void c(Canvas canvas, Matrix matrix, int i) {
        Shader shader;
        if (!this.p) {
            a(this.s, matrix, false);
            GradientType gradientType = GradientType.LINEAR;
            GradientType gradientType2 = this.t;
            u89 u89 = this.v;
            fhh fhh = this.x;
            fhh fhh2 = this.w;
            if (gradientType2 == gradientType) {
                long h = (long) h();
                LongSparseArray<LinearGradient> longSparseArray = this.q;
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
                LongSparseArray<RadialGradient> longSparseArray2 = this.r;
                shader = (RadialGradient) longSparseArray2.get(h2);
                if (shader == null) {
                    PointF f4 = fhh2.f();
                    PointF f5 = fhh.f();
                    s89 f6 = u89.f();
                    int[] b = b(f6.b);
                    float[] fArr = f6.f9796a;
                    float f7 = f4.x;
                    float f8 = f4.y;
                    shader = new RadialGradient(f7, f8, (float) Math.hypot((double) (f5.x - f7), (double) (f5.y - f8)), b, fArr, Shader.TileMode.CLAMP);
                    longSparseArray2.put(h2, shader);
                }
            }
            shader.setLocalMatrix(matrix);
            this.i.setShader(shader);
            super.c(canvas, matrix, i);
        }
    }

    @Override // com.oplus.aiunit.vision.kw1, com.oplus.aiunit.vision.zeb
    public final void g(@Nullable r1c r1c, Object obj) {
        super.g(r1c, obj);
        if (obj == m1c.F) {
            kan kan = this.y;
            a aVar = this.f;
            if (kan != null) {
                aVar.m(kan);
            }
            if (r1c == null) {
                this.y = null;
                return;
            }
            kan kan2 = new kan(r1c, null);
            this.y = kan2;
            kan2.a(this);
            aVar.b(this.y);
        }
    }

    @Override // com.oplus.aiunit.vision.es4
    public final String getName() {
        return this.o;
    }

    public final int h() {
        int i;
        float f = this.w.d;
        float f2 = (float) this.u;
        int round = Math.round(f * f2);
        int round2 = Math.round(this.x.d * f2);
        int round3 = Math.round(this.v.d * f2);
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
