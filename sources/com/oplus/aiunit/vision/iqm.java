package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.pq1;
import com.oplus.anim.model.layer.a;
import java.util.Collections;

/* compiled from: TransformKeyframeAnimation.java */
/* loaded from: classes7.dex */
public final class iqm {

    /* renamed from: a  reason: collision with root package name */
    public final Matrix f5605a = new Matrix();
    public final Matrix b;
    public final Matrix c;
    public final Matrix d;
    public final float[] e;
    @Nullable
    public pq1<PointF, PointF> f;
    @Nullable
    public pq1<?, PointF> g;
    @Nullable
    public pq1<pdj, pdj> h;
    @Nullable
    public pq1<Float, Float> i;
    @Nullable
    public pq1<Integer, Integer> j;
    @Nullable
    public d38 k;
    @Nullable
    public d38 l;
    @Nullable
    public pq1<?, Float> m;
    @Nullable
    public pq1<?, Float> n;

    public iqm(qw0 qw0) {
        pq1<PointF, PointF> pq1;
        pq1<PointF, PointF> pq12;
        pq1<pdj, pdj> pq13;
        pq1<Float, Float> pq14;
        d38 d38;
        d38 d382;
        s0k s0k = qw0.f9191a;
        if (s0k == null) {
            pq1 = null;
        } else {
            pq1 = s0k.a();
        }
        this.f = pq1;
        uw0<PointF, PointF> uw0 = qw0.b;
        if (uw0 == null) {
            pq12 = null;
        } else {
            pq12 = uw0.a();
        }
        this.g = pq12;
        ew0 ew0 = qw0.c;
        if (ew0 == null) {
            pq13 = null;
        } else {
            pq13 = ew0.a();
        }
        this.h = pq13;
        tv0 tv0 = qw0.d;
        if (tv0 == null) {
            pq14 = null;
        } else {
            pq14 = tv0.a();
        }
        this.i = pq14;
        tv0 tv02 = qw0.f;
        if (tv02 == null) {
            d38 = null;
        } else {
            d38 = (d38) tv02.a();
        }
        this.k = d38;
        if (d38 != null) {
            this.b = new Matrix();
            this.c = new Matrix();
            this.d = new Matrix();
            this.e = new float[9];
        } else {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
        }
        tv0 tv03 = qw0.g;
        if (tv03 == null) {
            d382 = null;
        } else {
            d382 = (d38) tv03.a();
        }
        this.l = d382;
        xv0 xv0 = qw0.e;
        if (xv0 != null) {
            this.j = xv0.a();
        }
        tv0 tv04 = qw0.h;
        if (tv04 != null) {
            this.m = tv04.a();
        } else {
            this.m = null;
        }
        tv0 tv05 = qw0.i;
        if (tv05 != null) {
            this.n = tv05.a();
        } else {
            this.n = null;
        }
    }

    public final void a(a aVar) {
        aVar.b(this.j);
        aVar.b(this.m);
        aVar.b(this.n);
        aVar.b(this.f);
        aVar.b(this.g);
        aVar.b(this.h);
        aVar.b(this.i);
        aVar.b(this.k);
        aVar.b(this.l);
    }

    public final void b(pq1.a aVar) {
        pq1<Integer, Integer> pq1 = this.j;
        if (pq1 != null) {
            pq1.a(aVar);
        }
        pq1<?, Float> pq12 = this.m;
        if (pq12 != null) {
            pq12.a(aVar);
        }
        pq1<?, Float> pq13 = this.n;
        if (pq13 != null) {
            pq13.a(aVar);
        }
        pq1<PointF, PointF> pq14 = this.f;
        if (pq14 != null) {
            pq14.a(aVar);
        }
        pq1<?, PointF> pq15 = this.g;
        if (pq15 != null) {
            pq15.a(aVar);
        }
        pq1<pdj, pdj> pq16 = this.h;
        if (pq16 != null) {
            pq16.a(aVar);
        }
        pq1<Float, Float> pq17 = this.i;
        if (pq17 != null) {
            pq17.a(aVar);
        }
        d38 d38 = this.k;
        if (d38 != null) {
            d38.a(aVar);
        }
        d38 d382 = this.l;
        if (d382 != null) {
            d382.a(aVar);
        }
    }

