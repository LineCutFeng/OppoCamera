package com.baidu.platform.comapi.map.c0;

import android.view.MotionEvent;

/* compiled from: Base.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final C0047a f1117a = new C0047a(new b(0.0d, 0.0d), new b(1.0d, 0.0d));
    public static final C0047a b = new C0047a(new b(0.0d, 0.0d), new b(0.0d, 1.0d));
    public static final C0047a c = new C0047a(new b(0.0d, 1.0d), new b(0.0d, 0.0d));

    /* compiled from: Base.java */
    /* renamed from: com.baidu.platform.comapi.map.c0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0047a {

        /* renamed from: a  reason: collision with root package name */
        public b f1118a;
        public b b;

        public C0047a(b bVar, b bVar2) {
            this.f1118a = bVar;
            this.b = bVar2;
        }

        public b a() {
            b bVar = this.f1118a;
            double d = bVar.f1119a;
            b bVar2 = this.b;
            return new b((d + bVar2.f1119a) / 2.0d, (bVar.b + bVar2.b) / 2.0d);
        }

        public double b() {
            b bVar = this.f1118a;
            double d = bVar.f1119a;
            b bVar2 = this.b;
            double d2 = d - bVar2.f1119a;
            double d3 = bVar.b - bVar2.b;
            return Math.sqrt((d3 * d3) + (d2 * d2));
        }

        public d c() {
            b bVar = this.b;
            double d = bVar.f1119a;
            b bVar2 = this.f1118a;
            return new d(d - bVar2.f1119a, bVar.b - bVar2.b);
        }

        public String toString() {
            return C0047a.class.getSimpleName() + "  a : " + this.f1118a.toString() + " b : " + this.b.toString();
        }

        public static C0047a a(MotionEvent motionEvent) {
            return new C0047a(new b((double) motionEvent.getX(0), (double) motionEvent.getY(0)), new b((double) motionEvent.getX(1), (double) motionEvent.getY(1)));
        }
    }

    /* compiled from: Base.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public double f1119a;
        public double b;

        public b(double d, double d2) {
            this.f1119a = d;
            this.b = d2;
        }

        public String toString() {
            return b.class.getSimpleName() + " x : " + this.f1119a + " y : " + this.b;
        }
    }

    /* compiled from: Base.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public final double f1120a;
        public final double b;
        public final d c;

        public c(C0047a aVar, C0047a aVar2) {
            this.c = new d(aVar.a(), aVar2.a());
            this.b = aVar2.b() / aVar.b();
            this.f1120a = d.a(aVar.c(), aVar2.c());
        }

        public String toString() {
            return c.class.getSimpleName() + " rotate : " + this.f1120a + " scale : " + (this.b * 100.0d) + " move : " + this.c.toString();
        }
    }

    /* compiled from: Base.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public double f1121a;
        public double b;

        public d(double d, double d2) {
            this.f1121a = d;
            this.b = d2;
        }

        public static double a(d dVar, d dVar2) {
            double atan2 = Math.atan2(dVar.b, dVar.f1121a) - Math.atan2(dVar2.b, dVar2.f1121a);
            if (atan2 > 3.141592653589793d) {
                atan2 -= 6.283185307179586d;
            } else if (atan2 < -3.141592653589793d) {
                atan2 += 6.283185307179586d;
            }
            return (atan2 * 180.0d) / 3.141592653589793d;
        }

        public String toString() {
            return d.class.getSimpleName() + " x : " + this.f1121a + " y : " + this.b;
        }

        public d(b bVar, b bVar2) {
            this.f1121a = bVar2.f1119a - bVar.f1119a;
            this.b = bVar2.b - bVar.b;
        }
    }
}
