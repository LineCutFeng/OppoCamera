package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import com.coui.appcompat.scroll.COUIIOverScroller;

/* compiled from: SnapOverScroller.java */
/* loaded from: classes8.dex */
public class ozk implements COUIIOverScroller {

    /* renamed from: a  reason: collision with root package name */
    public int f8286a;
    public final a b;
    public final a c;
    public Interpolator d = new b();
    public final boolean e = true;

    /* compiled from: SnapOverScroller.java */
    /* loaded from: classes8.dex */
    public static class a {
        public static final float p = (float) (Math.log(0.78d) / Math.log(0.9d));
        public static final float[] q = new float[101];
        public static final float[] r = new float[101];

        /* renamed from: a  reason: collision with root package name */
        public int f8287a;
        public int b;
        public int c;
        public int d;
        public float e;
        public float f;
        public long g;
        public int h;
        public int i;
        public int j;
        public int l;
        public final float o;
        public float m = ViewConfiguration.getScrollFriction();
        public int n = 0;
        public boolean k = true;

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
            float[] fArr = q;
            r[100] = 1.0f;
            fArr[100] = 1.0f;
        }

        public a(Context context) {
            this.o = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        }

        public final void a(int i, int i2, int i3) {
            float abs = Math.abs(((float) (i3 - i)) / ((float) (i2 - i)));
            int i4 = (int) (abs * 100.0f);
            if (i4 < 100) {
                float f = ((float) i4) / 100.0f;
                int i5 = i4 + 1;
                float[] fArr = r;
                float f2 = fArr[i4];
                this.h = (int) (((float) this.h) * kw5.a(fArr[i5], f2, (abs - f) / ((((float) i5) / 100.0f) - f), f2));
            }
        }

        public final boolean b() {
            float f;
            int i = this.n;
            if (i == 0) {
                int i2 = this.h;
                if (i2 >= this.i) {
                    return false;
                }
                int i3 = this.c;
                this.f8287a = i3;
                this.b = i3;
                int i4 = (int) this.e;
                this.d = i4;
                if (i4 > 0) {
                    f = -2000.0f;
                } else {
                    f = 2000.0f;
                }
                this.f = f;
                this.g += (long) i2;
                d();
            } else if (i == 1) {
                return false;
            } else {
                if (i == 2) {
                    this.g += (long) this.h;
                    g(this.c, this.f8287a);
                }
            }
            h();
            return true;
        }

        public final void c(int i, int i2, int i3, int i4, int i5) {
            double d;
            this.l = i5;
            this.k = false;
            this.d = i2;
            float f = (float) i2;
            this.e = f;
            this.i = 0;
            this.h = 0;
            this.g = AnimationUtils.currentAnimationTimeMillis();
            this.f8287a = i;
            this.b = i;
            if (i > i4 || i < i3) {
                f(i, i3, i4, i2);
                return;
            }
            this.n = 0;
            if (i2 != 0) {
                float f2 = this.m;
                float f3 = this.o;
                double log = Math.log((double) ((((float) Math.abs(i2)) * 0.35f) / (f2 * f3)));
                float f4 = p;
                int exp = (int) (Math.exp(log / (((double) f4) - 1.0d)) * 1000.0d);
                this.i = exp;
                this.h = exp;
                double d2 = (double) f4;
                d = Math.exp((d2 / (d2 - 1.0d)) * Math.log((double) ((((float) Math.abs(i2)) * 0.35f) / (this.m * f3)))) * ((double) (this.m * f3));
            } else {
                d = 0.0d;
            }
            int signum = (int) (d * ((double) Math.signum(f)));
            this.j = signum;
            int i6 = i + signum;
            this.c = i6;
            if (i6 < i3) {
                a(this.f8287a, i6, i3);
                this.c = i3;
            }
            int i7 = this.c;
            if (i7 > i4) {
                a(this.f8287a, i7, i4);
                this.c = i4;
            }
        }