    public final boolean c(@Nullable a07 a07, Object obj) {
        if (obj == cz6.f) {
            pq1<PointF, PointF> pq1 = this.f;
            if (pq1 == null) {
                this.f = new jan(a07, new PointF());
                return true;
            }
            pq1.k(a07);
            return true;
        } else if (obj == cz6.g) {
            pq1<?, PointF> pq12 = this.g;
            if (pq12 == null) {
                this.g = new jan(a07, new PointF());
                return true;
            }
            pq12.k(a07);
            return true;
        } else {
            if (obj == cz6.h) {
                pq1<?, PointF> pq13 = this.g;
                if (pq13 instanceof a4l) {
                    a4l a4l = (a4l) pq13;
                    a07<Float> a072 = a4l.m;
                    a4l.m = a07;
                    return true;
                }
            }
            if (obj == cz6.i) {
                pq1<?, PointF> pq14 = this.g;
                if (pq14 instanceof a4l) {
                    a4l a4l2 = (a4l) pq14;
                    a07<Float> a073 = a4l2.n;
                    a4l2.n = a07;
                    return true;
                }
            }
            if (obj == cz6.o) {
                pq1<pdj, pdj> pq15 = this.h;
                if (pq15 == null) {
                    this.h = new jan(a07, new pdj());
                    return true;
                }
                pq15.k(a07);
                return true;
            } else if (obj == cz6.p) {
                pq1<Float, Float> pq16 = this.i;
                if (pq16 == null) {
                    this.i = new jan(a07, Float.valueOf(0.0f));
                    return true;
                }
                pq16.k(a07);
                return true;
            } else if (obj == cz6.c) {
                pq1<Integer, Integer> pq17 = this.j;
                if (pq17 == null) {
                    this.j = new jan(a07, 100);
                    return true;
                }
                pq17.k(a07);
                return true;
            } else if (obj == cz6.C) {
                pq1<?, Float> pq18 = this.m;
                if (pq18 == null) {
                    this.m = new jan(a07, Float.valueOf(100.0f));
                    return true;
                }
                pq18.k(a07);
                return true;
            } else if (obj == cz6.D) {
                pq1<?, Float> pq19 = this.n;
                if (pq19 == null) {
                    this.n = new jan(a07, Float.valueOf(100.0f));
                    return true;
                }
                pq19.k(a07);
                return true;
            } else if (obj == cz6.q) {
                if (this.k == null) {
                    this.k = new d38(Collections.singletonList(new efb(Float.valueOf(0.0f))));
                }
                this.k.k(a07);
                return true;
            } else if (obj != cz6.r) {
                return false;
            } else {
                if (this.l == null) {
                    this.l = new d38(Collections.singletonList(new efb(Float.valueOf(0.0f))));
                }
                this.l.k(a07);
                return true;
            }
        }
    }

