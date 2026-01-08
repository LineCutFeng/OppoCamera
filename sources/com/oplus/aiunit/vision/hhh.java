package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.oplus.aiunit.vision.oq1;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PolystarContent.java */
/* loaded from: classes.dex */
public final class hhh implements jue, oq1.a, bfb {
    public final String b;
    public final g1c c;
    public final PolystarShape.Type d;
    public final boolean e;
    public final e38 f;
    public final oq1<?, PointF> g;
    public final e38 h;
    @Nullable
    public final e38 i;
    public final e38 j;
    @Nullable
    public final e38 k;
    public final e38 l;
    public boolean n;

    /* renamed from: a  reason: collision with root package name */
    public final Path f5078a = new Path();
    public final qo4 m = new qo4();

    /* compiled from: PolystarContent.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5079a;

        static {
            int[] iArr = new int[PolystarShape.Type.values().length];
            f5079a = iArr;
            try {
                iArr[PolystarShape.Type.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5079a[PolystarShape.Type.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public hhh(g1c g1c, com.airbnb.lottie.model.layer.a aVar, PolystarShape polystarShape) {
        this.c = g1c;
        this.b = polystarShape.f462a;
        PolystarShape.Type type = polystarShape.b;
        this.d = type;
        this.e = polystarShape.j;
        oq1<?, ?> a2 = polystarShape.c.a();
        this.f = (e38) a2;
        oq1<PointF, PointF> a3 = polystarShape.d.a();
        this.g = a3;
        oq1<?, ?> a4 = polystarShape.e.a();
        this.h = (e38) a4;
        oq1<?, ?> a5 = polystarShape.g.a();
        this.j = (e38) a5;
        oq1<?, ?> a6 = polystarShape.i.a();
        this.l = (e38) a6;
        PolystarShape.Type type2 = PolystarShape.Type.STAR;
        if (type == type2) {
            this.i = (e38) polystarShape.f.a();
            this.k = (e38) polystarShape.h.a();
        } else {
            this.i = null;
            this.k = null;
        }
        aVar.b(a2);
        aVar.b(a3);
        aVar.b(a4);
        aVar.b(a5);
        aVar.b(a6);
        if (type == type2) {
            aVar.b(this.i);
            aVar.b(this.k);
        }
        a2.a(this);
        a3.a(this);
        a4.a(this);
        a5.a(this);
        a6.a(this);
        if (type == type2) {
            this.i.a(this);
            this.k.a(this);
        }
    }

    @Override // com.oplus.aiunit.vision.oq1.a
    public final void d() {
        this.n = false;
        this.c.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.es4
    public final void e(List<es4> list, List<es4> list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i < arrayList.size()) {
                es4 es4 = (es4) arrayList.get(i);
                if (es4 instanceof p1n) {
                    p1n p1n = (p1n) es4;
                    if (p1n.c == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                        this.m.f9082a.add(p1n);
                        p1n.b(this);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zeb
    public final void f(xeb xeb, int i, ArrayList arrayList, xeb xeb2) {
        x0d.d(xeb, i, arrayList, xeb2, this);
    }

    @Override // com.oplus.aiunit.vision.zeb
    public final void g(@Nullable r1c r1c, Object obj) {
        e38 e38;
        e38 e382;
        if (obj == m1c.u) {
            this.f.k(r1c);
        } else if (obj == m1c.v) {
            this.h.k(r1c);
        } else if (obj == m1c.l) {
            this.g.k(r1c);
        } else if (obj == m1c.w && (e382 = this.i) != null) {
            e382.k(r1c);
        } else if (obj == m1c.x) {
            this.j.k(r1c);
        } else if (obj == m1c.y && (e38 = this.k) != null) {
            e38.k(r1c);
        } else if (obj == m1c.z) {
            this.l.k(r1c);
        }
    }

    @Override // com.oplus.aiunit.vision.es4
    public final String getName() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.jue
    public final Path getPath() {
        hhh hhh;
        Path path;
        double d;
        float f;
        float f2;
        float f3;
        double d2;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        Path path2;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        double d3;
        double d4;
        int i;
        double d5;
        float f20;
        double d6;
        oq1<?, PointF> oq1;
        boolean z = this.n;
        Path path3 = this.f5078a;
        if (z) {
            return path3;
        }
        path3.reset();
        if (this.e) {
            this.n = true;
            return path3;
        }
        int i2 = a.f5079a[this.d.ordinal()];
        oq1<?, PointF> oq12 = this.g;
        e38 e38 = this.l;
        e38 e382 = this.j;
        e38 e383 = this.h;
        e38 e384 = this.f;
        if (i2 != 1) {
            if (i2 == 2) {
                int floor = (int) Math.floor((double) e384.f().floatValue());
                if (e383 == null) {
                    d3 = 0.0d;
                } else {
                    d3 = (double) e383.f().floatValue();
                }
                double radians = Math.toRadians(d3 - 90.0d);
                double d7 = (double) floor;
                float floatValue = e38.f().floatValue() / 100.0f;
                float floatValue2 = e382.f().floatValue();
                double d8 = (double) floatValue2;
                float cos = (float) (Math.cos(radians) * d8);
                float sin = (float) (Math.sin(radians) * d8);
                path3.moveTo(cos, sin);
                double d9 = (double) ((float) (6.283185307179586d / d7));
                double d10 = radians + d9;
                double ceil = Math.ceil(d7);
                int i3 = 0;
                double d11 = d9;
                while (((double) i3) < ceil) {
                    float cos2 = (float) (Math.cos(d10) * d8);
                    float sin2 = (float) (Math.sin(d10) * d8);
                    if (floatValue != 0.0f) {
                        i = i3;
                        double atan2 = (double) ((float) (Math.atan2((double) sin, (double) cos) - 1.5707963267948966d));
                        float cos3 = (float) Math.cos(atan2);
                        oq1 = oq12;
                        d4 = d10;
                        double atan22 = (double) ((float) (Math.atan2((double) sin2, (double) cos2) - 1.5707963267948966d));
                        float f21 = floatValue2 * floatValue * 0.25f;
                        d6 = d11;
                        f20 = sin2;
                        d5 = d8;
                        path3.cubicTo(cos - (cos3 * f21), sin - (((float) Math.sin(atan2)) * f21), (((float) Math.cos(atan22)) * f21) + cos2, (f21 * ((float) Math.sin(atan22))) + sin2, cos2, f20);
                    } else {
                        i = i3;
                        oq1 = oq12;
                        d4 = d10;
                        d6 = d11;
                        f20 = sin2;
                        d5 = d8;
                        path3.lineTo(cos2, f20);
                    }
                    double d12 = d4 + d6;
                    sin = f20;
                    d8 = d5;
                    d11 = d6;
                    oq12 = oq1;
                    d10 = d12;
                    cos = cos2;
                    i3 = i + 1;
                }
                PointF f22 = oq12.f();
                path3.offset(f22.x, f22.y);
                path3.close();
            }
            hhh = this;
            path = path3;
        } else {
            oq1<?, PointF> oq13 = oq12;
            float floatValue3 = e384.f().floatValue();
            if (e383 == null) {
                d = 0.0d;
            } else {
                d = (double) e383.f().floatValue();
            }
            double radians2 = Math.toRadians(d - 90.0d);
            double d13 = (double) floatValue3;
            float f23 = (float) (6.283185307179586d / d13);
            float f24 = f23 / 2.0f;
            float f25 = floatValue3 - ((float) ((int) floatValue3));
            int i4 = (f25 > 0.0f ? 1 : (f25 == 0.0f ? 0 : -1));
            if (i4 != 0) {
                radians2 += (double) ((1.0f - f25) * f24);
            }
            float floatValue4 = e382.f().floatValue();
            float floatValue5 = this.i.f().floatValue();
            e38 e385 = this.k;
            if (e385 != null) {
                f = e385.f().floatValue() / 100.0f;
            } else {
                f = 0.0f;
            }
            if (e38 != null) {
                f2 = e38.f().floatValue() / 100.0f;
            } else {
                f2 = 0.0f;
            }
            if (i4 != 0) {
                float a2 = kw5.a(floatValue4, floatValue5, f25, floatValue5);
                double d14 = (double) a2;
                f3 = floatValue5;
                f5 = (float) (Math.cos(radians2) * d14);
                float sin3 = (float) (d14 * Math.sin(radians2));
                path3.moveTo(f5, sin3);
                f6 = sin3;
                d2 = radians2 + ((double) ((f23 * f25) / 2.0f));
                f4 = a2;
            } else {
                f3 = floatValue5;
                double d15 = (double) floatValue4;
                f5 = (float) (Math.cos(radians2) * d15);
                float sin4 = (float) (d15 * Math.sin(radians2));
                path3.moveTo(f5, sin4);
                f6 = sin4;
                d2 = radians2 + ((double) f24);
                f4 = 0.0f;
            }
            double ceil2 = Math.ceil(d13) * 2.0d;
            int i5 = 0;
            double d16 = 2.0d;
            double d17 = d2;
            boolean z2 = false;
            while (true) {
                double d18 = (double) i5;
                if (d18 >= ceil2) {
                    break;
                }
                if (z2) {
                    f7 = floatValue4;
                } else {
                    f7 = f3;
                }
                int i6 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
                if (i6 == 0 || d18 != ceil2 - d16) {
                    f8 = f4;
                    f9 = f24;
                } else {
                    f8 = f4;
                    f9 = (f23 * f25) / 2.0f;
                }
                if (i6 == 0 || d18 != ceil2 - 1.0d) {
                    f11 = f23;
                    f10 = f24;
                } else {
                    f11 = f23;
                    f10 = f24;
                    f7 = f8;
                }
                double d19 = (double) f7;
                float cos4 = (float) (Math.cos(d17) * d19);
                float sin5 = (float) (d19 * Math.sin(d17));
                if (f == 0.0f && f2 == 0.0f) {
                    path3.lineTo(cos4, sin5);
                    path2 = path3;
                    f13 = f9;
                    f12 = sin5;
                    f15 = f3;
                    f14 = floatValue4;
                } else {
                    double atan23 = (double) ((float) (Math.atan2((double) f6, (double) f5) - 1.5707963267948966d));
                    float cos5 = (float) Math.cos(atan23);
                    float sin6 = (float) Math.sin(atan23);
                    f12 = sin5;
                    path2 = path3;
                    double atan24 = (double) ((float) (Math.atan2((double) sin5, (double) cos4) - 1.5707963267948966d));
                    float cos6 = (float) Math.cos(atan24);
                    float sin7 = (float) Math.sin(atan24);
                    if (z2) {
                        f16 = f;
                    } else {
                        f16 = f2;
                    }
                    if (z2) {
                        f17 = f2;
                    } else {
                        f17 = f;
                    }
                    if (z2) {
                        f18 = f3;
                    } else {
                        f18 = floatValue4;
                    }
                    if (z2) {
                        f19 = floatValue4;
                    } else {
                        f19 = f3;
                    }
                    float f26 = f18 * f16 * 0.47829f;
                    float f27 = cos5 * f26;
                    float f28 = f26 * sin6;
                    float f29 = f19 * f17 * 0.47829f;
                    float f30 = cos6 * f29;
                    float f31 = f29 * sin7;
                    if (i4 != 0) {
                        if (i5 == 0) {
                            f27 *= f25;
                            f28 *= f25;
                        } else if (d18 == ceil2 - 1.0d) {
                            f30 *= f25;
                            f31 *= f25;
                        }
                    }
                    f15 = f3;
                    f14 = floatValue4;
                    path2.cubicTo(f5 - f27, f6 - f28, cos4 + f30, f12 + f31, cos4, f12);
                    f13 = f9;
                }
                d17 += (double) f13;
                z2 = !z2;
                i5++;
                d16 = 2.0d;
                f5 = cos4;
                f3 = f15;
                floatValue4 = f14;
                f4 = f8;
                f23 = f11;
                f24 = f10;
                oq13 = oq13;
                f6 = f12;
                path3 = path2;
            }
            hhh = this;
            PointF f32 = oq13.f();
            path = path3;
            path.offset(f32.x, f32.y);
            path.close();
        }
        path.close();
        hhh.m.a(path);
        hhh.n = true;
        return path;
    }
}
