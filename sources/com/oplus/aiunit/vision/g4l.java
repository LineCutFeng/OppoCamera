package com.oplus.aiunit.vision;

/* compiled from: Spring.java */
/* loaded from: classes11.dex */
public final class g4l {
    public float f;
    public float g;
    public float j;
    public final c92 k;
    public final c92 l;
    public final uan m;
    public final uan o;
    public final uan q;

    /* renamed from: a  reason: collision with root package name */
    public g4l f4418a = null;
    public g4l b = null;
    public float h = 0.0f;
    public float i = 0.0f;
    public final uan n = new uan(0.0f, 0.0f);
    public final uan p = new uan(0.0f, 0.0f);
    public final xbc r = new xbc();
    public boolean e = false;
    public final x5m c = new x5m(1);
    public final x5m d = new x5m(1);

    public g4l(uan uan, j4l j4l) {
        uan uan2 = new uan(0.0f, 0.0f);
        this.m = uan2;
        uan uan3 = new uan(0.0f, 0.0f);
        this.o = uan3;
        this.q = uan;
        this.k = j4l.f5748a;
        c92 c92 = j4l.b;
        this.l = c92;
        if (j4l.d >= 0.0f && j4l.e >= 0.0f) {
            uan3.c(j4l.c);
            float f = uan3.f10727a;
            uan2.f10727a = f;
            float f2 = uan3.b;
            uan2.b = f2;
            uan uan4 = c92.f2687a;
            uan2.f10727a = f - uan4.f10727a;
            uan2.b = f2 - uan4.b;
            this.f = j4l.d;
            this.g = j4l.e;
        }
    }

    public final void a(uan uan) {
        uan uan2 = this.o;
        uan2.getClass();
        uan2.f10727a = uan.f10727a;
        uan2.b = uan.b;
    }
}
