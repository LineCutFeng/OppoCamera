package com.baidu.mshield.x6.e;

import android.content.Context;
import com.baidu.mshield.x6.f.f;

/* compiled from: RpSD.java */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public static h f1025a = null;
    public static volatile boolean b = false;
    public static volatile boolean c = false;
    public static int d;
    public Context e;

    /* compiled from: RpSD.java */
    /* loaded from: classes.dex */
    public class a extends com.baidu.mshield.x6.f.m.a {
        public final /* synthetic */ int b;

        public a(int i) {
            this.b = i;
        }

        @Override // com.baidu.mshield.x6.f.m.a
        public void a() {
            new c(h.this.e, this.b).b();
        }
    }

    /* compiled from: RpSD.java */
    /* loaded from: classes.dex */
    public class b extends com.baidu.mshield.x6.f.m.a {
        public b() {
        }

        @Override // com.baidu.mshield.x6.f.m.a
        public void a() {
            new d(h.this.e).a();
        }
    }

    /* compiled from: RpSD.java */
    /* loaded from: classes.dex */
    public class c extends com.baidu.mshield.x6.f.m.a {
        public final /* synthetic */ int b;

        public c(int i) {
            this.b = i;
        }

        @Override // com.baidu.mshield.x6.f.m.a
        public void a() {
            new e(h.this.e, this.b).a();
        }
    }

    /* compiled from: RpSD.java */
    /* loaded from: classes.dex */
    public class d extends com.baidu.mshield.x6.f.m.a {
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;

        public d(int i, int i2) {
            this.b = i;
            this.c = i2;
        }

        @Override // com.baidu.mshield.x6.f.m.a
        public void a() {
            new e(h.this.e, this.b, this.c).a();
        }
    }

    /* compiled from: RpSD.java */
    /* loaded from: classes.dex */
    public class e extends com.baidu.mshield.x6.f.m.a {
        public e() {
        }

        @Override // com.baidu.mshield.x6.f.m.a
        public void a() {
            new b(h.this.e).a();
        }
    }

    public h(Context context) {
        this.e = context;
    }

    public void b() {
        try {
            com.baidu.mshield.x6.f.m.c.b().a(new b());
        } catch (Throwable th) {
            f.b(th);
        }
    }

    public static synchronized h a(Context context) {
        h hVar;
        synchronized (h.class) {
            if (f1025a == null) {
                f1025a = new h(context);
            }
            hVar = f1025a;
        }
        return hVar;
    }

    public void a(int i, boolean z) {
        try {
            if (!c) {
                c = true;
                com.baidu.mshield.x6.b.b bVar = new com.baidu.mshield.x6.b.b(this.e);
                if (z || !f.c().equals(bVar.c())) {
                    com.baidu.mshield.x6.f.m.c.b().a(new a(i));
                } else {
                    c = false;
                }
            }
        } catch (Throwable th) {
            c = false;
            f.b(th);
        }
    }

    public void a(int i) {
        try {
            com.baidu.mshield.x6.f.m.c.b().a(new c(i));
            a(5, false);
        } catch (Throwable th) {
            f.b(th);
        }
    }

    public void a(int i, int i2) {
        try {
            com.baidu.mshield.x6.f.m.c.b().a(new d(i, i2));
            a(5, false);
        } catch (Throwable th) {
            f.b(th);
        }
    }

    public void a() {
        try {
            com.baidu.mshield.x6.f.m.c.b().a(new e());
        } catch (Throwable th) {
            f.b(th);
        }
    }
}