    public final Matrix d() {
        PointF f;
        float f2;
        float f3;
        float[] fArr;
        float f4;
        PointF f5;
        Matrix matrix = this.f5605a;
        matrix.reset();
        pq1<?, PointF> pq1 = this.g;
        if (!(pq1 == null || (f5 = pq1.f()) == null)) {
            float f6 = f5.x;
            if (!(f6 == 0.0f && f5.y == 0.0f)) {
                matrix.preTranslate(f6, f5.y);
            }
        }
        pq1<Float, Float> pq12 = this.i;
        if (pq12 != null) {
            if (pq12 instanceof jan) {
                f4 = pq12.f().floatValue();
            } else {
                f4 = ((d38) pq12).l();
            }
            if (f4 != 0.0f) {
                matrix.preRotate(f4);
            }
        }
        d38 d38 = this.k;
        if (d38 != null) {
            d38 d382 = this.l;
            if (d382 == null) {
                f2 = 0.0f;
            } else {
                f2 = (float) Math.cos(Math.toRadians((double) ((-d382.l()) + 90.0f)));
            }
            d38 d383 = this.l;
            if (d383 == null) {
                f3 = 1.0f;
            } else {
                f3 = (float) Math.sin(Math.toRadians((double) ((-d383.l()) + 90.0f)));
            }
            float tan = (float) Math.tan(Math.toRadians((double) d38.l()));
            int i = 0;
            while (true) {
                fArr = this.e;
                if (i >= 9) {
                    break;
                }
                fArr[i] = 0.0f;
                i++;
            }
            fArr[0] = f2;
            fArr[1] = f3;
            float f7 = -f3;
            fArr[3] = f7;
            fArr[4] = f2;
            fArr[8] = 1.0f;
            Matrix matrix2 = this.b;
            matrix2.setValues(fArr);
            for (int i2 = 0; i2 < 9; i2++) {
                fArr[i2] = 0.0f;
            }
            fArr[0] = 1.0f;
            fArr[3] = tan;
            fArr[4] = 1.0f;
            fArr[8] = 1.0f;
            Matrix matrix3 = this.c;
            matrix3.setValues(fArr);
            for (int i3 = 0; i3 < 9; i3++) {
                fArr[i3] = 0.0f;
            }
            fArr[0] = f2;
            fArr[1] = f7;
            fArr[3] = f3;
            fArr[4] = f2;
            fArr[8] = 1.0f;
            Matrix matrix4 = this.d;
            matrix4.setValues(fArr);
            matrix3.preConcat(matrix2);
            matrix4.preConcat(matrix3);
            matrix.preConcat(matrix4);
        }
        pq1<pdj, pdj> pq13 = this.h;
        if (pq13 != null) {
            pdj f8 = pq13.f();
            float f9 = f8.f8449a;
            if (!(f9 == 1.0f && f8.b == 1.0f)) {
                matrix.preScale(f9, f8.b);
            }
        }
        pq1<PointF, PointF> pq14 = this.f;
        if (!(pq14 == null || (f = pq14.f()) == null)) {
            float f10 = f.x;
            if (!(f10 == 0.0f && f.y == 0.0f)) {
                matrix.preTranslate(-f10, -f.y);
            }
        }
        return matrix;
    }

    public final Matrix e(float f) {
        PointF pointF;
        pdj pdj;
        float f2;
        pq1<?, PointF> pq1 = this.g;
        PointF pointF2 = null;
        if (pq1 == null) {
            pointF = null;
        } else {
            pointF = pq1.f();
        }
        pq1<pdj, pdj> pq12 = this.h;
        if (pq12 == null) {
            pdj = null;
        } else {
            pdj = pq12.f();
        }
        Matrix matrix = this.f5605a;
        matrix.reset();
        if (pointF != null) {
            matrix.preTranslate(pointF.x * f, pointF.y * f);
        }
        if (pdj != null) {
            double d = (double) f;
            matrix.preScale((float) Math.pow((double) pdj.f8449a, d), (float) Math.pow((double) pdj.b, d));
        }
        pq1<Float, Float> pq13 = this.i;
        if (pq13 != null) {
            float floatValue = pq13.f().floatValue();
            pq1<PointF, PointF> pq14 = this.f;
            if (pq14 != null) {
                pointF2 = pq14.f();
            }
            float f3 = floatValue * f;
            float f4 = 0.0f;
            if (pointF2 == null) {
                f2 = 0.0f;
            } else {
                f2 = pointF2.x;
            }
            if (pointF2 != null) {
                f4 = pointF2.y;
            }
            matrix.preRotate(f3, f2, f4);
        }
        return matrix;
    }
}
