package com.oplus.aiunit.vision;

import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.collection.SimpleArrayMap;
import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import com.oplus.aiunit.vision.h87;
import com.oplus.aiunit.vision.jp7;
import com.oplus.aiunit.vision.k87;
import com.oplus.aiunit.vision.q87;
import com.oplus.aiunit.vision.v7l;
import com.oplus.aiunit.vision.y35;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: DecodeJob.java */
/* loaded from: classes5.dex */
public final class r85<R> implements y35.a, Runnable, Comparable<r85<?>>, jp7.d {
    public DataSource A;
    public x35<?> B;
    public volatile y35 C;
    public volatile boolean D;
    public volatile boolean E;
    public boolean F;
    public final e d;
    public final Pools.Pool<r85<?>> e;
    public com.bumptech.glide.c h;
    public heb i;
    public Priority j;
    public m87 k;
    public int l;
    public int m;
    public cl5 n;
    public uie o;
    public b<R> p;
    public int q;
    public h r;
    public g s;
    public long t;
    public boolean u;
    public Object v;
    public Thread w;
    public heb x;
    public heb y;
    public Object z;

    /* renamed from: a  reason: collision with root package name */
    public final q85<R> f9322a = new q85<>();
    public final ArrayList b = new ArrayList();
    public final v7l.a c = new v7l.a();
    public final d<?> f = new d<>();
    public final f g = new f();

