package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.pq1;
import com.oplus.anim.model.content.PolystarShape;
import com.oplus.anim.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PolystarContent.java */
/* loaded from: classes7.dex */
public final class ihh implements iue, pq1.a, afb {
    public final String b;
    public final az6 c;
    public final PolystarShape.Type d;
    public final boolean e;
    public final boolean f;
    public final d38 g;
    public final pq1<?, PointF> h;
    public final d38 i;
    @Nullable
    public final d38 j;
    public final d38 k;
    @Nullable
    public final d38 l;
    public final d38 m;
    public boolean o;

    /* renamed from: a  reason: collision with root package name */
    public final Path f5502a = new Path();
    public final po4 n = new po4();

    /* compiled from: PolystarContent.java */
    /* loaded from: classes7.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5503a;

        static {
            int[] iArr = new int[PolystarShape.Type.values().length];
            f5503a = iArr;
            try {
                iArr[PolystarShape.Type.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5503a[PolystarShape.Type.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public ihh(az6 az6, com.oplus.anim.model.layer.a aVar, PolystarShape polystarShape) {
        this.c = az6;
        this.b = polystarShape.f13216a;
        PolystarShape.Type type = polystarShape.b;
        this.d = type;
        this.e = polystarShape.j;
        this.f = polystarShape.k;
        pq1<?, ?> a2 = polystarShape.c.a();
        this.g = (d38) a2;
        pq1<PointF, PointF> a3 = polystarShape.d.a();
        this.h = a3;
        pq1<?, ?> a4 = polystarShape.e.a();
        this.i = (d38) a4;
        pq1<?, ?> a5 = polystarShape.g.a();
        this.k = (d38) a5;
        pq1<?, ?> a6 = polystarShape.i.a();
        this.m = (d38) a6;
        PolystarShape.Type type2 = PolystarShape.Type.STAR;
        if (type == type2) {
            this.j = (d38) polystarShape.f.a();
            this.l = (d38) polystarShape.h.a();
        } else {
            this.j = null;
            this.l = null;
        }
        aVar.b(a2);
        aVar.b(a3);
        aVar.b(a4);
        aVar.b(a5);
        aVar.b(a6);
        if (type == type2) {
            aVar.b(this.j);
            aVar.b(this.l);
        }
        a2.a(this);
        a3.a(this);
        a4.a(this);
        a5.a(this);
        a6.a(this);
        if (type == type2) {
            this.j.a(this);
            this.l.a(this);
        }
    }

    @Override // com.oplus.aiunit.vision.pq1.a
    public final void d() {
        this.o = false;
        this.c.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final void e(List<ds4> list, List<ds4> list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i < arrayList.size()) {
                ds4 ds4 = (ds4) arrayList.get(i);
                if (ds4 instanceof o1n) {
                    o1n o1n = (o1n) ds4;
                    if (o1n.c == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                        this.n.f8588a.add(o1n);
                        o1n.b(this);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yeb
    public final void f(@Nullable a07 a07, Object obj) {
        d38 d38;
        d38 d382;
        if (obj == cz6.w) {
            this.g.k(a07);
        } else if (obj == cz6.x) {
            this.i.k(a07);
        } else if (obj == cz6.n) {
            this.h.k(a07);
        } else if (obj == cz6.y && (d382 = this.j) != null) {
            d382.k(a07);
        } else if (obj == cz6.z) {
            this.k.k(a07);
        } else if (obj == cz6.A && (d38 = this.l) != null) {
            d38.k(a07);
        } else if (obj == cz6.B) {
            this.m.k(a07);
        }
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final String getName() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.iue
    public final Path getPath() {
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
        Path path2;
        float f11;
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
        pq1<?, PointF> pq1;
        boolean z = this.o;
        Path path3 = this.f5502a;
        if (z) {
            return path3;
        }
        path3.reset();
        if (this.e) {
            this.o = true;
            return path3;
        }
        int i2 = a.f5503a[this.d.ordinal()];
        pq1<?, PointF> pq12 = this.h;
        d38 d38 = this.m;
        d38 d382 = this.k;
        d38 d383 = this.i;
        d38 d384 = this.g;
        if (i2 != 1) {
            if (i2 == 2) {
                int floor = (int) Math.floor((double) d384.f().floatValue());
                if (d383 == null) {
                    d3 = 0.0d;
                } else {
                    d3 = (double) d383.f().floatValue();
                }
                double radians = Math.toRadians(d3 - 90.0d);
                double d7 = (double) floor;
                float floatValue = d38.f().floatValue() / 100.0f;
                float floatValue2 = d382.f().floatValue();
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
                        pq1 = pq12;
                        d4 = d10;
                        double atan22 = (double) ((float) (Math.atan2((double) sin2, (double) cos2) - 1.5707963267948966d));
                        float f21 = floatValue2 * floatValue * 0.25f;
                        d6 = d11;
                        f20 = sin2;
                        d5 = d8;
                        path3.cubicTo(cos - (cos3 * f21), sin - (((float) Math.sin(atan2)) * f21), (((float) Math.cos(atan22)) * f21) + cos2, (f21 * ((float) Math.sin(atan22))) + sin2, cos2, f20);
                    } else {
                        i = i3;
                        pq1 = pq12;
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
                    pq12 = pq1;
                    d10 = d12;
                    cos = cos2;
                    i3 = i + 1;
                }
                PointF f22 = pq12.f();
                path3.offset(f22.x, f22.y);
                path3.close();
            }
            path = path3;
        } else {
            pq1<?, PointF> pq13 = pq12;
            float floatValue3 = d384.f().floatValue();
            if (d383 == null) {
                d = 0.0d;
            } else {
                d = (double) d383.f().floatValue();
            }
            double radians2 = Math.toRadians(d - 90.0d);
            double d13 = (double) floatValue3;
            float f23 = (float) (6.283185307179586d / d13);
            if (this.f) {
                f23 *= -1.0f;
            }
            float f24 = f23;
            float f25 = f24 / 2.0f;
            float f26 = floatValue3 - ((float) ((int) floatValue3));
            int i4 = (f26 > 0.0f ? 1 : (f26 == 0.0f ? 0 : -1));
            if (i4 != 0) {
                radians2 += (double) ((1.0f - f26) * f25);
            }
            float floatValue4 = d382.f().floatValue();
            float floatValue5 = this.j.f().floatValue();
            d38 d385 = this.l;
            if (d385 != null) {
                f = d385.f().floatValue() / 100.0f;
            } else {
                f = 0.0f;
            }
            if (d38 != null) {
                f2 = d38.f().floatValue() / 100.0f;
            } else {
                f2 = 0.0f;
            }
            if (i4 != 0) {
                float a2 = kw5.a(floatValue4, floatValue5, f26, floatValue5);
                double d14 = (double) a2;
                f3 = floatValue5;
                f5 = (float) (Math.cos(radians2) * d14);
                float sin3 = (float) (d14 * Math.sin(radians2));
                path3.moveTo(f5, sin3);
                f6 = sin3;
                d2 = radians2 + ((double) ((f24 * f26) / 2.0f));
                f4 = a2;
            } else {
                f3 = floatValue5;
                double d15 = (double) floatValue4;
                f5 = (float) (Math.cos(radians2) * d15);
                float sin4 = (float) (d15 * Math.sin(radians2));
                path3.moveTo(f5, sin4);
                f6 = sin4;
                d2 = radians2 + ((double) f25);
                f4 = 0.0f;
            }
            double ceil2 = Math.ceil(d13) * 2.0d;
            int i5 = 0;
            double d16 = 2.0d;
            double d17 = d2;
            boolean z2 = false;
            float f27 = floatValue4;
            while (true) {
                double d18 = (double) i5;
                if (d18 >= ceil2) {
                    break;
                }
                if (z2) {
                    f7 = f27;
                } else {
                    f7 = f3;
                }
                int i6 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
                if (i6 == 0 || d18 != ceil2 - d16) {
                    f8 = f4;
                    f9 = f25;
                } else {
                    f8 = f4;
                    f9 = (f24 * f26) / 2.0f;
                }
                if (i6 == 0 || d18 != ceil2 - 1.0d) {
                    f10 = f24;
                } else {
                    f10 = f24;
                    f7 = f8;
                }
                double d19 = (double) f7;
                float cos4 = (float) (Math.cos(d17) * d19);
                float sin5 = (float) (d19 * Math.sin(d17));
                if (f == 0.0f && f2 == 0.0f) {
                    path3.lineTo(cos4, sin5);
                    f12 = f25;
                    path2 = path3;
                    f15 = f9;
                    f11 = sin5;
                    f13 = f27;
                    f14 = f3;
                } else {
                    double atan23 = (double) ((float) (Math.atan2((double) f6, (double) f5) - 1.5707963267948966d));
                    float cos5 = (float) Math.cos(atan23);
                    float sin6 = (float) Math.sin(atan23);
                    f11 = sin5;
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
                        f18 = f27;
                    }
                    if (z2) {
                        f19 = f27;
                    } else {
                        f19 = f3;
                    }
                    float f28 = f18 * f16 * 0.47829f;
                    float f29 = cos5 * f28;
                    float f30 = f28 * sin6;
                    float f31 = f19 * f17 * 0.47829f;
                    float f32 = cos6 * f31;
                    float f33 = f31 * sin7;
                    if (i4 != 0) {
                        if (i5 == 0) {
                            f29 *= f26;
                            f30 *= f26;
                        } else if (d18 == ceil2 - 1.0d) {
                            f32 *= f26;
                            f33 *= f26;
                        }
                    }
                    f14 = f3;
                    f13 = f27;
                    f12 = f25;
                    path2.cubicTo(f5 - f29, f6 - f30, cos4 + f32, f11 + f33, cos4, f11);
                    f15 = f9;
                }
                d17 += (double) f15;
                z2 = !z2;
                i5++;
                f5 = cos4;
                f3 = f14;
                f27 = f13;
                f25 = f12;
                f4 = f8;
                f24 = f10;
                pq13 = pq13;
                path3 = path2;
                d16 = 2.0d;
                f6 = f11;
            }
            PointF f34 = pq13.f();
            path = path3;
            path.offset(f34.x, f34.y);
            path.close();
        }
        path.close();
        this.n.a(path);
        this.o = true;
        return path;
    }

    @Override // com.oplus.aiunit.vision.yeb
    public final void h(web web, int i, ArrayList arrayList, web web2) {
        w0d.d(web, i, arrayList, web2, this);
    }
}
