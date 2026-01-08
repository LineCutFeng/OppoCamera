package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.oplus.aiunit.vision.jp7;
import com.oplus.aiunit.vision.q87;
import com.oplus.aiunit.vision.r85;
import com.oplus.aiunit.vision.v7l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: EngineJob.java */
/* loaded from: classes5.dex */
public final class k87<R> implements r85.b<R>, jp7.d {
    public static final c z = new c();

    /* renamed from: a  reason: collision with root package name */
    public final e f6211a;
    public final v7l.a b;
    public final q87.a c;
    public final Pools.Pool<k87<?>> d;
    public final c e;
    public final l87 f;
    public final w69 g;
    public final w69 h;
    public final w69 i;
    public final w69 j;
    public final AtomicInteger k;
    public heb l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public zwi<?> q;
    public DataSource r;
    public boolean s;
    public GlideException t;
    public boolean u;
    public q87<?> v;
    public r85<R> w;
    public volatile boolean x;
    public boolean y;

    /* compiled from: EngineJob.java */
    /* loaded from: classes5.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final exi f6212a;

        public a(exi exi) {
            this.f6212a = exi;
        }

        @Override // java.lang.Runnable
        public final void run() {
            isk isk = (isk) this.f6212a;
            isk.b.a();
            synchronized (isk.c) {
                synchronized (k87.this) {
                    e eVar = k87.this.f6211a;
                    exi exi = this.f6212a;
                    eVar.getClass();
                    if (eVar.f6215a.contains(new d(exi, nd7.b))) {
                        k87 k87 = k87.this;
                        exi exi2 = this.f6212a;
                        k87.getClass();
                        ((isk) exi2).k(k87.t, 5);
                    }
                    k87.this.d();
                }
            }
        }
    }

    /* compiled from: EngineJob.java */
    /* loaded from: classes5.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final exi f6213a;

        public b(exi exi) {
            this.f6213a = exi;
        }

        @Override // java.lang.Runnable
        public final void run() {
            isk isk = (isk) this.f6213a;
            isk.b.a();
            synchronized (isk.c) {
                synchronized (k87.this) {
                    e eVar = k87.this.f6211a;
                    exi exi = this.f6213a;
                    eVar.getClass();
                    if (eVar.f6215a.contains(new d(exi, nd7.b))) {
                        k87.this.v.b();
                        k87 k87 = k87.this;
                        exi exi2 = this.f6213a;
                        k87.getClass();
                        ((isk) exi2).l(k87.v, k87.r, k87.y);
                        k87.this.h(this.f6213a);
                    }
                    k87.this.d();
                }
            }
        }
    }

    /* compiled from: EngineJob.java */
    @VisibleForTesting
    /* loaded from: classes5.dex */
    public static class c {
    }

    /* compiled from: EngineJob.java */
    /* loaded from: classes5.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final exi f6214a;
        public final Executor b;

        public d(exi exi, Executor executor) {
            this.f6214a = exi;
            this.b = executor;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f6214a.equals(((d) obj).f6214a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f6214a.hashCode();
        }
    }

    /* compiled from: EngineJob.java */
    /* loaded from: classes5.dex */
    public static final class e implements Iterable<d> {

        /* renamed from: a  reason: collision with root package name */
        public final List<d> f6215a;

        public e(ArrayList arrayList) {
            this.f6215a = arrayList;
        }

        @Override // java.lang.Iterable
        @NonNull
        public final Iterator<d> iterator() {
            return this.f6215a.iterator();
        }
    }

    @VisibleForTesting
    public k87() {
        throw null;
    }

    public k87(w69 w69, w69 w692, w69 w693, w69 w694, l87 l87, q87.a aVar, jp7.c cVar) {
        c cVar2 = z;
        this.f6211a = new e(new ArrayList(2));
        this.b = new v7l.a();
        this.k = new AtomicInteger();
        this.g = w69;
        this.h = w692;
        this.i = w693;
        this.j = w694;
        this.f = l87;
        this.c = aVar;
        this.d = cVar;
        this.e = cVar2;
    }

    public final synchronized void a(exi exi, Executor executor) {
        this.b.a();
        e eVar = this.f6211a;
        eVar.getClass();
        eVar.f6215a.add(new d(exi, executor));
        boolean z2 = true;
        if (this.s) {
            e(1);
            executor.execute(new b(exi));
        } else if (this.u) {
            e(1);
            executor.execute(new a(exi));
        } else {
            if (this.x) {
                z2 = false;
            }
            im5.a("Cannot add callbacks to a cancelled EngineJob", z2);
        }
    }

    @Override // com.oplus.aiunit.vision.jp7.d
    @NonNull
    public final v7l.a b() {
        return this.b;
    }

    public final void c() {
        HashMap hashMap;
        if (!f()) {
            this.x = true;
            r85<R> r85 = this.w;
            r85.E = true;
            y35 y35 = r85.C;
            if (y35 != null) {
                y35.cancel();
            }
            l87 l87 = this.f;
            heb heb = this.l;
            h87 h87 = (h87) l87;
            synchronized (h87) {
                ncb ncb = h87.f4957a;
                ncb.getClass();
                if (this.p) {
                    hashMap = ncb.b;
                } else {
                    hashMap = ncb.f7536a;
                }
                if (equals(hashMap.get(heb))) {
                    hashMap.remove(heb);
                }
            }
        }
    }

    public final void d() {
        boolean z2;
        q87<?> q87;
        synchronized (this) {
            this.b.a();
            im5.a("Not yet complete!", f());
            int decrementAndGet = this.k.decrementAndGet();
            if (decrementAndGet >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            im5.a("Can't decrement below 0", z2);
            if (decrementAndGet == 0) {
                q87 = this.v;
                g();
            } else {
                q87 = null;
            }
        }
        if (q87 != null) {
            q87.c();
        }
    }

    public final synchronized void e(int i) {
        q87<?> q87;
        im5.a("Not yet complete!", f());
        if (this.k.getAndAdd(i) == 0 && (q87 = this.v) != null) {
            q87.b();
        }
    }

    public final boolean f() {
        if (this.u || this.s || this.x) {
            return true;
        }
        return false;
    }

    public final synchronized void g() {
        boolean a2;
        if (this.l != null) {
            this.f6211a.f6215a.clear();
            this.l = null;
            this.v = null;
            this.q = null;
            this.u = false;
            this.x = false;
            this.s = false;
            this.y = false;
            r85<R> r85 = this.w;
            r85.f fVar = r85.g;
            synchronized (fVar) {
                fVar.f9326a = true;
                a2 = fVar.a();
            }
            if (a2) {
                r85.q();
            }
            this.w = null;
            this.t = null;
            this.r = null;
            this.d.release(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    public final synchronized void h(exi exi) {
        boolean z2;
        this.b.a();
        e eVar = this.f6211a;
        eVar.f6215a.remove(new d(exi, nd7.b));
        if (this.f6211a.f6215a.isEmpty()) {
            c();
            if (!this.s && !this.u) {
                z2 = false;
                if (z2 && this.k.get() == 0) {
                    g();
                }
            }
            z2 = true;
            if (z2) {
                g();
            }
        }
    }
}
