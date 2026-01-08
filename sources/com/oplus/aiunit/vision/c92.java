package com.oplus.aiunit.vision;

import android.graphics.RectF;

/* compiled from: Body.java */
/* loaded from: classes11.dex */
public final class c92 {

    /* renamed from: a  reason: collision with root package name */
    public final uan f2687a;
    public RectF h;
    public RectF i;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public int t;
    public int u;
    public final boolean v;
    public final uan b = new uan(0.0f, 0.0f);
    public final uan c = new uan(0.0f, 0.0f);
    public final uan d = new uan(0.0f, 0.0f);
    public final uan e = new uan(0.0f, 0.0f);
    public final uan f = new uan(0.0f, 0.0f);
    public jn1 g = null;
    public boolean m = false;
    public float n = 50.0f;
    public boolean w = false;
    public String x = "";
    public x5m l = null;
    public c92 j = null;
    public c92 k = null;

    public c92(uan uan, int i, int i2, float f, float f2) {
        uan uan2 = new uan(0.0f, 0.0f);
        this.f2687a = uan2;
        this.v = false;
        this.t = i;
        this.u = i2;
        uan2.f10727a = uan.f10727a;
        uan2.b = uan.b;
        c(f, f2);
        this.v = true;
    }

    public final void a(uan uan) {
        if (this.t != 0) {
            uan uan2 = this.e;
            uan2.getClass();
            uan2.f10727a = uan.f10727a;
            uan2.b = uan.b;
        }
    }

    public final void b(RectF rectF) {
        if (rectF != null && !rectF.isEmpty()) {
            if (this.h == null) {
                this.h = new RectF();
            }
            RectF rectF2 = this.h;
            float f = rectF.left;
            float f2 = an4.c;
            rectF2.set(f / f2, rectF.top / f2, rectF.right / f2, rectF.bottom / f2);
        }
    }

    public final void c(float f, float f2) {
        this.o = f;
        this.p = f2;
        if (this.t == 0) {
            this.q = 1.0f;
            this.r = 1.0f;
            this.s = 0.0f;
            return;
        }
        float f3 = f * f2 * 1.0f;
        if (f3 < 1.0f) {
            f3 = 1.0f;
        }
        this.q = f3;
        this.r = 1.0f / f3;
        this.s = (((float) StrictMath.sqrt((double) f3)) * 2.8600001f) + 2.2141f;
        if (!this.v || this.u == 1) {
            uan uan = this.b;
            uan.f10727a = this.o * 0.5f;
            uan.b = this.p * 0.5f;
            uan uan2 = this.f2687a;
            uan uan3 = this.c;
            uan3.c(uan2);
            uan3.a(uan);
        }
    }

    public final boolean d(jn1 jn1) {
        RectF rectF = this.h;
        if (rectF == null || rectF.isEmpty()) {
            return false;
        }
        this.g = jn1;
        if (this.i == null) {
            this.i = new RectF();
        }
        RectF rectF2 = this.i;
        RectF rectF3 = this.h;
        float f = rectF3.left;
        uan uan = this.d;
        float f2 = uan.f10727a;
        float f3 = rectF3.top;
        float f4 = uan.b;
        rectF2.set(f + f2, f3 + f4, rectF3.right - (this.o - f2), rectF3.bottom - (this.p - f4));
        return true;
    }

    public final String toString() {
        return "Body{mType=" + this.t + ", mProperty=" + this.u + ", mLinearVelocity=" + this.e + ", mLinearDamping=" + this.s + ", mPosition=" + this.f2687a + ", mHookPosition=" + this.d + ", mOriginActiveRect=" + this.h + ", mActiveRect=" + this.i + ", mTag='" + this.x + "'}@" + hashCode();
    }
}
