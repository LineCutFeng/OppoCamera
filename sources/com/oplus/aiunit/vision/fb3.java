package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.view.Choreographer;
import androidx.collection.ArraySet;
import com.oplus.aiunit.vision.gb3;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class fb3 implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ gb3 f4062a;

    public /* synthetic */ fb3(gb3 gb3) {
        this.f4062a = gb3;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z;
        qy0 qy0;
        uan uan;
        jn1 jn1;
        gb3 gb3 = this.f4062a;
        gb3.c = false;
        gb3.a aVar = gb3.d;
        if (aVar != null) {
            a3h a3h = (a3h) aVar;
            y5o y5o = a3h.g;
            float f = an4.f1998a;
            for (c92 c92 = y5o.f12420a; c92 != null; c92 = c92.k) {
                c92.w = false;
            }
            for (g4l g4l = y5o.b; g4l != null; g4l = g4l.b) {
                g4l.e = false;
            }
            c92 c922 = y5o.f12420a;
            while (true) {
                boolean z2 = true;
                if (c922 == null) {
                    break;
                }
                if (!c922.w && c922.m && c922.t != 0) {
                    RectF rectF = c922.i;
                    float f2 = 6.2831855f;
                    float f3 = 1.0f;
                    uan uan2 = c922.f2687a;
                    uan uan3 = c922.f;
                    if (rectF != null && !rectF.isEmpty() && (jn1 = c922.g) != null && jn1.i() == 0) {
                        RectF rectF2 = c922.i;
                        float f4 = rectF2.left;
                        float f5 = rectF2.right;
                        float f6 = rectF2.top;
                        float f7 = rectF2.bottom;
                        float f8 = uan2.f10727a;
                        if (f8 < f4) {
                            uan3.f10727a = f4 - f8;
                        } else if (f8 > f5) {
                            uan3.f10727a = f5 - f8;
                        }
                        float f9 = uan2.b;
                        if (f9 < f6) {
                            uan3.b = f6 - f9;
                        } else if (f9 > f7) {
                            uan3.b = f7 - f9;
                        }
                        float f10 = c922.n * 6.2831855f;
                        uan3.b(f10 * f10 * c922.q * 1.0f);
                    }
                    uan3.b(c922.r);
                    uan3.b(f);
                    uan uan4 = c922.e;
                    uan4.a(uan3);
                    uan4.b(1.0f / ((c922.s * f) + 1.0f));
                    x5m x5m = c922.l;
                    while (true) {
                        uan = c922.c;
                        if (x5m == null) {
                            break;
                        }
                        g4l g4l2 = (g4l) x5m.b;
                        if (!g4l2.e) {
                            g4l2.e = z2;
                            c92 c923 = (c92) x5m.f11986a;
                            if (!c923.w && c923.m) {
                                float f11 = c922.r;
                                g4l2.j = f11;
                                float f12 = g4l2.f * f2;
                                float f13 = c922.q;
                                float f14 = 2.0f * f13 * g4l2.g * f12;
                                float f15 = f12 * f12 * f13 * f;
                                float f16 = f14 + f15;
                                if (f16 > 1.1920929E-7f) {
                                    g4l2.i = f16 * f;
                                }
                                float f17 = g4l2.i;
                                if (f17 != 0.0f) {
                                    g4l2.i = f3 / f17;
                                }
                                float f18 = g4l2.i;
                                g4l2.h = f15 * f18;
                                xbc xbc = g4l2.r;
                                uan uan5 = xbc.f12042a;
                                float f19 = f11 + f18;
                                uan5.f10727a = f19;
                                uan uan6 = xbc.b;
                                uan6.b = f19;
                                float f20 = uan6.f10727a;
                                float f21 = uan5.b;
                                float f22 = (f19 * f19) - (f20 * f21);
                                if (f22 != 0.0f) {
                                    f22 = f3 / f22;
                                }
                                float f23 = f19 * f22;
                                uan5.f10727a = f23;
                                float f24 = -f22;
                                uan6.f10727a = f20 * f24;
                                uan5.b = f24 * f21;
                                uan6.b = f23;
                                uan uan7 = g4l2.n;
                                uan7.c(uan);
                                float f25 = uan7.f10727a;
                                uan uan8 = g4l2.m;
                                float f26 = f25 - uan8.f10727a;
                                uan7.f10727a = f26;
                                float f27 = uan7.b - uan8.b;
                                uan7.b = f27;
                                uan uan9 = g4l2.o;
                                uan7.f10727a = f26 - uan9.f10727a;
                                uan7.b = f27 - uan9.b;
                                uan7.b(g4l2.h);
                                float f28 = uan4.f10727a;
                                float f29 = g4l2.j;
                                uan uan10 = g4l2.p;
                                uan4.f10727a = (uan10.f10727a * f29) + f28;
                                uan4.b = (f29 * uan10.b) + uan4.b;
                                for (int i = 0; i < 4; i++) {
                                    g4l g4l3 = (g4l) x5m.b;
                                    uan uan11 = g4l3.q;
                                    uan uan12 = g4l3.p;
                                    uan11.c(uan12);
                                    uan11.b(g4l3.i);
                                    uan11.a(g4l3.n);
                                    uan11.a(uan4);
                                    float f30 = -uan11.f10727a;
                                    uan11.f10727a = f30;
                                    float f31 = -uan11.b;
                                    uan11.b = f31;
                                    xbc xbc2 = g4l3.r;
                                    uan uan13 = xbc2.f12042a;
                                    float f32 = uan13.f10727a * f30;
                                    uan uan14 = xbc2.b;
                                    float f33 = (uan14.f10727a * f31) + f32;
                                    uan11.f10727a = f33;
                                    uan11.b = (uan14.b * f31) + (uan13.b * f33);
                                    uan12.a(uan11);
                                    uan11.b(g4l3.j);
                                    uan4.a(uan11);
                                }
                            }
                        }
                        x5m = (x5m) x5m.d;
                        z2 = true;
                        f2 = 6.2831855f;
                        f3 = 1.0f;
                    }
                    float f34 = (uan4.f10727a * f) + uan.f10727a;
                    uan.f10727a = f34;
                    float f35 = (uan4.b * f) + uan.b;
                    uan.b = f35;
                    uan uan15 = c922.b;
                    uan2.f10727a = f34 - uan15.f10727a;
                    uan2.b = f35 - uan15.b;
                    c922.w = true;
                    uan3.d();
                }
                c922 = c922.k;
            }
            ArraySet<jn1> arraySet = a3h.f1773a;
            Iterator<jn1> it = arraySet.iterator();
            while (it.hasNext()) {
                jn1 next = it.next();
                if (next != null) {
                    next.g();
                    a3h.e(next);
                    HashMap<jn1, qy0> hashMap = a3h.e;
                    if (!(hashMap == null || (qy0 = hashMap.get(next)) == null)) {
                        qy0.onAnimationUpdate(next);
                    }
                    if (next.j()) {
                        next.p();
                    }
                }
            }
            if (!arraySet.isEmpty()) {
                gb3 gb32 = a3h.f;
                if (!(gb32.c || gb32.d == null)) {
                    gb32.f4501a.postFrameCallback(gb32.b);
                    gb32.c = true;
                }
            } else if (a3h.c) {
                gb3 gb33 = a3h.f;
                if (gb33.c) {
                    gb33.f4501a.removeFrameCallback(gb33.b);
                    z = false;
                    gb33.c = false;
                } else {
                    z = false;
                }
                a3h.c = z;
            }
        }
    }
}