    /* compiled from: DecodeJob.java */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9323a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[EncodeStrategy.values().length];
            c = iArr;
            try {
                iArr[EncodeStrategy.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[h.values().length];
            b = iArr2;
            try {
                iArr2[h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[g.values().length];
            f9323a = iArr3;
            try {
                iArr3[g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9323a[g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9323a[g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* compiled from: DecodeJob.java */
    /* loaded from: classes5.dex */
    public interface b<R> {
    }

    /* compiled from: DecodeJob.java */
    /* loaded from: classes5.dex */
    public final class c<Z> {

        /* renamed from: a  reason: collision with root package name */
        public final DataSource f9324a;

        public c(DataSource dataSource) {
            this.f9324a = dataSource;
        }
    }

    /* compiled from: DecodeJob.java */
    /* loaded from: classes5.dex */
    public static class d<Z> {

        /* renamed from: a  reason: collision with root package name */
        public heb f9325a;
        public oxi<Z> b;
        public kzb<Z> c;
    }

    /* compiled from: DecodeJob.java */
    /* loaded from: classes5.dex */
    public interface e {
    }

    /* compiled from: DecodeJob.java */
    /* loaded from: classes5.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public boolean f9326a;
        public boolean b;
        public boolean c;

        public final boolean a() {
            if ((this.c || this.b) && this.f9326a) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: DecodeJob.java */
    /* loaded from: classes5.dex */
    public enum g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* compiled from: DecodeJob.java */
    /* loaded from: classes5.dex */
    public enum h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    public r85(e eVar, jp7.c cVar) {
        this.d = eVar;
        this.e = cVar;
    }

    @Override // com.oplus.aiunit.vision.y35.a
    public final void a(heb heb, Exception exc, x35<?> x35, DataSource dataSource) {
        x35.b();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.setLoggingDetails(heb, dataSource, x35.a());
        this.b.add(glideException);
        if (Thread.currentThread() != this.w) {
            r(g.SWITCH_TO_SOURCE_SERVICE);
        } else {
            t();
        }
    }

    @Override // com.oplus.aiunit.vision.jp7.d
    @NonNull
    public final v7l.a b() {
        return this.c;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(@NonNull r85<?> r85) {
        r85<?> r852 = r85;
        int ordinal = this.j.ordinal() - r852.j.ordinal();
        if (ordinal == 0) {
            return this.q - r852.q;
        }
        return ordinal;
    }

    @Override // com.oplus.aiunit.vision.y35.a
    public final void d(heb heb, Object obj, x35<?> x35, DataSource dataSource, heb heb2) {
        this.x = heb;
        this.z = obj;
        this.B = x35;
        this.A = dataSource;
        this.y = heb2;
        boolean z = false;
        if (heb != this.f9322a.a().get(0)) {
            z = true;
        }
        this.F = z;
        if (Thread.currentThread() != this.w) {
            r(g.DECODE_DATA);
        } else {
            h();
        }
    }

    @Override // com.oplus.aiunit.vision.y35.a
    public final void e() {
        r(g.SWITCH_TO_SOURCE_SERVICE);
    }

    public final <Data> zwi<R> f(x35<?> x35, Data data, DataSource dataSource) {
        if (data == null) {
            return null;
        }
        try {
            int i = wzb.b;
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            zwi<R> g2 = g(data, dataSource);
            if (Log.isLoggable("DecodeJob", 2)) {
                l(elapsedRealtimeNanos, "Decoded result " + g2, null);
            }
            return g2;
        } finally {
            x35.b();
        }
    }

    public final <Data> zwi<R> g(Data data, DataSource dataSource) {
        boolean z;
        Class<?> cls = data.getClass();
        q85<R> q85 = this.f9322a;
        xsb<Data, ?, R> c2 = q85.c(cls);
        uie uie = this.o;
        if (dataSource == DataSource.RESOURCE_DISK_CACHE || q85.r) {
            z = true;
        } else {
            z = false;
        }
        sie<Boolean> sie = com.bumptech.glide.load.resource.bitmap.a.i;
        Boolean bool = (Boolean) uie.c(sie);
        if (bool == null || (bool.booleanValue() && !z)) {
            uie = new uie();
            CachedHashCodeArrayMap cachedHashCodeArrayMap = this.o.b;
            CachedHashCodeArrayMap cachedHashCodeArrayMap2 = uie.b;
            cachedHashCodeArrayMap2.putAll((SimpleArrayMap) cachedHashCodeArrayMap);
            cachedHashCodeArrayMap2.put(sie, Boolean.valueOf(z));
        }
        com.bumptech.glide.load.data.a f2 = this.h.a().f(data);
        try {
            return c2.a(this.l, this.m, uie, f2, new c(dataSource));
        } finally {
            f2.b();
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:17:0x0069 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r1v14. Raw type applied. Possible types: com.oplus.aiunit.vision.zwi<Z> */
    public final void h() {
        zwi zwi;
        boolean z;
        boolean a2;
        if (Log.isLoggable("DecodeJob", 2)) {
            l(this.t, "Retrieved data", "data: " + this.z + ", cache key: " + this.x + ", fetcher: " + this.B);
        }
        kzb kzb = null;
        try {
            zwi = f(this.B, this.z, this.A);
        } catch (GlideException e2) {
            e2.setLoggingDetails(this.y, this.A);
            this.b.add(e2);
            zwi = null;
        }
        if (zwi != null) {
            DataSource dataSource = this.A;
            boolean z2 = this.F;
            if (zwi instanceof o1b) {
                ((o1b) zwi).initialize();
            }
            boolean z3 = false;
            if (this.f.c != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                kzb = (kzb) kzb.e.acquire();
                im5.b(kzb);
                kzb.d = false;
                kzb.c = true;
                kzb.b = zwi;
                zwi = kzb;
            }
            o(zwi == 1 ? 1 : 0, dataSource, z2);
            this.r = h.ENCODE;
            try {
                d<?> dVar = this.f;
                if (dVar.c != null) {
                    z3 = true;
                }
                if (z3) {
                    e eVar = this.d;
                    uie uie = this.o;
                    dVar.getClass();
                    ((h87.c) eVar).a().a(dVar.f9325a, new n35(dVar.b, dVar.c, uie));
                    dVar.c.c();
                }
                f fVar = this.g;
                synchronized (fVar) {
                    fVar.b = true;
                    a2 = fVar.a();
                }
                if (a2) {
                    q();
                }
            } finally {
                if (kzb != null) {
                    kzb.c();
                }
            }
        } else {
            t();
        }
    }

    public final y35 i() {
        int i = a.b[this.r.ordinal()];
        q85<R> q85 = this.f9322a;
        if (i == 1) {
            return new bxi(q85, this);
        }
        if (i == 2) {
            return new l35(q85.a(), q85, this);
        }
        if (i == 3) {
            return new i2l(q85, this);
        }
        if (i == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.r);
    }

    public final h j(h hVar) {
        int i = a.b[hVar.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || i == 4) {
                    return h.FINISHED;
                }
                if (i != 5) {
                    throw new IllegalArgumentException("Unrecognized stage: " + hVar);
                } else if (this.n.b()) {
                    return h.RESOURCE_CACHE;
                } else {
                    return j(h.RESOURCE_CACHE);
                }
            } else if (this.u) {
                return h.FINISHED;
            } else {
                return h.SOURCE;
            }
        } else if (this.n.a()) {
            return h.DATA_CACHE;
        } else {
            return j(h.DATA_CACHE);
        }
    }

    public final void l(long j, String str, String str2) {
        String str3;
        StringBuilder b2 = zm7.b(str, " in ");
        b2.append(wzb.a(j));
        b2.append(", load key: ");
        b2.append(this.k);
        if (str2 != null) {
            str3 = ", ".concat(str2);
        } else {
            str3 = "";
        }
        b2.append(str3);
        b2.append(", thread: ");
        b2.append(Thread.currentThread().getName());
        Log.v("DecodeJob", b2.toString());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: com.oplus.aiunit.vision.zwi<R> */
    /* JADX WARN: Multi-variable type inference failed */
    public final void o(zwi<R> zwi, DataSource dataSource, boolean z) {
        HashMap hashMap;
        v();
        k87 k87 = (k87) this.p;
        synchronized (k87) {
            k87.q = zwi;
            k87.r = dataSource;
            k87.y = z;
        }
        synchronized (k87) {
            k87.b.a();
            if (k87.x) {
                k87.q.recycle();
                k87.g();
            } else if (k87.f6211a.f6215a.isEmpty()) {
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            } else if (!k87.s) {
                k87.c cVar = k87.e;
                zwi<?> zwi2 = k87.q;
                boolean z2 = k87.m;
                heb heb = k87.l;
                q87.a aVar = k87.c;
                cVar.getClass();
                k87.v = new q87<>(zwi2, z2, true, heb, aVar);
                k87.s = true;
                k87.e eVar = k87.f6211a;
                eVar.getClass();
                ArrayList<k87.d> arrayList = new ArrayList(eVar.f6215a);
                k87.e(arrayList.size() + 1);
                heb heb2 = k87.l;
                q87<?> q87 = k87.v;
                h87 h87 = (h87) k87.f;
                synchronized (h87) {
                    if (q87 != null) {
                        if (q87.f8861a) {
                            h87.g.a(heb2, q87);
                        }
                    }
                    ncb ncb = h87.f4957a;
                    ncb.getClass();
                    if (k87.p) {
                        hashMap = ncb.b;
                    } else {
                        hashMap = ncb.f7536a;
                    }
                    if (k87.equals(hashMap.get(heb2))) {
                        hashMap.remove(heb2);
                    }
                }
                for (k87.d dVar : arrayList) {
                    dVar.b.execute(new k87.b(dVar.f6214a));
                }
                k87.d();
            } else {
                throw new IllegalStateException("Already have resource");
            }
        }
    }

    public final void p() {
        boolean a2;
        HashMap hashMap;
        v();
        GlideException glideException = new GlideException("Failed to load resource", new ArrayList(this.b));
        k87 k87 = (k87) this.p;
        synchronized (k87) {
            k87.t = glideException;
        }
        synchronized (k87) {
            k87.b.a();
            if (k87.x) {
                k87.g();
            } else if (k87.f6211a.f6215a.isEmpty()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            } else if (!k87.u) {
                k87.u = true;
                heb heb = k87.l;
                k87.e eVar = k87.f6211a;
                eVar.getClass();
                ArrayList<k87.d> arrayList = new ArrayList(eVar.f6215a);
                k87.e(arrayList.size() + 1);
                h87 h87 = (h87) k87.f;
                synchronized (h87) {
                    ncb ncb = h87.f4957a;
                    ncb.getClass();
                    if (k87.p) {
                        hashMap = ncb.b;
                    } else {
                        hashMap = ncb.f7536a;
                    }
                    if (k87.equals(hashMap.get(heb))) {
                        hashMap.remove(heb);
                    }
                }
                for (k87.d dVar : arrayList) {
                    dVar.b.execute(new k87.a(dVar.f6214a));
                }
                k87.d();
            } else {
                throw new IllegalStateException("Already failed once");
            }
        }
        f fVar = this.g;
        synchronized (fVar) {
            fVar.c = true;
            a2 = fVar.a();
        }
        if (a2) {
            q();
        }
    }

    public final void q() {
        f fVar = this.g;
        synchronized (fVar) {
            fVar.b = false;
            fVar.f9326a = false;
            fVar.c = false;
        }
        d<?> dVar = this.f;
        dVar.f9325a = null;
        dVar.b = null;
        dVar.c = null;
        q85<R> q85 = this.f9322a;
        q85.c = null;
        q85.d = null;
        q85.n = null;
        q85.g = null;
        q85.k = null;
        q85.i = null;
        q85.o = null;
        q85.j = null;
        q85.p = null;
        q85.f8859a.clear();
        q85.l = false;
        q85.b.clear();
        q85.m = false;
        this.D = false;
        this.h = null;
        this.i = null;
        this.o = null;
        this.j = null;
        this.k = null;
        this.p = null;
        this.r = null;
        this.C = null;
        this.w = null;
        this.x = null;
        this.z = null;
        this.A = null;
        this.B = null;
        this.t = 0;
        this.E = false;
        this.v = null;
        this.b.clear();
        this.e.release(this);
    }

    public final void r(g gVar) {
        w69 w69;
        this.s = gVar;
        k87 k87 = (k87) this.p;
        if (k87.n) {
            w69 = k87.i;
        } else if (k87.o) {
            w69 = k87.j;
        } else {
            w69 = k87.h;
        }
        w69.execute(this);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 2, insn: 0x005a: IF  (r2 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:31:0x005f, block:B:29:0x005a
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    @Override // java.lang.Runnable
    public final void run() {
        /*
            r5 = this;
            java.lang.String r0 = "DecodeJob"
            java.lang.String r1 = "DecodeJob threw unexpectedly, isCancelled: "
            com.oplus.aiunit.vision.x35<?> r2 = r5.B
            boolean r3 = r5.E     // Catch: cx2 -> 0x0015, all -> 0x0013
            if (r3 == 0) goto L_0x0017
            r5.p()     // Catch: cx2 -> 0x0015, all -> 0x0013
            if (r2 == 0) goto L_0x0012
            r2.b()
        L_0x0012:
            return
        L_0x0013:
            r3 = move-exception
            goto L_0x0020
        L_0x0015:
            r5 = move-exception
            goto L_0x0059
        L_0x0017:
            r5.u()     // Catch: cx2 -> 0x0015, all -> 0x0013
            if (r2 == 0) goto L_0x001f
            r2.b()
        L_0x001f:
            return
        L_0x0020:
            r4 = 3
            boolean r4 = android.util.Log.isLoggable(r0, r4)     // Catch: all -> 0x0043
            if (r4 == 0) goto L_0x0045
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x0043
            r4.<init>(r1)     // Catch: all -> 0x0043
            boolean r1 = r5.E     // Catch: all -> 0x0043
            r4.append(r1)     // Catch: all -> 0x0043
            java.lang.String r1 = ", stage: "
            r4.append(r1)     // Catch: all -> 0x0043
            com.oplus.aiunit.vision.r85$h r1 = r5.r     // Catch: all -> 0x0043
            r4.append(r1)     // Catch: all -> 0x0043
            java.lang.String r1 = r4.toString()     // Catch: all -> 0x0043
            android.util.Log.d(r0, r1, r3)     // Catch: all -> 0x0043
            goto L_0x0045
        L_0x0043:
            r5 = move-exception
            goto L_0x005a
        L_0x0045:
            com.oplus.aiunit.vision.r85$h r0 = r5.r     // Catch: all -> 0x0043
            com.oplus.aiunit.vision.r85$h r1 = com.oplus.aiunit.vision.r85.h.ENCODE     // Catch: all -> 0x0043
            if (r0 == r1) goto L_0x0053
            java.util.ArrayList r0 = r5.b     // Catch: all -> 0x0043
            r0.add(r3)     // Catch: all -> 0x0043
            r5.p()     // Catch: all -> 0x0043
        L_0x0053:
            boolean r5 = r5.E     // Catch: all -> 0x0043
            if (r5 != 0) goto L_0x0058
            throw r3     // Catch: all -> 0x0043
        L_0x0058:
            throw r3     // Catch: all -> 0x0043
        L_0x0059:
            throw r5     // Catch: all -> 0x0043
        L_0x005a:
            if (r2 == 0) goto L_0x005f
            r2.b()
        L_0x005f:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r85.run():void");
    }

    public final void t() {
        this.w = Thread.currentThread();
        int i = wzb.b;
        this.t = SystemClock.elapsedRealtimeNanos();
        boolean z = false;
        while (!this.E && this.C != null && !(z = this.C.b())) {
            this.r = j(this.r);
            this.C = i();
            if (this.r == h.SOURCE) {
                r(g.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.r == h.FINISHED || this.E) && !z) {
            p();
        }
    }

    public final void u() {
        int i = a.f9323a[this.s.ordinal()];
        if (i == 1) {
            this.r = j(h.INITIALIZE);
            this.C = i();
            t();
        } else if (i == 2) {
            t();
        } else if (i == 3) {
            h();
        } else {
            throw new IllegalStateException("Unrecognized run reason: " + this.s);
        }
    }

    public final void v() {
        Throwable th;
        this.c.a();
        if (this.D) {
            if (this.b.isEmpty()) {
                th = null;
            } else {
                th = (Throwable) q93.a(this.b, 1);
            }
            throw new IllegalStateException("Already notified", th);
        }
        this.D = true;
    }
}
