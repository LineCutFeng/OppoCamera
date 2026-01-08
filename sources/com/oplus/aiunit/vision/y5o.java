package com.oplus.aiunit.vision;

/* compiled from: World.java */
/* loaded from: classes11.dex */
public final class y5o {
    public final uan e = new uan(0.0f, 0.0f);

    /* renamed from: a  reason: collision with root package name */
    public c92 f12420a = null;
    public g4l b = null;
    public int c = 0;
    public int d = 0;

    public final void a(g4l g4l) {
        int i = this.d;
        if (i > 0) {
            g4l g4l2 = g4l.f4418a;
            if (g4l2 != null) {
                g4l2.b = g4l.b;
            }
            g4l g4l3 = g4l.b;
            if (g4l3 != null) {
                g4l3.f4418a = g4l2;
            }
            if (g4l == this.b) {
                this.b = g4l3;
            }
            x5m x5m = g4l.c;
            Object obj = x5m.c;
            if (((x5m) obj) != null) {
                ((x5m) obj).d = (x5m) x5m.d;
            }
            Object obj2 = x5m.d;
            if (((x5m) obj2) != null) {
                ((x5m) obj2).c = (x5m) obj;
            }
            c92 c92 = g4l.k;
            if (x5m == c92.l) {
                c92.l = (x5m) obj2;
            }
            x5m.c = null;
            x5m.d = null;
            x5m x5m2 = g4l.d;
            Object obj3 = x5m2.c;
            if (((x5m) obj3) != null) {
                ((x5m) obj3).d = (x5m) x5m2.d;
            }
            Object obj4 = x5m2.d;
            if (((x5m) obj4) != null) {
                ((x5m) obj4).c = (x5m) obj3;
            }
            c92 c922 = g4l.l;
            if (x5m2 == c922.l) {
                c922.l = (x5m) obj4;
            }
            x5m2.c = null;
            x5m2.d = null;
            this.d = i - 1;
        }
    }
}
