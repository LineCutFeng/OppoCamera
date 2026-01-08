package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: Spring.java */
/* loaded from: classes5.dex */
public class f4l {
    public static int m;

    /* renamed from: a  reason: collision with root package name */
    public h4l f3990a;
    public final String b;
    public double f;
    public final hw1 l;
    public final a c = new a();
    public final a d = new a();
    public final a e = new a();
    public boolean g = true;
    public double h = 0.005d;
    public double i = 0.005d;
    public final CopyOnWriteArraySet<t4l> j = new CopyOnWriteArraySet<>();
    public double k = 0.0d;

    /* compiled from: Spring.java */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public double f3991a;
        public double b;
    }

    public f4l(u4l u4l) {
        if (u4l != null) {
            this.l = u4l;
            StringBuilder sb = new StringBuilder("spring:");
            int i = m;
            m = i + 1;
            sb.append(i);
            this.b = sb.toString();
            f(h4l.c);
            return;
        }
        throw new IllegalArgumentException("Spring cannot be created outside of a BaseSpringSystem");
    }

    public final void a(t4l t4l) {
        if (t4l != null) {
            this.j.add(t4l);
            return;
        }
        throw new IllegalArgumentException("newListener is required");
    }

    public final boolean b() {
        a aVar = this.c;
        if (Math.abs(aVar.b) > this.h || (Math.abs(this.f - aVar.f3991a) > this.i && this.f3990a.b != 0.0d)) {
            return false;
        }
        return true;
    }

    public final void c() {
        a aVar = this.c;
        double d = aVar.f3991a;
        this.f = d;
        this.e.f3991a = d;
        aVar.b = 0.0d;
    }

    public final void d(double d, boolean z) {
        this.c.f3991a = d;
        this.l.a(this.b);
        Iterator<t4l> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().onSpringUpdate(this);
        }
        if (z) {
            c();
        }
    }

    public final void e(double d) {
        if (this.f != d || !b()) {
            double d2 = this.c.f3991a;
            this.f = d;
            this.l.a(this.b);
            Iterator<t4l> it = this.j.iterator();
            while (it.hasNext()) {
                it.next().onSpringEndStateChange(this);
            }
        }
    }

    public final void f(h4l h4l) {
        if (h4l != null) {
            this.f3990a = h4l;
            return;
        }
        throw new IllegalArgumentException("springConfig is required");
    }

    public boolean g() {
        if (!b() || !this.g) {
            return true;
        }
        return false;
    }
}
