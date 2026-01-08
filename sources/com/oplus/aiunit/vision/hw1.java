package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.f4l;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: BaseSpringSystem.java */
/* loaded from: classes5.dex */
public class hw1 {
    public final cn1 c;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f5245a = new HashMap();
    public final CopyOnWriteArraySet b = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet<v4l> d = new CopyOnWriteArraySet<>();
    public boolean e = true;

    public hw1(hv0 hv0) {
        this.c = hv0;
        hv0.b = this;
    }

    public final void a(String str) {
        f4l f4l = (f4l) this.f5245a.get(str);
        if (f4l != null) {
            this.b.add(f4l);
            if (this.e) {
                this.e = false;
                this.c.d();
                return;
            }
            return;
        }
        throw new IllegalArgumentException(if3.a("springId ", str, " does not reference a registered spring"));
    }

    public final f4l b() {
        f4l f4l = new f4l((u4l) this);
        d(f4l);
        return f4l;
    }

    public final void c(double d) {
        hw1 hw1;
        Iterator it;
        CopyOnWriteArraySet<v4l> copyOnWriteArraySet;
        CopyOnWriteArraySet copyOnWriteArraySet2;
        double d2;
        f4l.a aVar;
        boolean z;
        boolean z2;
        boolean z3;
        CopyOnWriteArraySet<v4l> copyOnWriteArraySet3 = this.d;
        Iterator<v4l> it2 = copyOnWriteArraySet3.iterator();
        while (it2.hasNext()) {
            it2.next().b();
        }
        CopyOnWriteArraySet copyOnWriteArraySet4 = this.b;
        Iterator it3 = copyOnWriteArraySet4.iterator();
        while (it3.hasNext()) {
            f4l f4l = (f4l) it3.next();
            if (f4l.g()) {
                double d3 = d / 1000.0d;
                boolean b = f4l.b();
                if (!b || !f4l.g) {
                    if (d3 > 0.064d) {
                        d3 = 0.064d;
                    }
                    f4l.k += d3;
                    h4l h4l = f4l.f3990a;
                    double d4 = h4l.b;
                    double d5 = h4l.f4917a;
                    f4l.a aVar2 = f4l.c;
                    double d6 = aVar2.f3991a;
                    double d7 = aVar2.b;
                    f4l.a aVar3 = f4l.e;
                    double d8 = aVar3.f3991a;
                    copyOnWriteArraySet = copyOnWriteArraySet3;
                    double d9 = d6;
                    it = it3;
                    double d10 = aVar3.b;
                    double d11 = d7;
                    double d12 = d8;
                    while (true) {
                        d2 = f4l.k;
                        int i = (d2 > 0.001d ? 1 : (d2 == 0.001d ? 0 : -1));
                        aVar = f4l.d;
                        if (i < 0) {
                            break;
                        }
                        double d13 = d2 - 0.001d;
                        f4l.k = d13;
                        if (d13 < 0.001d) {
                            aVar.f3991a = d9;
                            aVar.b = d11;
                        }
                        double d14 = f4l.f;
                        double d15 = ((d14 - d12) * d4) - (d5 * d11);
                        double d16 = (d15 * 0.001d * 0.5d) + d11;
                        double d17 = ((d14 - (((d11 * 0.001d) * 0.5d) + d9)) * d4) - (d5 * d16);
                        double d18 = (d17 * 0.001d * 0.5d) + d11;
                        double d19 = ((d14 - (((d16 * 0.001d) * 0.5d) + d9)) * d4) - (d5 * d18);
                        double d20 = (d18 * 0.001d) + d9;
                        double d21 = (d19 * 0.001d) + d11;
                        d9 = ((((d16 + d18) * 2.0d) + d11 + d21) * 0.16666666666666666d * 0.001d) + d9;
                        d11 = ((((d17 + d19) * 2.0d) + d15 + (((d14 - d20) * d4) - (d5 * d21))) * 0.16666666666666666d * 0.001d) + d11;
                        b = b;
                        d12 = d20;
                        d10 = d21;
                    }
                    aVar3.f3991a = d12;
                    aVar3.b = d10;
                    aVar2.f3991a = d9;
                    aVar2.b = d11;
                    if (d2 > 0.0d) {
                        double d22 = d2 / 0.001d;
                        double d23 = 1.0d - d22;
                        aVar2.f3991a = (aVar.f3991a * d23) + (d9 * d22);
                        aVar2.b = (aVar.b * d23) + (d11 * d22);
                    }
                    if (!f4l.b()) {
                        z = b;
                    } else {
                        if (d4 > 0.0d) {
                            aVar2.f3991a = f4l.f;
                        } else {
                            f4l.f = aVar2.f3991a;
                        }
                        if (0.0d != aVar2.b) {
                            aVar2.b = 0.0d;
                            f4l.l.a(f4l.b);
                        }
                        z = true;
                    }
                    if (f4l.g) {
                        f4l.g = false;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z) {
                        f4l.g = true;
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    Iterator<t4l> it4 = f4l.j.iterator();
                    while (it4.hasNext()) {
                        t4l next = it4.next();
                        if (z2) {
                            next.onSpringActivate(f4l);
                        }
                        next.onSpringUpdate(f4l);
                        if (z3) {
                            next.onSpringAtRest(f4l);
                        }
                    }
                    copyOnWriteArraySet2 = copyOnWriteArraySet4;
                } else {
                    copyOnWriteArraySet = copyOnWriteArraySet3;
                    copyOnWriteArraySet2 = copyOnWriteArraySet4;
                    it = it3;
                }
            } else {
                copyOnWriteArraySet = copyOnWriteArraySet3;
                copyOnWriteArraySet2 = copyOnWriteArraySet4;
                it = it3;
                copyOnWriteArraySet2.remove(f4l);
            }
            copyOnWriteArraySet4 = copyOnWriteArraySet2;
            copyOnWriteArraySet3 = copyOnWriteArraySet;
            it3 = it;
        }
        if (copyOnWriteArraySet4.isEmpty()) {
            hw1 = this;
            hw1.e = true;
        } else {
            hw1 = this;
        }
        Iterator<v4l> it5 = copyOnWriteArraySet3.iterator();
        while (it5.hasNext()) {
            it5.next().a();
        }
        if (hw1.e) {
            hw1.c.e();
        }
    }

    public final void d(f4l f4l) {
        if (f4l != null) {
            HashMap hashMap = this.f5245a;
            String str = f4l.b;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, f4l);
                return;
            }
            throw new IllegalArgumentException("spring is already registered");
        }
        throw new IllegalArgumentException("spring is required");
    }
}
