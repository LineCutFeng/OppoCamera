package com.oplus.aiunit.vision;

import android.graphics.RectF;

/* compiled from: DragBehavior.java */
/* loaded from: classes11.dex */
public final class iu5 extends jn1 {
    public c92 m;
    public final j4l n;
    public g4l o;
    public boolean p = false;
    public final boolean q = true;

    public iu5() {
        d();
        j4l j4l = new j4l();
        this.n = j4l;
        j4l.d = 2000000.0f;
        j4l.e = 100.0f;
    }

    @Override // com.oplus.aiunit.vision.jn1
    public final int i() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.jn1
    public final boolean j() {
        return !this.p;
    }

    @Override // com.oplus.aiunit.vision.jn1
    public final void k(c92 c92) {
        super.k(c92);
        j4l j4l = this.n;
        if (j4l != null) {
            j4l.f5748a = c92;
        }
    }

    @Override // com.oplus.aiunit.vision.jn1
    public final void m() {
        super.m();
        this.i.n = this.j.d;
        j4l j4l = this.n;
        if (j4l != null) {
            c92 a2 = a("SimulateTouch", this.m);
            this.m = a2;
            j4l.b = a2;
        }
    }

    @Override // com.oplus.aiunit.vision.jn1
    public final void n() {
        p();
        c92 c92 = this.m;
        if (c92 != null) {
            e(c92);
        }
    }

    @Override // com.oplus.aiunit.vision.jn1
    public final boolean p() {
        if (f()) {
            this.g.g.a(this.o);
            this.m.m = false;
        }
        return super.p();
    }

    public final void u(float f, float f2) {
        c92 c92 = this.i;
        float f3 = an4.c;
        uan uan = c92.d;
        uan.f10727a = (f - f2) / f3;
        uan.b = 0.0f / f3;
        c92.d(this);
        this.i.e.d();
        c92 c922 = this.m;
        if (c922 != null) {
            c922.e.d();
        }
        uan uan2 = this.h.d;
        float w = w(f / an4.c);
        float x = x(0.0f / an4.c);
        uan2.f10727a = w;
        uan2.b = x;
        uan uan3 = this.h.d;
        jn1.q(this.i, uan3);
        c92 c923 = this.m;
        if (c923 != null) {
            jn1.q(c923, uan3);
        }
        this.p = true;
        super.o();
        if (b(this.j)) {
            this.k.a(this.h.d);
            g4l c = c(this.n, this.m);
            this.o = c;
            if (c != null) {
                c.a(this.h.d);
                this.m.m = true;
            }
        }
    }

    public final void v() {
        float f;
        jn1 jn1;
        float f2;
        if (f()) {
            this.g.g.a(this.o);
            this.m.m = false;
        }
        c92 c92 = this.m;
        float f3 = 0.0f;
        if (c92 != null) {
            uan uan = c92.e;
            float f4 = uan.f10727a;
            if (f4 == 0.0f) {
                f2 = 0.0f;
            } else {
                f2 = e7j.a(0.0f) * (f4 / e7j.a(f4));
            }
            float f5 = uan.b;
            if (f5 != 0.0f) {
                f3 = e7j.a(0.0f) * (f5 / e7j.a(f5));
            }
            f = f3;
            f3 = f2;
        } else {
            f = 0.0f;
        }
        uan uan2 = this.h.g;
        uan2.f10727a = f3;
        uan2.b = f;
        this.p = false;
        c92 c922 = this.i;
        RectF rectF = c922.i;
        if (rectF != null && (jn1 = c922.g) != null && jn1 == this) {
            rectF.setEmpty();
        }
    }

    public final float w(float f) {
        RectF rectF;
        if (!this.q && (rectF = this.i.i) != null && (this.c || !rectF.isEmpty())) {
            RectF rectF2 = this.i.i;
            float f2 = rectF2.left;
            if (f < f2) {
                return f2;
            }
            float f3 = rectF2.right;
            if (f > f3) {
                return f3;
            }
        }
        return f;
    }

    public final float x(float f) {
        RectF rectF;
        if (!this.q && (rectF = this.i.i) != null && (this.c || !rectF.isEmpty())) {
            RectF rectF2 = this.i.i;
            float f2 = rectF2.top;
            if (f < f2) {
                return f2;
            }
            float f3 = rectF2.bottom;
            if (f > f3) {
                return f3;
            }
        }
        return f;
    }

    public final void y(float f, float f2) {
        c92 c92 = this.i;
        if (c92 != null) {
            c92.n = f;
        }
        j4l j4l = this.j;
        if (j4l != null) {
            j4l.d = f;
            j4l.e = f2;
            g4l g4l = this.k;
            if (g4l != null) {
                g4l.f = f;
                g4l.g = f2;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.jn1
    public final void l() {
    }
}
