package com.oplus.aiunit.vision;

import android.view.View;
import androidx.collection.ArraySet;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: BaseBehavior.java */
/* loaded from: classes11.dex */
public abstract class jn1 {
    public HashMap<String, i38> f;
    public z2n h;
    public c92 i;
    public j4l j;
    public Object l;

    /* renamed from: a  reason: collision with root package name */
    public float f5960a = 1.0f;
    public boolean b = false;
    public boolean c = false;
    public boolean d = false;
    public i38 e = null;
    public a3h g = null;
    public g4l k = null;

    public static void q(c92 c92, uan uan) {
        uan uan2 = c92.f2687a;
        uan2.getClass();
        uan2.f10727a = uan.f10727a;
        uan2.b = uan.b;
        uan uan3 = c92.c;
        uan3.getClass();
        uan3.f10727a = uan.f10727a;
        uan3.b = uan.b;
        uan3.a(c92.b);
    }

    public final c92 a(String str, c92 c92) {
        if (c92 == null) {
            c92 c922 = this.i;
            c92 = this.g.d(c922.f2687a, c922.t, c922.u, c922.o, c922.p, str);
        } else {
            c92 c923 = this.i;
            c92.c(c923.o, c923.p);
        }
        c92.a(this.i.e);
        c92.m = false;
        return c92;
    }

    public final boolean b(j4l j4l) {
        if (this.b) {
            return false;
        }
        g4l c = c(j4l, this.i);
        this.k = c;
        if (c == null) {
            return false;
        }
        this.b = true;
        return true;
    }

    public final g4l c(j4l j4l, c92 c92) {
        if (j4l == null || c92 == null) {
            return null;
        }
        j4l.c.c(c92.c);
        y5o y5o = this.g.g;
        g4l g4l = new g4l(y5o.e, j4l);
        g4l.f4418a = null;
        g4l g4l2 = y5o.b;
        g4l.b = g4l2;
        if (g4l2 != null) {
            g4l2.f4418a = g4l;
        }
        y5o.b = g4l;
        y5o.d++;
        x5m x5m = g4l.c;
        x5m.b = g4l;
        c92 c922 = g4l.l;
        x5m.f11986a = c922;
        x5m.c = null;
        c92 c923 = g4l.k;
        x5m x5m2 = c923.l;
        x5m.d = x5m2;
        if (x5m2 != null) {
            x5m2.c = x5m;
        }
        c923.l = x5m;
        x5m x5m3 = g4l.d;
        x5m3.b = g4l;
        x5m3.f11986a = c923;
        x5m3.c = null;
        x5m x5m4 = c922.l;
        x5m3.d = x5m4;
        if (x5m4 != null) {
            x5m4.c = x5m3;
        }
        c922.l = x5m3;
        return g4l;
    }

    public final void d() {
        j4l j4l = new j4l();
        this.j = j4l;
        j4l.d = 4.0f;
        j4l.e = 0.2f;
    }

    public final void e(c92 c92) {
        a3h a3h = this.g;
        if (c92 == null) {
            a3h.getClass();
            return;
        }
        y5o y5o = a3h.g;
        if (y5o.c > 0) {
            x5m x5m = c92.l;
            while (x5m != null) {
                x5m x5m2 = (x5m) x5m.d;
                g4l g4l = (g4l) x5m.b;
                if (g4l != null) {
                    y5o.a(g4l);
                }
                c92.l = x5m2;
                x5m = x5m2;
            }
            c92.l = null;
            c92 c922 = c92.j;
            if (c922 != null) {
                c922.k = c92.k;
            }
            c92 c923 = c92.k;
            if (c923 != null) {
                c923.j = c922;
            }
            if (c92 == y5o.f12420a) {
                y5o.f12420a = c923;
            }
            y5o.c--;
        }
    }

    public final boolean f() {
        if (!this.b) {
            return false;
        }
        this.g.g.a(this.k);
        this.k = null;
        this.b = false;
        return true;
    }

    public void g() {
        z2n z2n = this.h;
        c92 c92 = this.i;
        uan uan = c92.f2687a;
        float f = uan.f10727a;
        uan uan2 = c92.d;
        float f2 = f - uan2.f10727a;
        float f3 = an4.c;
        cpm cpm = z2n.h;
        cpm.f2947a = f2 * f3;
        cpm.b = (uan.b - uan2.b) * f3;
    }

