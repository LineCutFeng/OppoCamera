package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.layer.a;
import com.oplus.aiunit.vision.oq1;
import java.util.Collections;

/* compiled from: TransformKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class jqm {

    /* renamed from: a  reason: collision with root package name */
    public final Matrix f6007a = new Matrix();
    public final Matrix b;
    public final Matrix c;
    public final Matrix d;
    public final float[] e;
    @NonNull
    public oq1<PointF, PointF> f;
    @NonNull
    public oq1<?, PointF> g;
    @NonNull
    public oq1<qdj, qdj> h;
    @NonNull
    public oq1<Float, Float> i;
    @NonNull
    public oq1<Integer, Integer> j;
    @Nullable
    public e38 k;
    @Nullable
    public e38 l;
    @Nullable
    public oq1<?, Float> m;
    @Nullable
    public oq1<?, Float> n;

    public jqm(rw0 rw0) {
        oq1<PointF, PointF> oq1;
        oq1<PointF, PointF> oq12;
        oq1<qdj, qdj> oq13;
        oq1<Float, Float> oq14;
        e38 e38;
        e38 e382;
        zv0 zv0 = rw0.f9664a;
        if (zv0 == null) {
            oq1 = null;
        } else {
            oq1 = zv0.a();
        }
        this.f = oq1;
        ww0<PointF, PointF> ww0 = rw0.b;
        if (ww0 == null) {
            oq12 = null;
        } else {
            oq12 = ww0.a();
        }
        this.g = oq12;
        fw0 fw0 = rw0.c;
        if (fw0 == null) {
            oq13 = null;
        } else {
            oq13 = fw0.a();
        }
        this.h = oq13;
        uv0 uv0 = rw0.d;
        if (uv0 == null) {
            oq14 = null;
        } else {
            oq14 = uv0.a();
        }
        this.i = oq14;
        uv0 uv02 = rw0.f;
        if (uv02 == null) {
            e38 = null;
        } else {
            e38 = (e38) uv02.a();
        }
        this.k = e38;
        if (e38 != null) {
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
        uv0 uv03 = rw0.g;
        if (uv03 == null) {
            e382 = null;
        } else {
            e382 = (e38) uv03.a();
        }
        this.l = e382;
        yv0 yv0 = rw0.e;
        if (yv0 != null) {
            this.j = yv0.a();
        }
        uv0 uv04 = rw0.h;
        if (uv04 != null) {
            this.m = uv04.a();
        } else {
            this.m = null;
        }
        uv0 uv05 = rw0.i;
        if (uv05 != null) {
            this.n = uv05.a();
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

    public final void b(oq1.a aVar) {
        oq1<Integer, Integer> oq1 = this.j;
        if (oq1 != null) {
            oq1.a(aVar);
        }
        oq1<?, Float> oq12 = this.m;
        if (oq12 != null) {
            oq12.a(aVar);
        }
        oq1<?, Float> oq13 = this.n;
        if (oq13 != null) {
            oq13.a(aVar);
        }
        oq1<PointF, PointF> oq14 = this.f;
        if (oq14 != null) {
            oq14.a(aVar);
        }
        oq1<?, PointF> oq15 = this.g;
        if (oq15 != null) {
            oq15.a(aVar);
        }
        oq1<qdj, qdj> oq16 = this.h;
        if (oq16 != null) {
            oq16.a(aVar);
        }
        oq1<Float, Float> oq17 = this.i;
        if (oq17 != null) {
            oq17.a(aVar);
        }
        e38 e38 = this.k;
        if (e38 != null) {
            e38.a(aVar);
        }
        e38 e382 = this.l;
        if (e382 != null) {
            e382.a(aVar);
        }
    }

    public final boolean c(@Nullable r1c r1c, Object obj) {
        e38 e38;
        e38 e382;
        oq1<?, Float> oq1;
        oq1<?, Float> oq12;
        if (obj == m1c.e) {
            oq1<PointF, PointF> oq13 = this.f;
            if (oq13 == null) {
                this.f = new kan(r1c, new PointF());
                return true;
            }
            oq13.k(r1c);
            return true;
        } else if (obj == m1c.f) {
            oq1<?, PointF> oq14 = this.g;
            if (oq14 == null) {
                this.g = new kan(r1c, new PointF());
                return true;
            }
            oq14.k(r1c);
            return true;
        } else {
            if (obj == m1c.g) {
                oq1<?, PointF> oq15 = this.g;
                if (oq15 instanceof b4l) {
                    b4l b4l = (b4l) oq15;
                    r1c<Float> r1c2 = b4l.m;
                    b4l.m = r1c;
                    return true;
                }
            }
            if (obj == m1c.h) {
                oq1<?, PointF> oq16 = this.g;
                if (oq16 instanceof b4l) {
                    b4l b4l2 = (b4l) oq16;
                    r1c<Float> r1c3 = b4l2.n;
                    b4l2.n = r1c;
                    return true;
                }
            }
            if (obj == m1c.m) {
                oq1<qdj, qdj> oq17 = this.h;
                if (oq17 == null) {
                    this.h = new kan(r1c, new qdj());
                    return true;
                }
                oq17.k(r1c);
                return true;
            } else if (obj == m1c.n) {
                oq1<Float, Float> oq18 = this.i;
                if (oq18 == null) {
                    this.i = new kan(r1c, Float.valueOf(0.0f));
                    return true;
                }
                oq18.k(r1c);
                return true;
            } else if (obj == m1c.c) {
                oq1<Integer, Integer> oq19 = this.j;
                if (oq19 == null) {
                    this.j = new kan(r1c, 100);
                    return true;
                }
                oq19.k(r1c);
                return true;
            } else if (obj != m1c.A || (oq12 = this.m) == null) {
                if (obj != m1c.B || (oq1 = this.n) == null) {
                    if (obj == m1c.o && (e382 = this.k) != null) {
                        if (e382 == null) {
                            this.k = new e38(Collections.singletonList(new ffb(Float.valueOf(0.0f))));
                        }
                        this.k.k(r1c);
                        return true;
                    } else if (obj != m1c.p || (e38 = this.l) == null) {
                        return false;
                    } else {
                        if (e38 == null) {
                            this.l = new e38(Collections.singletonList(new ffb(Float.valueOf(0.0f))));
                        }
                        this.l.k(r1c);
                        return true;
                    }
                } else if (oq1 == null) {
                    this.n = new kan(r1c, 100);
                    return true;
                } else {
                    oq1.k(r1c);
                    return true;
                }
            } else if (oq12 == null) {
                this.m = new kan(r1c, 100);
                return true;
            } else {
                oq12.k(r1c);
                return true;
            }
        }
    }

    public final Matrix d() {
        float f;
        float f2;
        float[] fArr;
        float f3;
        Matrix matrix = this.f6007a;
        matrix.reset();
        oq1<?, PointF> oq1 = this.g;
        if (oq1 != null) {
            PointF f4 = oq1.f();
            float f5 = f4.x;
            if (!(f5 == 0.0f && f4.y == 0.0f)) {
                matrix.preTranslate(f5, f4.y);
            }
        }
        oq1<Float, Float> oq12 = this.i;
        if (oq12 != null) {
            if (oq12 instanceof kan) {
                f3 = oq12.f().floatValue();
            } else {
                f3 = ((e38) oq12).l();
            }
            if (f3 != 0.0f) {
                matrix.preRotate(f3);
            }
        }
        if (this.k != null) {
            e38 e38 = this.l;
            if (e38 == null) {
                f = 0.0f;
            } else {
                f = (float) Math.cos(Math.toRadians((double) ((-e38.l()) + 90.0f)));
            }
            e38 e382 = this.l;
            if (e382 == null) {
                f2 = 1.0f;
            } else {
                f2 = (float) Math.sin(Math.toRadians((double) ((-e382.l()) + 90.0f)));
            }
            float tan = (float) Math.tan(Math.toRadians((double) this.k.l()));
            int i = 0;
            while (true) {
                fArr = this.e;
                if (i >= 9) {
                    break;
                }
                fArr[i] = 0.0f;
                i++;
            }
            fArr[0] = f;
            fArr[1] = f2;
            float f6 = -f2;
            fArr[3] = f6;
            fArr[4] = f;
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
            fArr[0] = f;
            fArr[1] = f6;
            fArr[3] = f2;
            fArr[4] = f;
            fArr[8] = 1.0f;
            Matrix matrix4 = this.d;
            matrix4.setValues(fArr);
            matrix3.preConcat(matrix2);
            matrix4.preConcat(matrix3);
            matrix.preConcat(matrix4);
        }
        oq1<qdj, qdj> oq13 = this.h;
        if (oq13 != null) {
            qdj f7 = oq13.f();
            float f8 = f7.f8937a;
            if (!(f8 == 1.0f && f7.b == 1.0f)) {
                matrix.preScale(f8, f7.b);
            }
        }
        oq1<PointF, PointF> oq14 = this.f;
        if (oq14 != null) {
            PointF f9 = oq14.f();
            float f10 = f9.x;
            if (!(f10 == 0.0f && f9.y == 0.0f)) {
                matrix.preTranslate(-f10, -f9.y);
            }
        }
        return matrix;
    }

    public final Matrix e(float f) {
        PointF pointF;
        qdj qdj;
        float f2;
        oq1<?, PointF> oq1 = this.g;
        PointF pointF2 = null;
        if (oq1 == null) {
            pointF = null;
        } else {
            pointF = oq1.f();
        }
        oq1<qdj, qdj> oq12 = this.h;
        if (oq12 == null) {
            qdj = null;
        } else {
            qdj = oq12.f();
        }
        Matrix matrix = this.f6007a;
        matrix.reset();
        if (pointF != null) {
            matrix.preTranslate(pointF.x * f, pointF.y * f);
        }
        if (qdj != null) {
            double d = (double) f;
            matrix.preScale((float) Math.pow((double) qdj.f8937a, d), (float) Math.pow((double) qdj.b, d));
        }
        oq1<Float, Float> oq13 = this.i;
        if (oq13 != null) {
            float floatValue = oq13.f().floatValue();
            oq1<PointF, PointF> oq14 = this.f;
            if (oq14 != null) {
                pointF2 = oq14.f();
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
