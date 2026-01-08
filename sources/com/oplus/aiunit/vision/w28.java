package com.oplus.aiunit.vision;

import android.graphics.RectF;

/* compiled from: FlingBehavior.java */
/* loaded from: classes11.dex */
public final class w28 extends jn1 {
    public final RectF m;
    public c92 n;
    public boolean o;
    public boolean p;
    public float q;
    public float r;
    public int s;
    public final int t;
    public float u;
    public float v;
    public boolean w;

    public w28(float f) {
        this(4, new RectF(0.0f, 0.0f, f, f));
    }

    public final void A(RectF rectF) {
        if (rectF != null && !rectF.isEmpty()) {
            RectF rectF2 = this.m;
            rectF2.set(rectF);
            c92 c92 = this.i;
            if (c92 != null) {
                c92.b(rectF2);
                this.i.d(this);
            }
        }
    }

    public final void B(float f, float f2) {
        if (this.i != null && x()) {
            c92 c92 = this.i;
            if (c92.n == 50.0f) {
                c92.n = f;
            }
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

    public final void C() {
        super.o();
        if (this.i.d(this) && x()) {
            uan uan = this.i.f2687a;
            u(uan.f10727a, uan.b);
            this.o = y();
            this.p = z();
            this.q = v(this.i.f2687a.f10727a);
            this.r = w(this.i.f2687a.b);
            c92 c92 = this.n;
            c92.m = true;
            c92.a(this.i.e);
            jn1.q(this.n, this.i.f2687a);
            if (b(this.j)) {
                g4l g4l = this.k;
                float f = this.q;
                float f2 = this.r;
                uan uan2 = g4l.o;
                uan2.f10727a = f;
                uan2.b = f2;
            }
        }
        float f3 = this.v;
        if (f3 != 0.0f) {
            c92 c922 = this.i;
            this.u = c922.s;
            c922.s = f3;
            c92 c923 = this.n;
            if (c923 != null) {
                c923.s = f3;
            }
        }
    }

    public final void D(float f) {
        this.w = true;
        uan uan = this.i.e;
        float f2 = an4.c;
        uan.f10727a = f / f2;
        uan.b = 0.0f / f2;
        C();
        this.w = false;
    }

    public final void E(uan uan) {
        jn1.q(this.i, uan);
        g4l g4l = this.k;
        if (g4l != null) {
            float f = this.q;
            float f2 = this.r;
            uan uan2 = g4l.o;
            uan2.f10727a = f;
            uan2.b = f2;
            jn1.q(this.n, uan);
        }
    }

    @Override // com.oplus.aiunit.vision.jn1
    public final void g() {
        c92 c92 = this.i;
        if (c92.i != null) {
            uan uan = c92.f2687a;
            u(uan.f10727a, uan.b);
        }
        int i = this.t;
        if (i != 0) {
            boolean z = true;
            if (i == 1) {
                this.h.d.c(this.i.f2687a);
                if (!this.o) {
                    this.q = v(this.h.d.f10727a);
                } else {
                    this.h.d.f10727a = this.n.f2687a.f10727a;
                }
                if (y()) {
                    this.o = true;
                }
                if (!this.p) {
                    this.r = w(this.h.d.b);
                } else {
                    this.h.d.b = this.n.f2687a.b;
                }
                if (z()) {
                    this.p = true;
                }
                E(this.h.d);
            } else if (i == 2) {
                if (this.o || this.p) {
                    this.h.d.c(this.n.f2687a);
                } else {
                    if (this.s == 0) {
                        z = false;
                    }
                    if (z) {
                        c92 c922 = this.i;
                        uan uan2 = c922.e;
                        uan2.b(0.5f);
                        uan2.f10727a = -uan2.f10727a;
                        uan2.b = -uan2.b;
                        c922.a(uan2);
                    }
                    uan uan3 = this.h.d;
                    float v = v(this.i.f2687a.f10727a);
                    float w = w(this.i.f2687a.b);
                    uan3.f10727a = v;
                    uan3.b = w;
                    this.q = v(this.h.d.f10727a);
                    this.r = w(this.h.d.b);
                }
                E(this.h.d);
            } else if (i == 3) {
                if (this.o || this.p) {
                    this.h.d.c(this.n.f2687a);
                } else {
                    if (this.s == 0) {
                        z = false;
                    }
                    if (z) {
                        this.i.e.d();
                    }
                    uan uan4 = this.h.d;
                    float v2 = v(this.i.f2687a.f10727a);
                    float w2 = w(this.i.f2687a.b);
                    uan4.f10727a = v2;
                    uan4.b = w2;
                    this.q = v(this.h.d.f10727a);
                    this.r = w(this.h.d.b);
                }
                E(this.h.d);
            } else if (i == 4) {
                this.h.d.c(this.i.f2687a);
                if (!this.o) {
                    this.q = v(this.h.d.f10727a);
                } else {
                    this.h.d.f10727a = this.n.f2687a.f10727a;
                }
                if (y()) {
                    this.o = true;
                } else {
                    this.o = false;
                }
                if (!this.p) {
                    this.r = w(this.h.d.b);
                } else {
                    this.h.d.b = this.n.f2687a.b;
                }
                if (z()) {
                    this.p = true;
                } else {
                    this.p = false;
                }
                E(this.h.d);
            }
        } else {
            this.h.d.c(this.i.f2687a);
            jn1.q(this.i, this.h.d);
        }
        super.g();
    }

    @Override // com.oplus.aiunit.vision.jn1
    public final int i() {
        return 2;
    }

    @Override // com.oplus.aiunit.vision.jn1
    public final boolean j() {
        boolean z;
        boolean z2;
        if (x()) {
            return super.j();
        }
        uan uan = this.i.e;
        if (e7j.a(uan.f10727a) < an4.b) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (e7j.a(uan.b) < an4.b) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.jn1
    public final void k(c92 c92) {
        if (x()) {
            super.k(c92);
        }
    }

    @Override // com.oplus.aiunit.vision.jn1
    public final void l() {
        super.l();
        c92 c92 = this.n;
        if (c92 != null) {
            jn1.q(c92, this.h.d);
        }
    }

    @Override // com.oplus.aiunit.vision.jn1
    public final void m() {
        RectF rectF = this.m;
        if (rectF != null && !rectF.isEmpty()) {
            this.i.b(rectF);
            this.i.d(this);
            if (x()) {
                c92 c92 = this.i;
                if (c92.n == 50.0f) {
                    c92.n = this.j.d;
                }
            }
        }
        if (this.j != null) {
            c92 a2 = a("Assist", this.n);
            this.n = a2;
            this.j.b = a2;
        }
    }

    @Override // com.oplus.aiunit.vision.jn1
    public final void n() {
        p();
        c92 c92 = this.i;
        RectF rectF = c92.h;
        if (rectF != null && !rectF.isEmpty() && c92.g == this) {
            c92.h = null;
            c92.i = null;
            c92.n = 50.0f;
        }
        if (x()) {
            f();
            this.s = 0;
            this.o = false;
            this.p = false;
            e(this.n);
        }
    }

    @Override // com.oplus.aiunit.vision.jn1
    public final boolean p() {
        jn1 jn1;
        float f = this.u;
        if (f != 0.0f) {
            this.i.s = f;
            c92 c92 = this.n;
            if (c92 != null) {
                c92.s = f;
            }
        }
        c92 c922 = this.i;
        RectF rectF = c922.i;
        if (!(rectF == null || (jn1 = c922.g) == null || jn1 != this)) {
            rectF.setEmpty();
        }
        if (x()) {
            f();
            this.s = 0;
            this.o = false;
            this.p = false;
            this.n.m = false;
        }
        return super.p();
    }

    @Override // com.oplus.aiunit.vision.jn1
    public final void r() {
        if (!this.w) {
            super.r();
        }
    }

    public final void u(float f, float f2) {
        this.s = 0;
        RectF rectF = this.i.i;
        if (rectF == null) {
            return;
        }
        if (this.c || !rectF.isEmpty()) {
            RectF rectF2 = this.i.i;
            if (f < rectF2.left) {
                this.s |= 1;
            } else if (f > rectF2.right) {
                this.s |= 4;
            }
            if (f2 < rectF2.top) {
                this.s |= 2;
            } else if (f2 > rectF2.bottom) {
                this.s |= 8;
            }
        }
    }

    public final float v(float f) {
        RectF rectF = this.i.i;
        if (rectF == null) {
            return f;
        }
        if (!this.c && rectF.isEmpty()) {
            return f;
        }
        RectF rectF2 = this.i.i;
        float f2 = rectF2.left;
        if (f < f2) {
            return f2;
        }
        float f3 = rectF2.right;
        if (f > f3) {
            return f3;
        }
        return f;
    }

    public final float w(float f) {
        RectF rectF = this.i.i;
        if (rectF == null) {
            return f;
        }
        if (!this.c && rectF.isEmpty()) {
            return f;
        }
        RectF rectF2 = this.i.i;
        float f2 = rectF2.top;
        if (f < f2) {
            return f2;
        }
        float f3 = rectF2.bottom;
        if (f > f3) {
            return f3;
        }
        return f;
    }

    public final boolean x() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i = this.t;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (i == 3) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                if (i == 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    if (i == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (!z4) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final boolean y() {
        boolean z;
        boolean z2;
        int i = this.s;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        if ((i & 4) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return true;
        }
        return false;
    }

    public final boolean z() {
        boolean z;
        boolean z2;
        int i = this.s;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        if ((i & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return true;
        }
        return false;
    }

    public w28(int i, RectF rectF) {
        this.m = new RectF();
        this.o = false;
        this.p = false;
        this.q = 0.0f;
        this.r = 0.0f;
        this.s = 0;
        this.t = 0;
        this.t = i;
        A(rectF);
        if (x()) {
            j4l j4l = new j4l();
            this.j = j4l;
            j4l.d = 1.0f;
            j4l.e = 0.4f;
        }
        this.u = 0.0f;
        this.v = 0.0f;
        this.w = false;
    }
}
