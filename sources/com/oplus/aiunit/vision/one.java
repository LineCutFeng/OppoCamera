package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

/* compiled from: OverScroller2.java */
/* loaded from: classes10.dex */
public final class one {

    /* renamed from: a  reason: collision with root package name */
    public final a f8127a;
    public final a b;
    public Interpolator c;
    public int d = 0;

    /* compiled from: OverScroller2.java */
    /* loaded from: classes10.dex */
    public static class a {
        public static final float[] q = new float[101];
        public static final float[] r = new float[101];
        public static final float s = (float) (Math.log(0.78d) / Math.log(0.9d));

        /* renamed from: a  reason: collision with root package name */
        public Interpolator f8128a;
        public float b;
        public float c;
        public float d;
        public float e;
        public float f;
        public float g;
        public long h;
        public long i;
        public long j;
        public float k;
        public float m;
        public final float p;
        public final float n = ViewConfiguration.getScrollFriction();
        public int o = 0;
        public boolean l = true;

        static {
            float f;
            float a2;
            float f2;
            float f3;
            float f4;
            float f5;
            float a3;
            float f6;
            float f7;
            float f8;
            float f9 = 0.0f;
            float f10 = 0.0f;
            for (int i = 0; i < 100; i++) {
                float f11 = ((float) i) / 100.0f;
                float f12 = 1.0f;
                while (true) {
                    f = 2.0f;
                    a2 = vp1.a(f12, f9, 2.0f, f9);
                    f2 = 3.0f;
                    f3 = 1.0f - a2;
                    f4 = a2 * 3.0f * f3;
                    f5 = a2 * a2 * a2;
                    float f13 = (((0.35000002f * a2) + (f3 * 0.175f)) * f4) + f5;
                    if (((double) Math.abs(f13 - f11)) < 1.0E-5d) {
                        break;
                    } else if (f13 > f11) {
                        f12 = a2;
                    } else {
                        f9 = a2;
                    }
                }
                q[i] = (((f3 * 0.5f) + a2) * f4) + f5;
                float f14 = 1.0f;
                while (true) {
                    a3 = vp1.a(f14, f10, f, f10);
                    f6 = 1.0f - a3;
                    f7 = f2 * a3 * f6;
                    f8 = a3 * a3 * a3;
                    float f15 = (((f6 * 0.5f) + a3) * f7) + f8;
                    if (((double) Math.abs(f15 - f11)) < 1.0E-5d) {
                        break;
                    }
                    if (f15 > f11) {
                        f14 = a3;
                    } else {
                        f10 = a3;
                    }
                    f = 2.0f;
                    f2 = 3.0f;
                }
                r[i] = (((a3 * 0.35000002f) + (f6 * 0.175f)) * f7) + f8;
            }
            q[100] = 1.0f;
            r[100] = 1.0f;
        }

        public a(Context context) {
            this.p = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        }

        public final void a(float f, float f2, float f3) {
            float abs = Math.abs((f3 - f) / (f2 - f));
            int i = (int) (abs * 100.0f);
            if (i < 100) {
                float f4 = ((float) i) / 100.0f;
                int i2 = i + 1;
                float[] fArr = r;
                float f5 = fArr[i];
                this.i = (long) (((float) this.i) * kw5.a(fArr[i2], f5, (abs - f4) / ((((float) i2) / 100.0f) - f4), f5));
            }
        }

        public final boolean b() {
            float f;
            int i = this.o;
            if (i == 0) {
                long j = this.i;
                if (j >= this.j) {
                    return false;
                }
                this.b = this.d;
                float f2 = this.f;
                this.e = f2;
                if (f2 > 0.0f) {
                    f = -2000.0f;
                } else {
                    f = 2000.0f;
                }
                this.g = f;
                this.h += j;
                e();
            } else if (i == 1) {
                return false;
            } else {
                if (i == 2) {
                    this.h += this.i;
                    f(this.d, this.b);
                }
            }
            g();
            return true;
        }

        public final void c() {
            if (this.e == 0.0f) {
                this.c = this.d;
            }
            this.h = AnimationUtils.currentAnimationTimeMillis();
            this.l = true;
        }

