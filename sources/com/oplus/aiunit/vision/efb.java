package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import androidx.annotation.Nullable;

/* compiled from: Keyframe.java */
/* loaded from: classes7.dex */
public class efb<T> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final ky6 f3661a;
    @Nullable
    public final T b;
    @Nullable
    public T c;
    @Nullable
    public final Interpolator d;
    @Nullable
    public final Interpolator e;
    @Nullable
    public final Interpolator f;
    public final float g;
    @Nullable
    public Float h;
    public float i;
    public float j;
    public int k;
    public int l;
    public float m;
    public float n;
    public PointF o;
    public PointF p;

    public efb(ky6 ky6, @Nullable T t, @Nullable T t2, @Nullable Interpolator interpolator, float f, @Nullable Float f2) {
        this.i = -3987645.8f;
        this.j = -3987645.8f;
        this.k = 784923401;
        this.l = 784923401;
        this.m = Float.MIN_VALUE;
        this.n = Float.MIN_VALUE;
        this.o = null;
        this.p = null;
        this.f3661a = ky6;
        this.b = t;
        this.c = t2;
        this.d = interpolator;
        this.e = null;
        this.f = null;
        this.g = f;
        this.h = f2;
    }

    public final float a() {
        ky6 ky6 = this.f3661a;
        if (ky6 == null) {
            return 1.0f;
        }
        if (this.n == Float.MIN_VALUE) {
            if (this.h == null) {
                this.n = 1.0f;
            } else {
                this.n = ((this.h.floatValue() - this.g) / (ky6.l - ky6.k)) + b();
            }
        }
        return this.n;
    }

    public final float b() {
        ky6 ky6 = this.f3661a;
        if (ky6 == null) {
            return 0.0f;
        }
        if (this.m == Float.MIN_VALUE) {
            float f = ky6.k;
            this.m = (this.g - f) / (ky6.l - f);
        }
        return this.m;
    }

    public final boolean c() {
        if (this.d == null && this.e == null && this.f == null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return "Keyframe{startValue=" + this.b + ", endValue=" + this.c + ", startFrame=" + this.g + ", endFrame=" + this.h + ", interpolator=" + this.d + '}';
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public efb(ky6 ky6, @Nullable Object obj, @Nullable Object obj2, @Nullable Interpolator interpolator, @Nullable Interpolator interpolator2, float f) {
        this.i = -3987645.8f;
        this.j = -3987645.8f;
        this.k = 784923401;
        this.l = 784923401;
        this.m = Float.MIN_VALUE;
        this.n = Float.MIN_VALUE;
        this.o = null;
        this.p = null;
        this.f3661a = ky6;
        this.b = obj;
        this.c = obj2;
        this.d = null;
        this.e = interpolator;
        this.f = interpolator2;
        this.g = f;
        this.h = null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: android.graphics.PointF */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: android.graphics.PointF */
    /* JADX WARN: Multi-variable type inference failed */
    public efb(ky6 ky6, @Nullable PointF pointF, @Nullable PointF pointF2, @Nullable Interpolator interpolator, @Nullable Interpolator interpolator2, @Nullable Interpolator interpolator3, float f, @Nullable Float f2) {
        this.i = -3987645.8f;
        this.j = -3987645.8f;
        this.k = 784923401;
        this.l = 784923401;
        this.m = Float.MIN_VALUE;
        this.n = Float.MIN_VALUE;
        this.o = null;
        this.p = null;
        this.f3661a = ky6;
        this.b = pointF;
        this.c = pointF2;
        this.d = interpolator;
        this.e = interpolator2;
        this.f = interpolator3;
        this.g = f;
        this.h = f2;
    }

    public efb(T t) {
        this.i = -3987645.8f;
        this.j = -3987645.8f;
        this.k = 784923401;
        this.l = 784923401;
        this.m = Float.MIN_VALUE;
        this.n = Float.MIN_VALUE;
        this.o = null;
        this.p = null;
        this.f3661a = null;
        this.b = t;
        this.c = t;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = Float.MIN_VALUE;
        this.h = Float.valueOf(Float.MAX_VALUE);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.aiunit.vision.r89 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.oplus.aiunit.vision.r89 */
    /* JADX WARN: Multi-variable type inference failed */
    public efb(r89 r89, r89 r892) {
        this.i = -3987645.8f;
        this.j = -3987645.8f;
        this.k = 784923401;
        this.l = 784923401;
        this.m = Float.MIN_VALUE;
        this.n = Float.MIN_VALUE;
        this.o = null;
        this.p = null;
        this.f3661a = null;
        this.b = r89;
        this.c = r892;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = Float.MIN_VALUE;
        this.h = Float.valueOf(Float.MAX_VALUE);
    }
}