    public final Float h() {
        cpm cpm;
        i38 i38 = this.e;
        if (i38 != null) {
            return Float.valueOf(i38.a(this.h));
        }
        z2n z2n = this.h;
        cpm cpm2 = null;
        if (z2n != null) {
            cpm = z2n.h;
        } else {
            cpm = null;
        }
        if (cpm == null) {
            return null;
        }
        if (z2n != null) {
            cpm2 = z2n.h;
        }
        return Float.valueOf(cpm2.f2947a);
    }

    public abstract int i();

    /* JADX WARNING: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean j() {
        /*
            r5 = this;
            com.oplus.aiunit.vision.c92 r0 = r5.i
            com.oplus.aiunit.vision.uan r0 = r0.e
            float r1 = r0.f10727a
            float r1 = com.oplus.aiunit.vision.e7j.a(r1)
            float r2 = com.oplus.aiunit.vision.an4.b
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r2 = 0
            r3 = 1
            if (r1 >= 0) goto L_0x0014
            r1 = r3
            goto L_0x0015
        L_0x0014:
            r1 = r2
        L_0x0015:
            if (r1 == 0) goto L_0x002a
            float r0 = r0.b
            float r0 = com.oplus.aiunit.vision.e7j.a(r0)
            float r1 = com.oplus.aiunit.vision.an4.b
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L_0x0025
            r0 = r3
            goto L_0x0026
        L_0x0025:
            r0 = r2
        L_0x0026:
            if (r0 == 0) goto L_0x002a
            r0 = r3
            goto L_0x002b
        L_0x002a:
            r0 = r2
        L_0x002b:
            if (r0 == 0) goto L_0x005b
            com.oplus.aiunit.vision.c92 r0 = r5.i
            com.oplus.aiunit.vision.uan r0 = r0.f2687a
            com.oplus.aiunit.vision.g4l r1 = r5.k
            if (r1 == 0) goto L_0x0057
            com.oplus.aiunit.vision.uan r1 = r1.o
            float r1 = r1.f10727a
            float r4 = r0.f10727a
            float r1 = r1 - r4
            float r1 = com.oplus.aiunit.vision.e7j.a(r1)
            com.oplus.aiunit.vision.g4l r5 = r5.k
            com.oplus.aiunit.vision.uan r5 = r5.o
            float r5 = r5.b
            float r0 = r0.b
            float r5 = r5 - r0
            float r5 = com.oplus.aiunit.vision.e7j.a(r5)
            float r5 = r5 + r1
            float r0 = com.oplus.aiunit.vision.an4.b
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 >= 0) goto L_0x0055
            goto L_0x0057
        L_0x0055:
            r5 = r2
            goto L_0x0058
        L_0x0057:
            r5 = r3
        L_0x0058:
            if (r5 == 0) goto L_0x005b
            r2 = r3
        L_0x005b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jn1.j():boolean");
    }

    public void k(c92 c92) {
        j4l j4l = this.j;
        if (j4l != null) {
            j4l.f5748a = c92;
            c92.m = true;
        }
    }

    public void l() {
        z2n z2n = this.h;
        uan uan = z2n.d;
        uan uan2 = z2n.e;
        float f = uan2.f10727a;
        float f2 = an4.c;
        c92 c92 = this.i;
        uan uan3 = c92.d;
        float f3 = this.f5960a;
        uan.f10727a = ((f / f2) + uan3.f10727a) / f3;
        uan.b = ((uan2.b / f2) + uan3.b) / f3;
        q(c92, uan);
    }

    public void m() {
        j4l j4l = this.j;
        if (j4l != null) {
            j4l.b = this.i;
        }
    }

    public void n() {
        p();
    }

    public void o() {
        yx0 yx0;
        Object obj;
        Object obj2;
        c92 c92;
        c92 c922;
        if (!this.c) {
            r();
            HashMap<String, i38> hashMap = this.f;
            if (hashMap == null) {
                z2n z2n = this.h;
                cpm cpm = z2n.h;
                float f = cpm.f2947a;
                float f2 = cpm.b;
                uan uan = z2n.e;
                uan.f10727a = f;
                uan.b = f2;
            } else {
                for (i38 i38 : hashMap.values()) {
                    if (i38 != null) {
                        i38.d(this.h);
                    }
                }
            }
            l();
            g();
            this.g.getClass();
            a3h.e(this);
            a3h a3h = this.g;
            ArraySet<jn1> arraySet = a3h.f1773a;
            if (!arraySet.contains(this) || !a3h.c) {
                int i = 0;
                while (i < arraySet.size()) {
                    jn1 valueAt = arraySet.valueAt(i);
                    if (!(valueAt == null || (obj = valueAt.l) == null || (obj2 = this.l) == null || obj != obj2 || (c92 = valueAt.i) == null || (c922 = this.i) == null || c92 != c922 || !valueAt.p())) {
                        i--;
                    }
                    i++;
                }
                arraySet.add(this);
                if (!a3h.c) {
                    gb3 gb3 = a3h.f;
                    if (!gb3.c && gb3.d != null) {
                        gb3.f4501a.postFrameCallback(gb3.b);
                        gb3.c = true;
                    }
                    a3h.c = true;
                }
                HashMap<jn1, yx0> hashMap2 = a3h.d;
                if (!(hashMap2 == null || (yx0 = hashMap2.get(this)) == null)) {
                    yx0.onAnimationStart(this);
                }
            }
            this.c = true;
        }
    }

    public boolean p() {
        yx0 yx0;
        if (!this.c) {
            return false;
        }
        if (i() != 0) {
            this.h.g.d();
        }
        a3h a3h = this.g;
        a3h.f1773a.remove(this);
        HashMap<jn1, yx0> hashMap = a3h.d;
        if (!(hashMap == null || (yx0 = hashMap.get(this)) == null)) {
            yx0.onAnimationEnd(this);
        }
        this.c = false;
        return true;
    }

    public void r() {
        if (this.d) {
            this.d = false;
            uan uan = this.i.e;
            uan uan2 = this.h.g;
            float f = uan2.f10727a;
            float f2 = an4.c;
            uan.f10727a = f / f2;
            uan.b = uan2.b / f2;
        }
    }

    public final void s() {
        z2n z2n;
        int i;
        String str;
        c92 d;
        Object obj;
        a3h a3h = this.g;
        if (a3h != null && this.i == null) {
            Object obj2 = this.l;
            Iterator<jn1> it = a3h.b.iterator();
            while (true) {
                if (it.hasNext()) {
                    z2n = it.next().h;
                    if (z2n != null && (obj = z2n.c) != null && obj2 != null && obj == obj2) {
                        break;
                    }
                } else if (obj2 instanceof View) {
                    View view = (View) obj2;
                    z2n = new z2n(obj2);
                    z2n.f12823a = (float) view.getMeasuredWidth();
                    z2n.b = (float) view.getMeasuredHeight();
                    float x = view.getX();
                    float y = view.getY();
                    uan uan = z2n.e;
                    uan.f10727a = x;
                    uan.b = y;
                    float scaleX = view.getScaleX();
                    float scaleY = view.getScaleY();
                    uan uan2 = z2n.f;
                    uan2.f10727a = scaleX;
                    uan2.b = scaleY;
                } else if (obj2 instanceof z2n) {
                    z2n = (z2n) obj2;
                } else {
                    z2n = new z2n();
                    z2n.f12823a = 0.0f;
                    z2n.b = 0.0f;
                }
            }
            this.h = z2n;
            a3h a3h2 = this.g;
            if (this.e != null) {
                i = 0;
            } else {
                i = 1;
            }
            Iterator<jn1> it2 = a3h2.b.iterator();
            while (true) {
                if (it2.hasNext()) {
                    jn1 next = it2.next();
                    z2n z2n2 = next.h;
                    if (z2n2 != null && z2n2 == z2n && (d = next.i) != null && d.u == i) {
                        break;
                    }
                } else {
                    uan uan3 = a3h2.g.e;
                    uan uan4 = z2n.e;
                    float f = uan4.f10727a;
                    float f2 = an4.c;
                    uan3.f10727a = f / f2;
                    uan3.b = uan4.b / f2;
                    float f3 = z2n.f12823a / f2;
                    float f4 = z2n.b / f2;
                    if (i == 1) {
                        str = "position";
                    } else if (i == 2) {
                        str = "scale";
                    } else if (i == 3) {
                        str = "rotation";
                    } else if (i != 4) {
                        str = "custom";
                    } else {
                        str = "alpha";
                    }
                    d = a3h2.d(uan3, 1, i, f3, f4, str);
                    d.e.d();
                    d.m = true;
                }
            }
            this.i = d;
            m();
        }
    }

    public final void t(i38... i38Arr) {
        for (i38 i38 : i38Arr) {
            if (this.f == null) {
                this.f = new HashMap<>(1);
            }
            if (this.e == null) {
                this.e = i38;
                s();
            }
            this.f.put(i38.f5332a, i38);
            float f = this.f5960a;
            float f2 = i38.b;
            if (f >= f2) {
                f = f2;
            }
            this.f5960a = f;
        }
    }

    public final String toString() {
        return "Behavior{type=" + i() + ", mValueThreshold=" + this.f5960a + ", mTarget=" + this.l + ", mPropertyBody=" + this.i + "}@" + hashCode();
    }
}