        public final void d() {
            int i = this.d;
            float f = ((float) i) * ((float) i);
            float abs = f / (Math.abs(this.f) * 2.0f);
            float signum = Math.signum((float) this.d);
            int i2 = this.l;
            if (abs > ((float) i2)) {
                this.f = ((-signum) * f) / (((float) i2) * 2.0f);
                abs = (float) i2;
            }
            this.l = (int) abs;
            this.n = 2;
            int i3 = this.f8287a;
            int i4 = this.d;
            if (i4 <= 0) {
                abs = -abs;
            }
            this.c = i3 + ((int) abs);
            this.h = -((int) ((((float) i4) * 1000.0f) / this.f));
        }

        public final boolean e(int i, int i2, int i3) {
            this.k = true;
            this.c = i;
            this.f8287a = i;
            this.b = i;
            this.d = 0;
            this.g = AnimationUtils.currentAnimationTimeMillis();
            this.h = 0;
            if (i < i2) {
                g(i, i2);
            } else if (i > i3) {
                g(i, i3);
            }
            return !this.k;
        }

        public final void f(int i, int i2, int i3, int i4) {
            boolean z;
            int i5;
            int i6;
            int i7;
            float f;
            boolean z2 = true;
            if (i <= i2 || i >= i3) {
                if (i > i3) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i5 = i3;
                } else {
                    i5 = i2;
                }
                int i8 = i - i5;
                if (i8 * i4 < 0) {
                    z2 = false;
                }
                if (z2) {
                    if (i4 != 0) {
                        i8 = i4;
                    }
                    if (i8 > 0) {
                        f = -2000.0f;
                    } else {
                        f = 2000.0f;
                    }
                    this.f = f;
                    float f2 = (float) i4;
                    float sqrt = (float) Math.sqrt((((double) ((((f2 * f2) / 2.0f) / Math.abs(f)) + ((float) Math.abs(i5 - i)))) * 2.0d) / ((double) Math.abs(this.f)));
                    this.g -= (long) ((int) ((sqrt - (((float) (-i4)) / f)) * 1000.0f));
                    this.f8287a = i5;
                    this.b = i5;
                    this.d = (int) ((-this.f) * sqrt);
                    d();
                    return;
                }
                float f3 = this.m;
                float f4 = this.o;
                double log = Math.log((double) ((((float) Math.abs(i4)) * 0.35f) / (f3 * f4)));
                double d = (double) p;
                if (Math.exp((d / (d - 1.0d)) * log) * ((double) (this.m * f4)) > ((double) Math.abs(i8))) {
                    if (z) {
                        i6 = i2;
                    } else {
                        i6 = i;
                    }
                    if (z) {
                        i7 = i;
                    } else {
                        i7 = i3;
                    }
                    c(i, i4, i6, i7, this.l);
                    return;
                }
                g(i, i5);
                return;
            }
            Log.e("OverScroller", "startAfterEdge called from a valid position");
            this.k = true;
        }

        public final void g(int i, int i2) {
            float f;
            this.k = false;
            this.n = 1;
            this.f8287a = i;
            this.b = i;
            this.c = i2;
            int i3 = i - i2;
            if (i3 > 0) {
                f = -2000.0f;
            } else {
                f = 2000.0f;
            }
            this.f = f;
            this.d = -i3;
            this.l = Math.abs(i3);
            this.h = ((int) (Math.sqrt((((double) i3) * -2.0d) / ((double) this.f)) * 1000.0d)) / 2;
        }

        public final boolean h() {
            double d;
            float f;
            float f2;
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - this.g;
            if (currentAnimationTimeMillis != 0) {
                int i = this.h;
                if (currentAnimationTimeMillis > ((long) i)) {
                    return false;
                }
                int i2 = this.n;
                if (i2 == 0) {
                    int i3 = this.i;
                    float f3 = ((float) currentAnimationTimeMillis) / ((float) i3);
                    int i4 = (int) (f3 * 100.0f);
                    if (i4 < 100) {
                        float f4 = ((float) i4) / 100.0f;
                        int i5 = i4 + 1;
                        float[] fArr = q;
                        float f5 = fArr[i4];
                        f = (fArr[i5] - f5) / ((((float) i5) / 100.0f) - f4);
                        f2 = kw5.a(f3, f4, f, f5);
                    } else {
                        f2 = 1.0f;
                        f = 0.0f;
                    }
                    int i6 = this.j;
                    this.e = ((f * ((float) i6)) / ((float) i3)) * 1000.0f;
                    d = (double) (f2 * ((float) i6));
                } else if (i2 == 1) {
                    float f6 = ((float) currentAnimationTimeMillis) / ((float) i);
                    float f7 = f6 * f6;
                    float signum = Math.signum((float) this.d);
                    int i7 = this.l;
                    float f8 = (3.0f * f7) - ((2.0f * f6) * f7);
                    this.e = ((-f6) + f7) * signum * ((float) i7) * 6.0f;
                    d = (double) (f8 * ((float) i7) * signum);
                } else if (i2 != 2) {
                    d = 0.0d;
                } else {
                    float f9 = ((float) currentAnimationTimeMillis) / 1000.0f;
                    int i8 = this.d;
                    float f10 = this.f;
                    this.e = (f10 * f9) + ((float) i8);
                    d = (double) ((((f10 * f9) * f9) / 2.0f) + (((float) i8) * f9));
                }
                this.b = this.f8287a + ((int) Math.round(d));
                return true;
            } else if (this.h > 0) {
                return true;
            } else {
                return false;
            }
        }
    }

    /* compiled from: SnapOverScroller.java */
    /* loaded from: classes8.dex */
    public static class b implements Interpolator {

        /* renamed from: a  reason: collision with root package name */
        public static final float f8288a;
        public static final float b;

        static {
            float a2 = 1.0f / a(1.0f);
            f8288a = a2;
            b = 1.0f - (a(1.0f) * a2);
        }

        public static float a(float f) {
            float f2 = f * 8.0f;
            if (f2 < 1.0f) {
                return f2 - (1.0f - ((float) Math.exp((double) (-f2))));
            }
            return kw5.a(1.0f, (float) Math.exp((double) (1.0f - f2)), 0.63212055f, 0.36787945f);
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float a2 = a(f) * f8288a;
            if (a2 > 0.0f) {
                return a2 + b;
            }
            return a2;
        }
    }

    public ozk(Context context) {
        this.b = new a(context);
        this.c = new a(context);
    }

    public final boolean a() {
        if (!this.b.k || !this.c.k) {
            return false;
        }
        return true;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final void abortAnimation() {
        a aVar = this.b;
        aVar.b = aVar.c;
        aVar.k = true;
        a aVar2 = this.c;
        aVar2.b = aVar2.c;
        aVar2.k = true;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final boolean computeScrollOffset() {
        if (a()) {
            return false;
        }
        int i = this.f8286a;
        a aVar = this.c;
        a aVar2 = this.b;
        if (i == 0) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - aVar2.g;
            int i2 = aVar2.h;
            if (currentAnimationTimeMillis < ((long) i2)) {
                float interpolation = this.d.getInterpolation(((float) currentAnimationTimeMillis) / ((float) i2));
                int i3 = aVar2.f8287a;
                aVar2.b = Math.round(((float) (aVar2.c - i3)) * interpolation) + i3;
                int i4 = aVar.f8287a;
                aVar.b = Math.round(interpolation * ((float) (aVar.c - i4))) + i4;
            } else {
                abortAnimation();
            }
        } else if (i == 1) {
            if (!aVar2.k && !aVar2.h() && !aVar2.b()) {
                aVar2.b = aVar2.c;
                aVar2.k = true;
            }
            if (!aVar.k && !aVar.h() && !aVar.b()) {
                aVar.b = aVar.c;
                aVar.k = true;
            }
        }
        return true;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        fling(i, i2, i3, i4, i5, i6, i7, i8, 0, 0);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final int getCOUICurrX() {
        return 0;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final int getCOUICurrY() {
        return this.c.b;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final int getCOUIFinalX() {
        return 0;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final int getCOUIFinalY() {
        return this.c.c;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final float getCurrVelocity() {
        return (float) Math.hypot((double) this.b.e, (double) this.c.e);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final float getCurrVelocityX() {
        return 0.0f;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final float getCurrVelocityY() {
        return this.c.e;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final boolean isCOUIFinished() {
        return a();
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final boolean isScrollingInDirection(float f, float f2) {
        a aVar = this.b;
        int i = aVar.c - aVar.f8287a;
        a aVar2 = this.c;
        int i2 = aVar2.c - aVar2.f8287a;
        if (!a() && Math.signum(f) == Math.signum((float) i) && Math.signum(f2) == Math.signum((float) i2)) {
            return true;
        }
        return false;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final void notifyHorizontalEdgeReached(int i, int i2, int i3) {
        a aVar = this.b;
        if (aVar.n == 0) {
            aVar.l = i3;
            aVar.g = AnimationUtils.currentAnimationTimeMillis();
            aVar.f(i, i2, i2, (int) aVar.e);
        }
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final void notifyVerticalEdgeReached(int i, int i2, int i3) {
        a aVar = this.c;
        if (aVar.n == 0) {
            aVar.l = i3;
            aVar.g = AnimationUtils.currentAnimationTimeMillis();
            aVar.f(i, i2, i2, (int) aVar.e);
        }
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final void setFinalX(int i) {
        a aVar = this.b;
        int i2 = aVar.c;
        if (i2 != i) {
            aVar.a(aVar.f8287a, i2, i);
            aVar.i = aVar.h;
        }
        aVar.c = i;
        aVar.j = i - aVar.f8287a;
        aVar.k = false;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final void setFinalY(int i) {
        a aVar = this.c;
        int i2 = aVar.c;
        if (i2 != i) {
            aVar.a(aVar.f8287a, i2, i);
            aVar.i = aVar.h;
        }
        aVar.c = i;
        aVar.j = i - aVar.f8287a;
        aVar.k = false;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final void setInterpolator(Interpolator interpolator) {
        if (interpolator == null) {
            this.d = new b();
        } else {
            this.d = interpolator;
        }
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final boolean springBack(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f8286a = 1;
        boolean e = this.b.e(i, i3, i4);
        boolean e2 = this.c.e(i2, i5, i6);
        if (e || e2) {
            return true;
        }
        return false;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final void startScroll(int i, int i2, int i3, int i4) {
        startScroll(i, i2, i3, i4, 250);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final void fling(int i, int i2, int i3, int i4) {
        fling(i, 0, i2, 0, i3, i4, 0, 0);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        this.f8286a = 0;
        a aVar = this.b;
        aVar.k = false;
        aVar.f8287a = i;
        aVar.b = i;
        aVar.c = i + i3;
        aVar.g = AnimationUtils.currentAnimationTimeMillis();
        aVar.h = i5;
        aVar.f = 0.0f;
        aVar.d = 0;
        a aVar2 = this.c;
        aVar2.k = false;
        aVar2.f8287a = i2;
        aVar2.b = i2;
        aVar2.c = i2 + i4;
        aVar2.g = AnimationUtils.currentAnimationTimeMillis();
        aVar2.h = i5;
        aVar2.f = 0.0f;
        aVar2.d = 0;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        if (!this.e || a()) {
            i14 = i3;
        } else {
            float f = this.b.e;
            float f2 = this.c.e;
            i14 = i3;
            float f3 = (float) i14;
            if (Math.signum(f3) == Math.signum(f)) {
                i13 = i4;
                float f4 = (float) i13;
                if (Math.signum(f4) == Math.signum(f2)) {
                    i11 = (int) (f3 + f);
                    i12 = (int) (f4 + f2);
                    this.f8286a = 1;
                    this.b.c(i, i11, i5, i6, i9);
                    this.c.c(i2, i12, i7, i8, i10);
                }
                i12 = i13;
                i11 = i14;
                this.f8286a = 1;
                this.b.c(i, i11, i5, i6, i9);
                this.c.c(i2, i12, i7, i8, i10);
            }
        }
        i13 = i4;
        i12 = i13;
        i11 = i14;
        this.f8286a = 1;
        this.b.c(i, i11, i5, i6, i9);
        this.c.c(i2, i12, i7, i8, i10);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final void setCOUIFriction(float f) {
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final void setCurrVelocityX(float f) {
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final void setCurrVelocityY(float f) {
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final void setFlingFriction(float f) {
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final void setIsScrollView(boolean z) {
    }
}