        public final void d(float f, float f2, float f3, float f4, float f5, Interpolator interpolator) {
            boolean z;
            float f6;
            float f7;
            float f8;
            double d;
            float f9 = f4;
            this.m = f5;
            boolean z2 = false;
            this.l = false;
            this.f = f2;
            this.e = f2;
            this.i = 0;
            this.j = 0;
            this.h = AnimationUtils.currentAnimationTimeMillis();
            this.c = f;
            this.b = f;
            this.f8128a = interpolator;
            int i = (f > f9 ? 1 : (f == f9 ? 0 : -1));
            float f10 = s;
            float f11 = this.p;
            float f12 = this.n;
            if (i <= 0 && f >= f3) {
                this.o = 0;
                if (f2 != 0.0f) {
                    long exp = (long) ((int) (Math.exp(Math.log((double) ((Math.abs(f2) * 0.35f) / (f12 * f11))) / (((double) f10) - 1.0d)) * 1000.0d));
                    this.j = exp;
                    this.i = exp;
                    float f13 = f12 * f11;
                    double d2 = (double) f10;
                    d = Math.exp((d2 / (d2 - 1.0d)) * Math.log((double) ((Math.abs(f2) * 0.35f) / f13))) * ((double) f13);
                } else {
                    d = 0.0d;
                }
                float signum = (float) (d * ((double) Math.signum(f2)));
                this.k = signum;
                float f14 = f + signum;
                this.d = f14;
                if (f14 < f3) {
                    a(this.b, f14, f3);
                    this.d = f3;
                }
                float f15 = this.d;
                if (f15 > f9) {
                    a(this.b, f15, f9);
                    this.d = f9;
                }
            } else if (f <= f3 || f >= f9) {
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    f6 = f9;
                } else {
                    f6 = f3;
                }
                float f16 = f - f6;
                if (f16 * f2 >= 0.0f) {
                    z2 = true;
                }
                if (z2) {
                    if (f2 != 0.0f) {
                        f16 = f2;
                    }
                    if (f16 > 0.0f) {
                        f8 = -2000.0f;
                    } else {
                        f8 = 2000.0f;
                    }
                    this.g = f8;
                    float sqrt = (float) Math.sqrt((((double) (Math.abs(f6 - f) + (((f2 * f2) / 2.0f) / Math.abs(f8)))) * 2.0d) / ((double) Math.abs(this.g)));
                    this.h -= (long) ((int) ((sqrt - ((-f2) / f8)) * 1000.0f));
                    this.b = f6;
                    this.e = (-this.g) * sqrt;
                    e();
                    return;
                }
                float f17 = f12 * f11;
                double d3 = (double) f10;
                if (Math.exp((d3 / (d3 - 1.0d)) * Math.log((double) ((Math.abs(f2) * 0.35f) / f17))) * ((double) f17) > ((double) Math.abs(f16))) {
                    if (z) {
                        f7 = f3;
                    } else {
                        f7 = f;
                    }
                    if (z) {
                        f9 = f;
                    }
                    d(f, f2, f7, f9, this.m, null);
                    return;
                }
                f(f, f6);
            } else {
                n85.c("OverScroller", "startAfterEdge called from a valid position", null);
                this.l = true;
            }
        }

        public final void e() {
            float f = this.e;
            float abs = (f * f) / (Math.abs(this.g) * 2.0f);
            float signum = Math.signum(this.e);
            float f2 = this.m;
            if (abs > f2) {
                float f3 = this.e;
                this.g = -(((signum * f3) * f3) / (2.0f * f2));
                abs = f2;
            }
            this.m = abs;
            this.o = 2;
            float f4 = this.b;
            float f5 = this.e;
            if (f5 <= 0.0f) {
                abs = -abs;
            }
            this.d = f4 + abs;
            this.i = (long) (-((int) ((f5 * 1000.0f) / this.g)));
        }

        public final void f(float f, float f2) {
            float f3;
            this.l = false;
            this.o = 1;
            this.b = f;
            this.d = f2;
            float f4 = f - f2;
            if (f4 > 0.0f) {
                f3 = -2000.0f;
            } else {
                f3 = 2000.0f;
            }
            this.g = f3;
            this.e = -f4;
            this.m = Math.abs(f4);
            this.i = (long) ((int) (Math.sqrt((double) ((-(f4 * 2.0f)) / this.g)) * 1000.0d));
        }

