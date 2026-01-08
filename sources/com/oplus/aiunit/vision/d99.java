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
import com.oplus.anim.model.content.GradientType;
import com.oplus.anim.model.layer.a;

/* compiled from: GradientStrokeContent.java */
/* loaded from: classes7.dex */
public final class d99 extends lw1 {
    public final ehh A;
    @Nullable
    public jan B;
    public final String r;
    public final boolean s;
    public final LongSparseArray<LinearGradient> t = new LongSparseArray<>();
    public final LongSparseArray<RadialGradient> u = new LongSparseArray<>();
    public final RectF v = new RectF();
    public final GradientType w;
    public final int x;
    public final t89 y;
    public final ehh z;

    public d99(az6 az6, a aVar, com.oplus.anim.model.content.a aVar2) {
        super(az6, aVar, aVar2.h.toPaintCap(), aVar2.i.toPaintJoin(), aVar2.j, aVar2.d, aVar2.g, aVar2.k, aVar2.l);
        this.r = aVar2.f13220a;
        this.w = aVar2.b;
        this.s = aVar2.m;
        this.x = (int) (az6.f2156a.b() / 32.0f);
        pq1<r89, r89> a2 = aVar2.c.a();
        this.y = (t89) a2;
        a2.a(this);
        aVar.b(a2);
        pq1<PointF, PointF> a3 = aVar2.e.a();
        this.z = (ehh) a3;
        a3.a(this);
        aVar.b(a3);
        pq1<PointF, PointF> a4 = aVar2.f.a();
        this.A = (ehh) a4;
        a4.a(this);
        aVar.b(a4);
    }

    public final int[] b(int[] iArr) {
        jan jan = this.B;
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

    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: androidx.collection.LongSparseArray<android.graphics.RadialGradient> */
    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: androidx.collection.LongSparseArray<android.graphics.LinearGradient> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.lw1, com.oplus.aiunit.vision.mw5
    public final void c(Canvas canvas, Matrix matrix, int i) {
        Shader shader;
        if (!this.s) {
            a(this.v, matrix, false);
            GradientType gradientType = GradientType.LINEAR;
            GradientType gradientType2 = this.w;
            t89 t89 = this.y;
            ehh ehh = this.A;
            ehh ehh2 = this.z;
            if (gradientType2 == gradientType) {
                long i2 = (long) i();
                LongSparseArray<LinearGradient> longSparseArray = this.t;
                shader = (LinearGradient) longSparseArray.get(i2);
                if (shader == null) {
                    PointF f = ehh2.f();
                    PointF f2 = ehh.f();
                    r89 f3 = t89.f();
                    shader = new LinearGradient(f.x, f.y, f2.x, f2.y, b(f3.b), f3.f9328a, Shader.TileMode.CLAMP);
                    longSparseArray.put(i2, shader);
                }
            } else {
                long i3 = (long) i();
                LongSparseArray<RadialGradient> longSparseArray2 = this.u;
                shader = (RadialGradient) longSparseArray2.get(i3);
                if (shader == null) {
                    PointF f4 = ehh2.f();
                    PointF f5 = ehh.f();
                    r89 f6 = t89.f();
                    int[] b = b(f6.b);
                    float[] fArr = f6.f9328a;
                    float f7 = f4.x;
                    float f8 = f4.y;
                    shader = new RadialGradient(f7, f8, (float) Math.hypot((double) (f5.x - f7), (double) (f5.y - f8)), b, fArr, Shader.TileMode.CLAMP);
                    longSparseArray2.put(i3, shader);
                }
            }
            shader.setLocalMatrix(matrix);
            this.i.setShader(shader);
            super.c(canvas, matrix, i);
        }
    }

    @Override // com.oplus.aiunit.vision.lw1, com.oplus.aiunit.vision.yeb
    public final void f(@Nullable a07 a07, Object obj) {
        super.f(a07, obj);
        if (obj == cz6.L) {
            jan jan = this.B;
            a aVar = this.f;
            if (jan != null) {
                aVar.p(jan);
            }
            if (a07 == null) {
                this.B = null;
                return;
            }
            jan jan2 = new jan(a07, null);
            this.B = jan2;
            jan2.a(this);
            aVar.b(this.B);
        }
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final String getName() {
        return this.r;
    }

    public final int i() {
        int i;
        float f = this.z.d;
        float f2 = (float) this.x;
        int round = Math.round(f * f2);
        int round2 = Math.round(this.A.d * f2);
        int round3 = Math.round(this.y.d * f2);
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