        public final boolean g() {
            double d;
            float f;
            float f2;
            float f3;
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - this.h;
            long j = this.i;
            if (currentAnimationTimeMillis > j) {
                return false;
            }
            int i = this.o;
            double d2 = 0.0d;
            if (i == 0) {
                Interpolator interpolator = this.f8128a;
                if (interpolator == null) {
                    f = ((float) currentAnimationTimeMillis) / ((float) this.j);
                } else {
                    f = interpolator.getInterpolation(((float) currentAnimationTimeMillis) / ((float) this.j));
                }
                int i2 = (int) (f * 100.0f);
                if (i2 < 100) {
                    float f4 = ((float) i2) / 100.0f;
                    int i3 = i2 + 1;
                    float[] fArr = q;
                    float f5 = fArr[i2];
                    f2 = (fArr[i3] - f5) / ((((float) i3) / 100.0f) - f4);
                    f3 = kw5.a(f, f4, f2, f5);
                } else {
                    f3 = 1.0f;
                    f2 = 0.0f;
                }
                float f6 = this.k;
                this.f = ((f2 * f6) / ((float) this.j)) * 1000.0f;
                d = (double) (f3 * f6);
            } else if (i == 1) {
                float f7 = ((float) currentAnimationTimeMillis) / ((float) j);
                float f8 = f7 * f7;
                float signum = Math.signum(this.e);
                float f9 = this.m;
                this.f = ((-f7) + f8) * signum * f9 * 6.0f;
                d = (double) (((3.0f * f8) - ((2.0f * f7) * f8)) * signum * f9);
            } else if (i != 2) {
                d = 0.0d;
            } else {
                float f10 = ((float) currentAnimationTimeMillis) / 1000.0f;
                float f11 = this.e;
                float f12 = this.g;
                this.f = (f12 * f10) + f11;
                d = (double) ((((f12 * f10) * f10) / 2.0f) + (f11 * f10));
            }
            if (!Double.isNaN(d) && !Double.isInfinite(d)) {
                d2 = d;
            }
            this.c = this.b + ((float) d2);
            return true;
        }
    }

    public one(Context context, Interpolator interpolator) {
        this.c = interpolator;
        this.f8127a = new a(context);
        this.b = new a(context);
    }

    public final boolean a() {
        float f;
        if (b()) {
            return false;
        }
        int i = this.d;
        a aVar = this.f8127a;
        a aVar2 = this.b;
        if (i == 0) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - aVar.h;
            long j = aVar.i;
            if (currentAnimationTimeMillis < j) {
                float f2 = ((float) currentAnimationTimeMillis) / ((float) j);
                Interpolator interpolator = this.c;
                if (interpolator == null) {
                    f = bhj.a(f2);
                } else {
                    f = interpolator.getInterpolation(f2);
                }
                float f3 = aVar.b;
                aVar.c = kw5.a(aVar.d, f3, f, f3);
                float f4 = aVar2.b;
                aVar2.c = kw5.a(aVar2.d, f4, f, f4);
            } else {
                aVar.c();
                aVar2.c();
            }
        } else if (i == 1) {
            if (!aVar.l && !aVar.g() && !aVar.b()) {
                aVar.c();
            }
            if (!aVar2.l && !aVar2.g() && !aVar2.b()) {
                aVar2.c();
            }
        }
        return true;
    }

    public final boolean b() {
        if (!this.f8127a.l || !this.b.l) {
            return false;
        }
        return true;
    }

    public final void c(long j, float f, float f2, float f3, float f4) {
        this.d = 0;
        a aVar = this.f8127a;
        aVar.l = false;
        aVar.b = f;
        aVar.d = f + f3;
        aVar.h = AnimationUtils.currentAnimationTimeMillis();
        aVar.i = j;
        aVar.g = 0.0f;
        aVar.e = 0.0f;
        a aVar2 = this.b;
        aVar2.l = false;
        aVar2.b = f2;
        aVar2.d = f2 + f4;
        aVar2.h = AnimationUtils.currentAnimationTimeMillis();
        aVar2.i = j;
        aVar2.g = 0.0f;
        aVar2.e = 0.0f;
    }
}
